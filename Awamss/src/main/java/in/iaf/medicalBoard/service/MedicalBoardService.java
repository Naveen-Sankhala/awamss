package in.iaf.medicalBoard.service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.tika.metadata.Metadata;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import in.iaf.common.bo.ObservationBO;
import in.iaf.common.bo.OverdueListBO;
import in.iaf.common.bo.PatientBo;
import in.iaf.common.bo.SiezeDataBO;
import in.iaf.database.awamss.entity.AppRegTrail;
import in.iaf.database.awamss.entity.AppointmentRegister;
import in.iaf.database.awamss.entity.ArObservation;
import in.iaf.database.awamss.entity.DentalDetails;
import in.iaf.database.awamss.entity.DentalMissingTeethDetails;
import in.iaf.database.awamss.entity.DentalUnsaveableTeethDetails;
import in.iaf.database.awamss.entity.EyeEnt;
import in.iaf.database.awamss.entity.InvestigationDetails;
import in.iaf.database.awamss.entity.InvestigationHeader;
import in.iaf.database.awamss.entity.MasStatus;
import in.iaf.database.awamss.entity.MasSubInvestigation;
import in.iaf.database.awamss.entity.MbTreatAdvice;
import in.iaf.database.awamss.entity.MbTreatment;
import in.iaf.database.awamss.entity.MedicalBoardDetail;
import in.iaf.database.awamss.entity.MedicalBoardDocumentDetail;
import in.iaf.database.awamss.entity.MedicalBoardRestrictionDetail;
import in.iaf.database.awamss.entity.Patient;
import in.iaf.database.awamss.entity.PatientDisability;
import in.iaf.database.awamss.entity.SysExam;
import in.iaf.database.awamss.entity.Users;
import in.iaf.medicalBoard.bo.CaseSheetBO;
import in.iaf.medicalBoard.bo.InvestigationDetailsBO;
import in.iaf.medicalBoard.bo.MBFileMetaData;
import in.iaf.medicalBoard.bo.MedicalBoardBO;
import in.iaf.medicalBoard.dao.IMedicalBoardDao;
import in.iaf.medicalExam.bo.AppointmentWaitingListBO;
import in.iaf.medicalExam.bo.ApproverUserBO;
import in.iaf.medicalExam.bo.BulkApproveBo;
import in.iaf.util.AwamssUtil;
import in.iaf.util.NotFoundException;
import in.iaf.util.ObjectMapperUtils;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Shubham Gupta
 *
 */

@Slf4j
@Service
public class MedicalBoardService implements IMedicalBoardService {

	@Autowired
	private MessageSource messageSource; 

	@Value("${file.upload-dir}")
	private String uploadDirLocation;

	@Autowired
	private IMedicalBoardDao iMedicalBoardDao;

	@Override
	public List<AppointmentWaitingListBO> getMBWaitingList(String serviceNo, long hospitalId, String sType, long userId) {
		List<AppointmentWaitingListBO> appointmentWaitingListBO = null;
		List<Object> dataList = iMedicalBoardDao.getMBWaitingList(serviceNo,hospitalId,sType,userId);
		if(dataList==null || dataList.isEmpty())
			throw new NotFoundException(String.format(messageSource.getMessage("7", null, LocaleContextHolder.getLocale())));

		appointmentWaitingListBO = new ArrayList<AppointmentWaitingListBO>();
		for(int i=0;i<dataList.size();i++) {
			AppointmentWaitingListBO appointmentWaitingBO = new AppointmentWaitingListBO();
			Object[] sData=(Object[]) dataList.get(i);

			appointmentWaitingBO.setAppointmentId(Integer.valueOf(((BigDecimal)sData[0]).intValue()));
			appointmentWaitingBO.setAppointmentDate((Date) sData[1]);
			appointmentWaitingBO.setPatientName((String) sData[2]);
			appointmentWaitingBO.setPatientServiceNo((String) sData[3]);
			appointmentWaitingBO.setRankName((String) sData[4]);
			appointmentWaitingBO.setPatientUnitName((String) sData[5]);
			appointmentWaitingBO.setPatientRealation((String) sData[6]);
			appointmentWaitingBO.setOccationName((String) sData[7]);
			appointmentWaitingBO.setStatusCode((String) sData[8]);
			appointmentWaitingBO.setAppointmentStatus((String) sData[9]);
			appointmentWaitingBO.setPatientHINNO((String) sData[10]);
			appointmentWaitingBO.setPatientId(Integer.valueOf(((BigDecimal)sData[11]).intValue()));
			appointmentWaitingBO.setIsOpinion((boolean)sData[12].toString().equals("1")?true:false);

			if(sType.equalsIgnoreCase("ICMB") || sType.equalsIgnoreCase("AFICMB") || sType.equalsIgnoreCase("HQMBI")) {
				appointmentWaitingBO.setDOB((String) sData[13]);
				appointmentWaitingBO.setPhyCapHeight(Double.valueOf(((BigDecimal)sData[14]).doubleValue()));
				appointmentWaitingBO.setPhyCapWeight(Double.valueOf(((BigDecimal)sData[15]).doubleValue()));
				appointmentWaitingBO.setPhyCapWHR(Double.valueOf(((BigDecimal)sData[16]).doubleValue()));
				appointmentWaitingBO.setPhyCapBMI(Double.valueOf(((BigDecimal)sData[17]).doubleValue()));
				appointmentWaitingBO.setPhyCapIdealWeight(Integer.valueOf(((BigDecimal)sData[18]).intValue()));
				appointmentWaitingBO.setPhyCapOverWeight((String) sData[19]);
				appointmentWaitingBO.setCardioPulse(Integer.valueOf(((BigDecimal)sData[20]).intValue()));
				appointmentWaitingBO.setCardioBP((String) sData[21]);
				appointmentWaitingBO.setPresentMedCat((String) sData[22]);
			}

			appointmentWaitingListBO.add(appointmentWaitingBO);
		}
		return appointmentWaitingListBO;
	}

	@Override
	public InvestigationDetailsBO getInvestigationDetails(long patientId) {
		InvestigationDetailsBO investigationDetailsBO=null;
		PatientBo patientBO=null;
		Patient patient = null;
		patient=iMedicalBoardDao.getPatientDetails(patientId);
		if(patient==null )
			throw new NotFoundException(messageSource.getMessage("7", null, LocaleContextHolder.getLocale()));

		patientBO = new PatientBo();
		patientBO.setPatientId(patient.getPatientId());
		patientBO.setPatientName(patient.getPatientName());
		patientBO.setRelationId(patient.getMasRelation().getRelationId());
		patientBO.setRankId(patient.getMasRank().getRankId());
		patientBO.setRelationName(patient.getMasRelation().getRelationName());
		patientBO.setRankName(patient.getMasRank().getRankName());
		patientBO.setPatientServiceNo(patient.getPatientServiceNo());
		patientBO.setPatientHINNO(patient.getPatientHINNO());
		patientBO.setPatientUnitName(patient.getMasUnit().getUnitName());
		patientBO.setPatientBranchTrade(patient.getMasBranchTrade().getBtCode());
		patientBO.setPatientDOB(patient.getPatientDOB()); 
		patientBO.setPatientGender(AwamssUtil.calculateAge(patient.getPatientDOB(),LocalDate.now()) +"/" +patient.getPatientGender()); 
		patientBO.setPatientCommType(patient.getTypeOfComm()); 
		patientBO.setPatientAddress(patient.getPatientAddress()); 
		patientBO.setPatientDOC(patient.getPatientDOC()); 
		patientBO.setPatientContactNo(patient.getPatientContactNo());

		try {
			long maxMBAppointmentId=iMedicalBoardDao.getMaxMBAppointmentId(patient.getPatientId());

			List<PatientDisability> prevDisabilityList=iMedicalBoardDao.getPreviousDisability(maxMBAppointmentId);
			String pastHist = prevDisabilityList.stream().map(map -> map.getMasIcd().getIcdName()).collect(Collectors.joining(","));
			patientBO.setPastMedHist(pastHist);
		}catch (Exception e) {}

		try {
			String preMedCat=iMedicalBoardDao.getPrevMedicalCat(patient.getPatientId());
			patientBO.setPrevMedicalCat(preMedCat);
		}catch (Exception e) {}

		investigationDetailsBO=new InvestigationDetailsBO();
		investigationDetailsBO.setPatientDetails(patientBO);
		try {
			investigationDetailsBO.setInvestigationHeaderList(iMedicalBoardDao.getInvestigationDetails(patientId));
		}catch (Exception e) {}

		return investigationDetailsBO;
	}

	@Override
	public boolean saveInvestigationDetails(InvestigationDetailsBO investigationDetailsBO, long userId) {
		boolean isOffline = false;
		List<InvestigationHeader> invHeaderList = new ArrayList<InvestigationHeader>();
		AppointmentRegister appointMent = iMedicalBoardDao.findByAppointmentId(investigationDetailsBO.getAppointmentId());

		List<Long> hisList = investigationDetailsBO.getOnLineInvestigationHis();
		List<Long> mednetList = investigationDetailsBO.getOnLineInvestigationMednet();
		List<Long> offLineList = investigationDetailsBO.getOffLineInvestigation();

		MasStatus invHeaderStatus = iMedicalBoardDao.getMasStatus("INVESTIGATION_HEADER", "P");
		MasStatus invDetailStatus = iMedicalBoardDao.getMasStatus("INVESTIGATION_DETAILS", "P");

		if(hisList !=null && hisList.size() >0 ) {				
			for(int i=0;i<hisList.size();i++) {
				InvestigationHeader invHeader=new InvestigationHeader();

				invHeader.setAppointmentId(appointMent.getAppointmentId());
				invHeader.setAppointmetRegister(appointMent);
				invHeader.setApprovedBy(userId);
				invHeader.setCreatedBy(userId);
				invHeader.setInvestigationByApplication("HIS");
				invHeader.setInvestigationId(hisList.get(i));
				invHeader.setInvestigationType("onLine");
				invHeader.setPatientId(appointMent.getPatientId());
				invHeader.setStatusId(invHeaderStatus.getStatusId());

				List<InvestigationDetails> invDetailList= new ArrayList<InvestigationDetails>();
				List<MasSubInvestigation> masSubInvestigation = iMedicalBoardDao.getSubInvestigation(hisList.get(i));

				if(masSubInvestigation!=null && !masSubInvestigation.isEmpty()) {
					for (MasSubInvestigation masSubInvestigation2 : masSubInvestigation) {
						InvestigationDetails investigationDetails=new InvestigationDetails();
						investigationDetails.setInvestigationHeader(invHeader);
						investigationDetails.setInvestigationId(invHeader.getInvestigationId());
						investigationDetails.setSubInvestigationId(masSubInvestigation2.getSubInvestigationId());
						investigationDetails.setStatusId(invDetailStatus.getStatusId());
						invDetailList.add(investigationDetails);
					}
				}else {
					InvestigationDetails investigationDetails=new InvestigationDetails();
					investigationDetails.setInvestigationHeader(invHeader);
					investigationDetails.setInvestigationId(invHeader.getInvestigationId());
					investigationDetails.setStatusId(invDetailStatus.getStatusId());
					invDetailList.add(investigationDetails);
				}
				invHeader.setInvestigationDetailsList(invDetailList);
				invHeaderList.add(invHeader);
			}
		}

		if(mednetList !=null && mednetList.size() >0 ) {				
			for(int i=0;i<mednetList.size();i++) {
				InvestigationHeader invHeader=new InvestigationHeader();

				invHeader.setAppointmentId(appointMent.getAppointmentId());
				invHeader.setAppointmetRegister(appointMent);
				invHeader.setApprovedBy(userId);
				invHeader.setCreatedBy(userId);
				invHeader.setInvestigationByApplication("MEDNET");
				invHeader.setInvestigationId(mednetList.get(i));
				invHeader.setInvestigationType("onLine");
				invHeader.setPatientId(appointMent.getPatientId());
				invHeader.setStatusId(invHeaderStatus.getStatusId());

				List<InvestigationDetails> invDetailList= new ArrayList<InvestigationDetails>();
				List<MasSubInvestigation> masSubInvestigation = iMedicalBoardDao.getSubInvestigation(mednetList.get(i));

				if(masSubInvestigation!=null && !masSubInvestigation.isEmpty()) {
					for (MasSubInvestigation masSubInvestigation2 : masSubInvestigation) {
						InvestigationDetails investigationDetails=new InvestigationDetails();
						investigationDetails.setInvestigationHeader(invHeader);
						investigationDetails.setInvestigationId(invHeader.getInvestigationId());
						investigationDetails.setSubInvestigationId(masSubInvestigation2.getSubInvestigationId());
						investigationDetails.setStatusId(invDetailStatus.getStatusId());
						invDetailList.add(investigationDetails);
					}
				}else {
					InvestigationDetails investigationDetails=new InvestigationDetails();
					investigationDetails.setInvestigationHeader(invHeader);
					investigationDetails.setInvestigationId(invHeader.getInvestigationId());
					investigationDetails.setStatusId(invDetailStatus.getStatusId());
					invDetailList.add(investigationDetails);
				}
				invHeader.setInvestigationDetailsList(invDetailList);
				invHeaderList.add(invHeader);
			}
		}

		if(offLineList !=null && offLineList.size() >0 ) {
			isOffline=true;
			MasStatus invHeaderComStatus = iMedicalBoardDao.getMasStatus("INVESTIGATION_HEADER", "C");
			for(int i=0;i<offLineList.size();i++) {
				InvestigationHeader invHeader=new InvestigationHeader();

				invHeader.setAppointmentId(appointMent.getAppointmentId());
				invHeader.setAppointmetRegister(appointMent);
				invHeader.setApprovedBy(userId);
				invHeader.setCreatedBy(userId);
				invHeader.setInvestigationId(offLineList.get(i));
				invHeader.setInvestigationType("offLine");
				invHeader.setPatientId(appointMent.getPatientId());
				invHeader.setStatusId(invHeaderComStatus.getStatusId());

				List<InvestigationDetails> invDetailList= new ArrayList<InvestigationDetails>();
				List<MasSubInvestigation> masSubInvestigation = iMedicalBoardDao.getSubInvestigation(offLineList.get(i));

				if(masSubInvestigation!=null && !masSubInvestigation.isEmpty()) {
					for (MasSubInvestigation masSubInvestigation2 : masSubInvestigation) {
						InvestigationDetails investigationDetails=new InvestigationDetails();
						investigationDetails.setInvestigationHeader(invHeader);
						investigationDetails.setInvestigationId(invHeader.getInvestigationId());
						investigationDetails.setSubInvestigationId(masSubInvestigation2.getSubInvestigationId());
						investigationDetails.setStatusId(invDetailStatus.getStatusId());
						invDetailList.add(investigationDetails);
					}
				}else {
					InvestigationDetails investigationDetails=new InvestigationDetails();
					investigationDetails.setInvestigationHeader(invHeader);
					investigationDetails.setInvestigationId(invHeader.getInvestigationId());
					investigationDetails.setStatusId(invDetailStatus.getStatusId());
					invDetailList.add(investigationDetails);
				}
				invHeader.setInvestigationDetailsList(invDetailList);
				invHeaderList.add(invHeader);
			}
		}	

		/*Commented by shubham
		 * Only Reuse Details should be come from front end.. then uncomment this code..
		 */ 
		for(InvestigationHeader investigationHeader:investigationDetailsBO.getInvestigationHeaderList()) {

			InvestigationHeader invHeader=new InvestigationHeader();

			invHeader.setAppointmentId(appointMent.getAppointmentId());
			invHeader.setAppointmetRegister(appointMent);
			invHeader.setApprovedBy(investigationHeader.getApprovedBy());
			invHeader.setApprovedDate(investigationHeader.getApprovedDate());
			invHeader.setCreatedBy(investigationHeader.getCreatedBy());
			invHeader.setCreatedDate(investigationHeader.getCreatedDate());
			invHeader.setInvestigationByApplication(investigationHeader.getInvestigationByApplication());
			invHeader.setInvestigationId(investigationHeader.getInvestigationId());
			invHeader.setInvestigationType(investigationHeader.getInvestigationType());
			invHeader.setPatientId(investigationHeader.getPatientId());
			invHeader.setStatusId(investigationHeader.getStatusId());

			List<InvestigationDetails> invDetailList= new ArrayList<InvestigationDetails>();
			for (InvestigationDetails invDetails : investigationHeader.getInvestigationDetailsList()) {

				InvestigationDetails investigationDetails=new InvestigationDetails();

				investigationDetails.setInvestigationHeader(invHeader);
				investigationDetails.setInvestigationId(invDetails.getInvestigationId());
				investigationDetails.setLastChgDate(invDetails.getLastChgDate());
				investigationDetails.setResult(invDetails.getResult());
				investigationDetails.setSubInvestigationId(invDetails.getSubInvestigationId());
				investigationDetails.setStatusId(invDetails.getStatusId());

				invDetailList.add(investigationDetails);
			}
			invHeader.setInvestigationDetailsList(invDetailList);

			invHeaderList.add(invHeader);
		}

		if(isOffline || ((offLineList==null || offLineList.isEmpty()) && !investigationDetailsBO.getInvestigationHeaderList().isEmpty())) {
			MasStatus appointmentStatus = iMedicalBoardDao.getMasStatus("Appointment_Register", "CSP");
			appointMent.setStatusId(appointmentStatus.getStatusId());
		}
		else {
			MasStatus appointmentStatus = iMedicalBoardDao.getMasStatus("Appointment_Register", "IP");
			appointMent.setStatusId(appointmentStatus.getStatusId());
		}
		appointMent.setInvestigationHeader(invHeaderList);

		return iMedicalBoardDao.saveAppointment(appointMent);
	}

	@Override
	public CaseSheetBO getCaseSheetData(long appointmentId) {
		CaseSheetBO caseSheetBO=null;
		PatientBo patientBO=null;
		Patient patient = null;
		long maxMBAppointmentId=0;
		SysExam patientSysExamDetail =null;
		EyeEnt patientEyeEntDetail =null;
		MedicalBoardDetail medicalBoardDetail=null;	
		DentalDetails dentalPatientDetails=null;

		AppointmentRegister appointMent = iMedicalBoardDao.findByAppointmentId(appointmentId);
		if(appointMent==null)
			throw new NotFoundException(messageSource.getMessage("7", null, LocaleContextHolder.getLocale()));

		patient=appointMent.getPatient();
		patientBO = new PatientBo();
		patientBO.setPatientId(patient.getPatientId());
		patientBO.setPatientName(patient.getPatientName());
		patientBO.setRelationId(patient.getMasRelation().getRelationId());
		patientBO.setRankId(patient.getMasRank().getRankId());
		patientBO.setRelationName(patient.getMasRelation().getRelationName());
		patientBO.setRankName(patient.getMasRank().getRankName());
		patientBO.setPatientServiceNo(patient.getPatientServiceNo());
		patientBO.setPatientHINNO(patient.getPatientHINNO());
		patientBO.setPatientUnitName(patient.getMasUnit().getUnitName());
		patientBO.setPatientBranchTrade(patient.getMasBranchTrade().getBtCode());
		patientBO.setPatientDOB(patient.getPatientDOB()); 
		patientBO.setPatientGender(AwamssUtil.calculateAge(patient.getPatientDOB(),LocalDate.now()) +"/" +patient.getPatientGender()); 
		patientBO.setPatientCommType(patient.getTypeOfComm()); 
		patientBO.setPatientAddress(patient.getPatientAddress()); 
		patientBO.setPatientDOC(patient.getPatientDOC()); 
		patientBO.setPatientContactNo(patient.getPatientContactNo()); 

		try {
			String preMedCat=iMedicalBoardDao.getPrevMedicalCat(patient.getPatientId());
			patientBO.setPrevMedicalCat(preMedCat);
		}catch (NullPointerException e) {}

		caseSheetBO=new CaseSheetBO();
		caseSheetBO.setAppointmentId(appointMent.getAppointmentId());
		caseSheetBO.setInvestigationHeaderList(appointMent.getInvestigationHeader());

		try {
			maxMBAppointmentId=iMedicalBoardDao.getMaxMBAppointmentId(patient.getPatientId());
			List<PatientDisability> prevDisabilityList=iMedicalBoardDao.getPreviousDisability(maxMBAppointmentId);
			String pastHist = prevDisabilityList.stream().map(map -> map.getMasIcd().getIcdName()).collect(Collectors.joining(","));
			patientBO.setPastMedHist(pastHist);
			caseSheetBO.setPatientDisability(prevDisabilityList);
		}catch (NullPointerException e) {}
		caseSheetBO.setPatientDetails(patientBO);

		try {
			if(appointMent.getMedicalBoardDetail() ==null && maxMBAppointmentId>0) {
				medicalBoardDetail = iMedicalBoardDao.getMedicalBoardDetail(maxMBAppointmentId);
			}else {
				medicalBoardDetail=appointMent.getMedicalBoardDetail();
			}

			caseSheetBO.setBriefSummaryOfCase(medicalBoardDetail.getBriefSummaryOfCase());
			caseSheetBO.setPresentCondition(medicalBoardDetail.getPresentCondition());
			caseSheetBO.setReferredSpecialist(medicalBoardDetail.getReferredSpecialist());
			caseSheetBO.setReferredHospital(medicalBoardDetail.getReferredHospital());
			caseSheetBO.setReferralPurpose(medicalBoardDetail.getReferralPurpose());
		}catch (NullPointerException e) {}			

		try {
			Long maxAppointmentId = iMedicalBoardDao.getMaxAppointmentId(patient.getPatientId());
			patientSysExamDetail = iMedicalBoardDao.getSysExamDetail(maxAppointmentId);
			patientEyeEntDetail =iMedicalBoardDao.getEyeEntDetail(maxAppointmentId);
			dentalPatientDetails= iMedicalBoardDao.getDentalDetail(patient.getPatientId());
		}catch(NullPointerException ie) {}

		// Get Patient Eye Ent Detail
		if(patientEyeEntDetail !=null) {
			caseSheetBO.setVisionDistVsnwithoutGlsR( patientEyeEntDetail.getVisionDistVsnwithoutGlsR());
			caseSheetBO.setVisionDistVsnWithoutGlsL( patientEyeEntDetail.getVisionDistVsnWithoutGlsL());
			caseSheetBO.setVisionDistVsnWithGlsR( patientEyeEntDetail.getVisionDistVsnWithGlsR());
			caseSheetBO.setVisionDistVsnWithGlsL( patientEyeEntDetail.getVisionDistVsnWithGlsL());
			caseSheetBO.setVisionNearVsnWithoutGlsR( patientEyeEntDetail.getVisionNearVsnWithoutGlsR());
			caseSheetBO.setVisionNearVsnWithoutGlsL( patientEyeEntDetail.getVisionNearVsnWithoutGlsL());
			caseSheetBO.setVisionNearVsnWithGlsR( patientEyeEntDetail.getVisionNearVsnWithGlsR());
			caseSheetBO.setVisionNearVsnWithGlsL( patientEyeEntDetail.getVisionNearVsnWithGlsL());
			caseSheetBO.setVisionColourPercaption(patientEyeEntDetail.getVisionColourPercaption());
			caseSheetBO.setHearingFWR( patientEyeEntDetail.getHearingFWR());
			caseSheetBO.setHearingFWL( patientEyeEntDetail.getHearingFWL());
			caseSheetBO.setHearingFWBoth( patientEyeEntDetail.getHearingFWBoth());
			caseSheetBO.setHearingRCV( patientEyeEntDetail.getHearingRCV());
			caseSheetBO.setHearingLCV( patientEyeEntDetail.getHearingLCV());
			caseSheetBO.setHearingCVBoth( patientEyeEntDetail.getHearingCVBoth());
			caseSheetBO.setHearingTympMembraneLeft( patientEyeEntDetail.getHearingTympMembraneLeft());
			caseSheetBO.setHearingTympMembraneRight( patientEyeEntDetail.getHearingTympMembraneRight());
			caseSheetBO.setHearingMobilityR( patientEyeEntDetail.getHearingMobilityR());
			caseSheetBO.setHearingMobilityL( patientEyeEntDetail.getHearingMobilityL());
			caseSheetBO.setHearingNoseThroatSinuses(patientEyeEntDetail.getHearingNoseThroatSinuses());
			caseSheetBO.setHearingAudiometryRecord( patientEyeEntDetail.getHearingAudiometryRecord());
		}
		// Get Patient Sys Exam Detail
		if(patientSysExamDetail !=null) {
			caseSheetBO.setPhyCapHeight( patientSysExamDetail.getPhyCapHeight());
			caseSheetBO.setPhyCapWeight( patientSysExamDetail.getPhyCapWeight());
			caseSheetBO.setPhyCapIdealWeight( patientSysExamDetail.getPhyCapIdealWeight());
			caseSheetBO.setPhyCapOverWeight( patientSysExamDetail.getPhyCapOverWeight());
			caseSheetBO.setPhyCapBMI( patientSysExamDetail.getPhyCapBMI());
			caseSheetBO.setPhyCapWaist( patientSysExamDetail.getPhyCapWaist());
			caseSheetBO.setPhyCapHip( patientSysExamDetail.getPhyCapHip());
			caseSheetBO.setPhyCapWHR( patientSysExamDetail.getPhyCapWHR());
			caseSheetBO.setPhyCapChestFullexpiration( patientSysExamDetail.getPhyCapChestFullexpiration());
			caseSheetBO.setPhyCapRangeOfExpansion( patientSysExamDetail.getPhyCapRangeOfExpansion());
			caseSheetBO.setPhyCapSportsman( patientSysExamDetail.getPhyCapSportsman());
			caseSheetBO.setCardioPulse( patientSysExamDetail.getCardioPulse());
			caseSheetBO.setCardioBP( patientSysExamDetail.getCardioBP());
			caseSheetBO.setCardioPeripheralPulsation( patientSysExamDetail.getCardioPeripheralPulsation());
			caseSheetBO.setCardioHeartSize( patientSysExamDetail.getCardioHeartSize());
			caseSheetBO.setCardioSounds( patientSysExamDetail.getCardioSounds());
			caseSheetBO.setCardioRhythm( patientSysExamDetail.getCardioRhythm());
			caseSheetBO.setRespiratorySystem( patientSysExamDetail.getRespiratorySystem());
			caseSheetBO.setGastroLiver( patientSysExamDetail.getGastroLiver());
			caseSheetBO.setGastroSpleen( patientSysExamDetail.getGastroSpleen());
			caseSheetBO.setCentralHigherMentalFunction( patientSysExamDetail.getCentralHigherMentalFunction());
			caseSheetBO.setCentralSpeech( patientSysExamDetail.getCentralSpeech());
			caseSheetBO.setCentralReflexes( patientSysExamDetail.getCentralReflexes());
			caseSheetBO.setCentralTremors( patientSysExamDetail.getCentralTremors());
			caseSheetBO.setCentralSelfBalancing( patientSysExamDetail.getCentralSelfBalancing());
			caseSheetBO.setLocomotorSystem( patientSysExamDetail.getLocomotorSystem());
			caseSheetBO.setSpine( patientSysExamDetail.getSpine());
			caseSheetBO.setHernia( patientSysExamDetail.getHernia());
			caseSheetBO.setHydrocele( patientSysExamDetail.getHydrocele());
			caseSheetBO.setHemorrhoids( patientSysExamDetail.getHemorrhoids());
			caseSheetBO.setBreast( patientSysExamDetail.getBreast());
			caseSheetBO.setGynecologyMenstrualHistory( patientSysExamDetail.getGynecologyMenstrualHistory());
			caseSheetBO.setGynecologyLMP(patientSysExamDetail.getGynecologyLMP());
			caseSheetBO.setGynecologyNoOfPregnancy( patientSysExamDetail.getGynecologyNoOfPregnancy());
			caseSheetBO.setGynecologyNoOfAbortions( patientSysExamDetail.getGynecologyNoOfAbortions());
			caseSheetBO.setGynecologyNoOfChildren( patientSysExamDetail.getGynecologyNoOfChildren());
			caseSheetBO.setGynecologyLastConfinementOn(patientSysExamDetail.getGynecologyLastConfinementOn());
			caseSheetBO.setGynecologyVaginalDischarge( patientSysExamDetail.getGynecologyVaginalDischarge() );
			caseSheetBO.setGynecologyProlapse( patientSysExamDetail.getGynecologyProlapse());
			caseSheetBO.setGynecologyUSGAbdomen( patientSysExamDetail.getGynecologyUSGAbdomen());
		}

		//Get Patient Dental Detail
		if(dentalPatientDetails!=null){
			caseSheetBO.setTotalNoOfTeeth(dentalPatientDetails.getTotalNoOfTeeth());
			caseSheetBO.setTotalNoOfDefectiveTeeth(dentalPatientDetails.getTotalNoOfDefectiveTeeth());
			caseSheetBO.setTotalNoOfDentalPoints(dentalPatientDetails.getTotalNoOfDentalPoints());
			caseSheetBO.setTotalMissing(dentalPatientDetails.getTotalMissing());
			caseSheetBO.setTotalUnsaveable(dentalPatientDetails.getTotalUnsaveable());
			caseSheetBO.setConditionOfGums(dentalPatientDetails.getConditionOfGums());
			caseSheetBO.setRemarks(dentalPatientDetails.getRemarks());

			if(dentalPatientDetails.getDentalMissingTeethDetails()!=null){
				caseSheetBO.setMissedTeethUL1(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL1());
				caseSheetBO.setMissedTeethUL2(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL2());
				caseSheetBO.setMissedTeethUL3(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL3());
				caseSheetBO.setMissedTeethUL4(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL4());
				caseSheetBO.setMissedTeethUL5(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL5());
				caseSheetBO.setMissedTeethUL6(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL6());
				caseSheetBO.setMissedTeethUL7(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL7());
				caseSheetBO.setMissedTeethUL8(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL8());

				caseSheetBO.setMissedTeethLL1(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL1());
				caseSheetBO.setMissedTeethLL2(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL2());
				caseSheetBO.setMissedTeethLL3(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL3());
				caseSheetBO.setMissedTeethLL4(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL4());
				caseSheetBO.setMissedTeethLL5(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL5());
				caseSheetBO.setMissedTeethLL6(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL6());
				caseSheetBO.setMissedTeethLL7(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL7());
				caseSheetBO.setMissedTeethLL8(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL8());

				caseSheetBO.setMissedTeethLR1(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR1());
				caseSheetBO.setMissedTeethLR2(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR2());
				caseSheetBO.setMissedTeethLR3(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR3());
				caseSheetBO.setMissedTeethLR4(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR4());
				caseSheetBO.setMissedTeethLR5(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR5());
				caseSheetBO.setMissedTeethLR6(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR6());
				caseSheetBO.setMissedTeethLR7(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR7());
				caseSheetBO.setMissedTeethLR8(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR8());

				caseSheetBO.setMissedTeethUR1(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR1());
				caseSheetBO.setMissedTeethUR2(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR2());
				caseSheetBO.setMissedTeethUR3(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR3());
				caseSheetBO.setMissedTeethUR4(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR4());
				caseSheetBO.setMissedTeethUR5(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR5());
				caseSheetBO.setMissedTeethUR6(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR6());
				caseSheetBO.setMissedTeethUR7(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR7());
				caseSheetBO.setMissedTeethUR8(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR8());
			}
			if(dentalPatientDetails.getDentalUnsaveableTeethDetails()!=null){
				caseSheetBO.setUnsaveableTeethUL1(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL1());
				caseSheetBO.setUnsaveableTeethUL2(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL2());
				caseSheetBO.setUnsaveableTeethUL3(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL3());
				caseSheetBO.setUnsaveableTeethUL4(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL4());
				caseSheetBO.setUnsaveableTeethUL5(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL5());
				caseSheetBO.setUnsaveableTeethUL6(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL6());
				caseSheetBO.setUnsaveableTeethUL7(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL7());
				caseSheetBO.setUnsaveableTeethUL8(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL8());

				caseSheetBO.setUnsaveableTeethLL1(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL1());
				caseSheetBO.setUnsaveableTeethLL2(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL2());
				caseSheetBO.setUnsaveableTeethLL3(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL3());
				caseSheetBO.setUnsaveableTeethLL4(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL4());
				caseSheetBO.setUnsaveableTeethLL5(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL5());
				caseSheetBO.setUnsaveableTeethLL6(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL6());
				caseSheetBO.setUnsaveableTeethLL7(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL7());
				caseSheetBO.setUnsaveableTeethLL8(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL8());

				caseSheetBO.setUnsaveableTeethLR1(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR1());
				caseSheetBO.setUnsaveableTeethLR2(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR2());
				caseSheetBO.setUnsaveableTeethLR3(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR3());
				caseSheetBO.setUnsaveableTeethLR4(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR4());
				caseSheetBO.setUnsaveableTeethLR5(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR5());
				caseSheetBO.setUnsaveableTeethLR6(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR6());
				caseSheetBO.setUnsaveableTeethLR7(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR7());
				caseSheetBO.setUnsaveableTeethLR8(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR8());

				caseSheetBO.setUnsaveableTeethUR1(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR1());
				caseSheetBO.setUnsaveableTeethUR2(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR2());
				caseSheetBO.setUnsaveableTeethUR3(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR3());
				caseSheetBO.setUnsaveableTeethUR4(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR4());
				caseSheetBO.setUnsaveableTeethUR5(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR5());
				caseSheetBO.setUnsaveableTeethUR6(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR6());
				caseSheetBO.setUnsaveableTeethUR7(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR7());
				caseSheetBO.setUnsaveableTeethUR8(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR8());
			}
		}
		return caseSheetBO;
	}

	@Override
	public boolean saveCaseSheetData(CaseSheetBO caseSheetBo, long userId, long hospitalId) {
		boolean bResult = false;
		AppointmentRegister appointmetRegister =null;
		EyeEnt eyeEntDetail=new EyeEnt();
		SysExam sysExamDetail=new SysExam();
		DentalDetails dentalDetails=new DentalDetails();
		DentalMissingTeethDetails dentalMissingTeethDetails= new DentalMissingTeethDetails();
		DentalUnsaveableTeethDetails dentalUnsaveableTeethDetails=new DentalUnsaveableTeethDetails();
		List<InvestigationHeader> invHeaderList=new ArrayList<InvestigationHeader>();
		MedicalBoardDetail medicalBoardDetail=new MedicalBoardDetail();
		MasStatus status=null;
		MasStatus appStatus=null;
		try {
			// get Appointment Register
			appointmetRegister=iMedicalBoardDao.findByAppointmentId(caseSheetBo.getAppointmentId());
			appStatus=iMedicalBoardDao.getMasStatus("Appointment_Register","15");
			status = iMedicalBoardDao.getMasStatus("INVESTIGATION_DETAILS","C");
			appointmetRegister.setStatusId(appStatus.getStatusId());

			for(InvestigationHeader invHeader:caseSheetBo.getInvestigationHeaderList()) {
				InvestigationHeader invHeader1=iMedicalBoardDao.findByHeaderId(invHeader.getHeaderId());
				invHeader1.setApprovedBy(userId);
				invHeader1.setApprovedDate(LocalDateTime.now());

				List<InvestigationDetails> invDetailList= new ArrayList<InvestigationDetails>();

				for (InvestigationDetails invDetails : invHeader.getInvestigationDetailsList()) {
					InvestigationDetails investigationDetails1 = iMedicalBoardDao.findByDetailId(invDetails.getDetailId());
					investigationDetails1.setStatusId(status.getStatusId());
					investigationDetails1.setResult(invDetails.getResult());
					investigationDetails1.setLastChgDate(LocalDateTime.now());
					invDetailList.add(investigationDetails1);
				}
				invHeader.setInvestigationDetailsList(invDetailList);
				invHeaderList.add(invHeader1);
			}

			appointmetRegister.setInvestigationHeader(invHeaderList);

			status = iMedicalBoardDao.getMasStatus("DENTAL_DETAILS","A");
			//dentalDetails =appointmetRegister.getDentalDetails();
			dentalDetails.setAppointmentId(caseSheetBo.getAppointmentId());
			dentalDetails.setPatientId(caseSheetBo.getPatientDetails().getPatientId());
			dentalDetails.setLastChgBy(userId);
			dentalDetails.setCreatedBy(userId);
			dentalDetails.setRemarks(caseSheetBo.getRemarks());
			dentalDetails.setTotalNoOfTeeth(caseSheetBo.getTotalNoOfTeeth());
			dentalDetails.setTotalNoOfDentalPoints(caseSheetBo.getTotalNoOfDentalPoints());
			dentalDetails.setTotalNoOfDefectiveTeeth(caseSheetBo.getTotalNoOfDefectiveTeeth());
			dentalDetails.setTotalMissing(caseSheetBo.getTotalMissing());
			dentalDetails.setTotalUnsaveable(caseSheetBo.getTotalUnsaveable());
			dentalDetails.setMedicalOfficerId(caseSheetBo.getMedicalOfficerId());
			dentalDetails.setConditionOfGums(caseSheetBo.getConditionOfGums());
			dentalDetails.setStatusId(status.getStatusId());

			dentalMissingTeethDetails.setDentalDetails(dentalDetails);
			if(dentalDetails.getDentalMissingTeethDetails() !=null)
				dentalMissingTeethDetails=dentalDetails.getDentalMissingTeethDetails();

			dentalMissingTeethDetails.setMissedTeethLL1(caseSheetBo.getMissedTeethLL1());
			dentalMissingTeethDetails.setMissedTeethLL2(caseSheetBo.getMissedTeethLL2());
			dentalMissingTeethDetails.setMissedTeethLL3(caseSheetBo.getMissedTeethLL3());
			dentalMissingTeethDetails.setMissedTeethLL4(caseSheetBo.getMissedTeethLL4());
			dentalMissingTeethDetails.setMissedTeethLL5(caseSheetBo.getMissedTeethLL5());
			dentalMissingTeethDetails.setMissedTeethLL6(caseSheetBo.getMissedTeethLL6());
			dentalMissingTeethDetails.setMissedTeethLL7(caseSheetBo.getMissedTeethLL7());
			dentalMissingTeethDetails.setMissedTeethLL8(caseSheetBo.getMissedTeethLL8());

			dentalMissingTeethDetails.setMissedTeethLR1(caseSheetBo.getMissedTeethLR1());
			dentalMissingTeethDetails.setMissedTeethLR2(caseSheetBo.getMissedTeethLR2());
			dentalMissingTeethDetails.setMissedTeethLR3(caseSheetBo.getMissedTeethLR3());
			dentalMissingTeethDetails.setMissedTeethLR4(caseSheetBo.getMissedTeethLR4());
			dentalMissingTeethDetails.setMissedTeethLR5(caseSheetBo.getMissedTeethLR5());
			dentalMissingTeethDetails.setMissedTeethLR6(caseSheetBo.getMissedTeethLR6());
			dentalMissingTeethDetails.setMissedTeethLR7(caseSheetBo.getMissedTeethLR7());
			dentalMissingTeethDetails.setMissedTeethLR8(caseSheetBo.getMissedTeethLR8());

			dentalMissingTeethDetails.setMissedTeethUL1(caseSheetBo.getMissedTeethUL1());
			dentalMissingTeethDetails.setMissedTeethUL2(caseSheetBo.getMissedTeethUL2());
			dentalMissingTeethDetails.setMissedTeethUL3(caseSheetBo.getMissedTeethUL3());
			dentalMissingTeethDetails.setMissedTeethUL4(caseSheetBo.getMissedTeethUL4());
			dentalMissingTeethDetails.setMissedTeethUL5(caseSheetBo.getMissedTeethUL5());
			dentalMissingTeethDetails.setMissedTeethUL6(caseSheetBo.getMissedTeethUL6());
			dentalMissingTeethDetails.setMissedTeethUL7(caseSheetBo.getMissedTeethUL7());
			dentalMissingTeethDetails.setMissedTeethUL8(caseSheetBo.getMissedTeethUL8());

			dentalMissingTeethDetails.setMissedTeethUR1(caseSheetBo.getMissedTeethUR1());
			dentalMissingTeethDetails.setMissedTeethUR2(caseSheetBo.getMissedTeethUR2());
			dentalMissingTeethDetails.setMissedTeethUR3(caseSheetBo.getMissedTeethUR3());
			dentalMissingTeethDetails.setMissedTeethUR4(caseSheetBo.getMissedTeethUR4());
			dentalMissingTeethDetails.setMissedTeethUR5(caseSheetBo.getMissedTeethUR5());
			dentalMissingTeethDetails.setMissedTeethUR6(caseSheetBo.getMissedTeethUR6());
			dentalMissingTeethDetails.setMissedTeethUR7(caseSheetBo.getMissedTeethUR7());
			dentalMissingTeethDetails.setMissedTeethUR8(caseSheetBo.getMissedTeethUR8());

			dentalDetails.setDentalMissingTeethDetails(dentalMissingTeethDetails);

			/*****************************/

			dentalUnsaveableTeethDetails.setDentalDetails(dentalDetails);
			if(dentalDetails.getDentalUnsaveableTeethDetails() !=null)
				dentalUnsaveableTeethDetails=dentalDetails.getDentalUnsaveableTeethDetails();

			dentalUnsaveableTeethDetails.setUnsaveableTeethLL1(caseSheetBo.getMissedTeethLL1());
			dentalUnsaveableTeethDetails.setUnsaveableTeethLL2(caseSheetBo.getMissedTeethLL2());
			dentalUnsaveableTeethDetails.setUnsaveableTeethLL3(caseSheetBo.getMissedTeethLL3());
			dentalUnsaveableTeethDetails.setUnsaveableTeethLL4(caseSheetBo.getMissedTeethLL4());
			dentalUnsaveableTeethDetails.setUnsaveableTeethLL5(caseSheetBo.getMissedTeethLL5());
			dentalUnsaveableTeethDetails.setUnsaveableTeethLL6(caseSheetBo.getMissedTeethLL6());
			dentalUnsaveableTeethDetails.setUnsaveableTeethLL7(caseSheetBo.getMissedTeethLL7());
			dentalUnsaveableTeethDetails.setUnsaveableTeethLL8(caseSheetBo.getMissedTeethLL8());

			dentalUnsaveableTeethDetails.setUnsaveableTeethLR1(caseSheetBo.getUnsaveableTeethLR1());
			dentalUnsaveableTeethDetails.setUnsaveableTeethLR2(caseSheetBo.getUnsaveableTeethLR2());
			dentalUnsaveableTeethDetails.setUnsaveableTeethLR3(caseSheetBo.getUnsaveableTeethLR3());
			dentalUnsaveableTeethDetails.setUnsaveableTeethLR4(caseSheetBo.getUnsaveableTeethLR4());
			dentalUnsaveableTeethDetails.setUnsaveableTeethLR5(caseSheetBo.getUnsaveableTeethLR5());
			dentalUnsaveableTeethDetails.setUnsaveableTeethLR6(caseSheetBo.getUnsaveableTeethLR6());
			dentalUnsaveableTeethDetails.setUnsaveableTeethLR7(caseSheetBo.getUnsaveableTeethLR7());
			dentalUnsaveableTeethDetails.setUnsaveableTeethLR8(caseSheetBo.getUnsaveableTeethLR8());

			dentalUnsaveableTeethDetails.setUnsaveableTeethUL1(caseSheetBo.getUnsaveableTeethUL1());
			dentalUnsaveableTeethDetails.setUnsaveableTeethUL2(caseSheetBo.getUnsaveableTeethUL2());
			dentalUnsaveableTeethDetails.setUnsaveableTeethUL3(caseSheetBo.getUnsaveableTeethUL3());
			dentalUnsaveableTeethDetails.setUnsaveableTeethUL4(caseSheetBo.getUnsaveableTeethUL4());
			dentalUnsaveableTeethDetails.setUnsaveableTeethUL5(caseSheetBo.getUnsaveableTeethUL5());
			dentalUnsaveableTeethDetails.setUnsaveableTeethUL6(caseSheetBo.getUnsaveableTeethUL6());
			dentalUnsaveableTeethDetails.setUnsaveableTeethUL7(caseSheetBo.getUnsaveableTeethUL7());
			dentalUnsaveableTeethDetails.setUnsaveableTeethUL8(caseSheetBo.getUnsaveableTeethUL8());

			dentalUnsaveableTeethDetails.setUnsaveableTeethUR1(caseSheetBo.getUnsaveableTeethUR1());
			dentalUnsaveableTeethDetails.setUnsaveableTeethUR2(caseSheetBo.getUnsaveableTeethUR2());
			dentalUnsaveableTeethDetails.setUnsaveableTeethUR3(caseSheetBo.getUnsaveableTeethUR3());
			dentalUnsaveableTeethDetails.setUnsaveableTeethUR4(caseSheetBo.getUnsaveableTeethUR4());
			dentalUnsaveableTeethDetails.setUnsaveableTeethUR5(caseSheetBo.getUnsaveableTeethUR5());
			dentalUnsaveableTeethDetails.setUnsaveableTeethUR6(caseSheetBo.getUnsaveableTeethUR6());
			dentalUnsaveableTeethDetails.setUnsaveableTeethUR7(caseSheetBo.getUnsaveableTeethUR7());
			dentalUnsaveableTeethDetails.setUnsaveableTeethUR8(caseSheetBo.getUnsaveableTeethUR8());
			dentalDetails.setDentalUnsaveableTeethDetails(dentalUnsaveableTeethDetails);
			dentalDetails.setAppointmetRegister(appointmetRegister);
			appointmetRegister.setDentalDetails(dentalDetails);




			if(appointmetRegister.getEyeEnt()!=null)
				eyeEntDetail=appointmetRegister.getEyeEnt();

			eyeEntDetail.setAppointmentId(caseSheetBo.getAppointmentId());
			eyeEntDetail.setAppointmetRegister(appointmetRegister);

			eyeEntDetail.setHearingAudiometryRecord(caseSheetBo.getHearingAudiometryRecord());
			eyeEntDetail.setHearingCVBoth(caseSheetBo.getHearingCVBoth());
			eyeEntDetail.setHearingFWBoth(caseSheetBo.getHearingCVBoth());
			eyeEntDetail.setHearingFWL(caseSheetBo.getHearingFWL());
			eyeEntDetail.setHearingFWR(caseSheetBo.getHearingFWR());
			eyeEntDetail.setHearingLCV(caseSheetBo.getHearingLCV());
			eyeEntDetail.setHearingMobilityL(caseSheetBo.getHearingMobilityL());
			eyeEntDetail.setHearingMobilityR(caseSheetBo.getHearingMobilityR());
			eyeEntDetail.setHearingNoseThroatSinuses(caseSheetBo.getHearingNoseThroatSinuses());
			eyeEntDetail.setHearingRCV(caseSheetBo.getHearingRCV());
			eyeEntDetail.setHearingTympMembraneLeft(caseSheetBo.getHearingTympMembraneLeft());
			eyeEntDetail.setHearingTympMembraneRight(caseSheetBo.getHearingTympMembraneRight());
			eyeEntDetail.setVisionColourPercaption(caseSheetBo.getVisionColourPercaption());
			eyeEntDetail.setVisionDistVsnWithGlsL(caseSheetBo.getVisionDistVsnWithGlsL());
			eyeEntDetail.setVisionDistVsnWithGlsR(caseSheetBo.getVisionDistVsnWithGlsR());
			eyeEntDetail.setVisionDistVsnWithoutGlsL(caseSheetBo.getVisionDistVsnWithGlsL()); 
			eyeEntDetail.setVisionDistVsnwithoutGlsR(caseSheetBo.getVisionDistVsnwithoutGlsR());
			eyeEntDetail.setVisionNearVsnWithGlsL(caseSheetBo.getVisionNearVsnWithGlsL());
			eyeEntDetail.setVisionNearVsnWithGlsR(caseSheetBo.getVisionNearVsnWithGlsR());
			eyeEntDetail.setVisionNearVsnWithoutGlsL(caseSheetBo.getVisionNearVsnWithoutGlsL());
			eyeEntDetail.setVisionNearVsnWithoutGlsR(caseSheetBo.getVisionNearVsnWithoutGlsR());
			eyeEntDetail.setStatus("Y");
			appointmetRegister.setEyeEnt(eyeEntDetail);

			if(appointmetRegister.getSysExam()!=null)
				sysExamDetail=appointmetRegister.getSysExam();

			sysExamDetail.setAppointmentId(caseSheetBo.getAppointmentId());
			sysExamDetail.setAppointmetRegister(appointmetRegister);
			sysExamDetail.setPhyCapHeight(caseSheetBo.getPhyCapHeight());
			sysExamDetail.setPhyCapWeight(caseSheetBo.getPhyCapWeight());
			sysExamDetail.setPhyCapOverWeight(caseSheetBo.getPhyCapOverWeight());
			sysExamDetail.setPhyCapIdealWeight(caseSheetBo.getPhyCapIdealWeight());
			sysExamDetail.setPhyCapBMI(caseSheetBo.getPhyCapBMI());
			sysExamDetail.setPhyCapWaist(caseSheetBo.getPhyCapWaist());
			sysExamDetail.setPhyCapHip(caseSheetBo.getPhyCapHip());
			sysExamDetail.setPhyCapWHR(caseSheetBo.getPhyCapWHR());
			sysExamDetail.setPhyCapChestFullexpiration(caseSheetBo.getPhyCapChestFullexpiration());
			sysExamDetail.setPhyCapRangeOfExpansion(caseSheetBo.getPhyCapRangeOfExpansion());
			sysExamDetail.setPhyCapSportsman(caseSheetBo.getPhyCapSportsman());
			sysExamDetail.setCardioPulse(caseSheetBo.getCardioPulse());
			sysExamDetail.setCardioBP(caseSheetBo.getCardioBP());
			sysExamDetail.setCardioPeripheralPulsation(caseSheetBo.getCardioPeripheralPulsation());
			sysExamDetail.setCardioHeartSize(caseSheetBo.getCardioHeartSize());
			sysExamDetail.setCardioSounds(caseSheetBo.getCardioSounds());
			sysExamDetail.setCardioRhythm(caseSheetBo.getCardioRhythm());
			sysExamDetail.setRespiratorySystem(caseSheetBo.getRespiratorySystem());
			sysExamDetail.setGastroLiver(caseSheetBo.getGastroLiver());
			sysExamDetail.setGastroSpleen(caseSheetBo.getGastroSpleen());
			sysExamDetail.setCentralHigherMentalFunction(caseSheetBo.getCentralHigherMentalFunction());
			sysExamDetail.setCentralSpeech(caseSheetBo.getCentralSpeech());
			sysExamDetail.setCentralReflexes(caseSheetBo.getCentralReflexes());
			sysExamDetail.setCentralTremors(caseSheetBo.getCentralTremors());
			sysExamDetail.setCentralSelfBalancing(caseSheetBo.getCentralSelfBalancing());
			sysExamDetail.setLocomotorSystem(caseSheetBo.getLocomotorSystem());
			sysExamDetail.setSpine(caseSheetBo.getSpine());
			sysExamDetail.setHernia(caseSheetBo.getHernia());
			sysExamDetail.setHydrocele(caseSheetBo.getHydrocele());
			sysExamDetail.setHemorrhoids(caseSheetBo.getHemorrhoids());
			sysExamDetail.setBreast(caseSheetBo.getBreast());
			sysExamDetail.setGynecologyMenstrualHistory(caseSheetBo.getGynecologyMenstrualHistory());
			sysExamDetail.setGynecologyLMP(caseSheetBo.getGynecologyLMP());
			sysExamDetail.setGynecologyNoOfPregnancy(caseSheetBo.getGynecologyNoOfPregnancy());
			sysExamDetail.setGynecologyNoOfAbortions(caseSheetBo.getGynecologyNoOfAbortions());
			sysExamDetail.setGynecologyNoOfChildren(caseSheetBo.getGynecologyNoOfChildren());
			sysExamDetail.setGynecologyLastConfinementOn(caseSheetBo.getGynecologyLastConfinementOn());
			sysExamDetail.setGynecologyVaginalDischarge(caseSheetBo.getGynecologyVaginalDischarge());
			sysExamDetail.setGynecologyProlapse(caseSheetBo.getGynecologyProlapse());
			sysExamDetail.setGynecologyUSGAbdomen(caseSheetBo.getGynecologyUSGAbdomen());
			sysExamDetail.setStatus("Y"); 
			appointmetRegister.setSysExam(sysExamDetail);

			List<PatientDisability> patDisabilitieList=new ArrayList<PatientDisability>();
			//PatientDisability patDisability=null;
			for(PatientDisability paDisability:caseSheetBo.getPatientDisability()) {
				/*if(paDisability.getDisabilityId() != null && paDisability.getDisabilityId()>0 ) {

					patDisability= iMedicalBoardDao.getPatientDissabliyById(paDisability.getDisabilityId());

					patDisability.setAppoinmentId(caseSheetBo.getAppointmentId());
					patDisability.setUserDefinedIcd(paDisability.getUserDefinedIcd());
					patDisability.setPlaceOfOrigin(paDisability.getPlaceOfOrigin());
					patDisability.setDateOfOrigin(paDisability.getDateOfOrigin());
					patDisability.setCategoryId(paDisability.getCategoryId());
					patDisability.setLastChgBy(userId);
					patDisability.setPreviousMedCatDate(paDisability.getPreviousMedCatDate());
					paDisability.setNextMedCatDate(paDisability.getNextMedCatDate());
					patDisability.setLastChgDate(LocalDateTime.now());
					patDisability.setDisPeriodInWeeks(paDisability.getDisPeriodInWeeks());
					patDisability.setPermanent(paDisability.isPermanent());
					patDisability.setAppointmentRegister(appointmetRegister);

					List <MbTreatAdvice> mbTreatAdviceList=new ArrayList<MbTreatAdvice>();
					for(MbTreatAdvice advice:paDisability.getMbTreatAdvices()) {
						if(advice.getId() !=null && advice.getId()>0) {
							MbTreatAdvice mbTAdvice=iMedicalBoardDao.getTreatAdviceById(advice.getId());
							mbTAdvice.setAdvice(advice.getAdvice());
							mbTAdvice.setCreatedDate(mbTAdvice.getCreatedDate());
							mbTAdvice.setLastChgBy(userId);
							mbTAdvice.setPatientDisability(patDisability);
							mbTreatAdviceList.add(mbTAdvice);
						}else {
							advice.setPatientDisability(patDisability);
							advice.setCreatedBy(userId);
							mbTreatAdviceList.add(advice);
						}

					}
					patDisability.setMbTreatAdvices(mbTreatAdviceList);

					List<MbTreatment> mbTreatmentList =new ArrayList<MbTreatment>();
					for(MbTreatment treatment:paDisability.getMbTreatments() ) {
						if(treatment.getId() !=null && treatment.getId() >0) {

							MbTreatment mTreatment=iMedicalBoardDao.getTreatmentById(treatment.getId());
							mTreatment.setItemId(treatment.getItemId());
							mTreatment.setFrequencyId(treatment.getFrequencyId());
							mTreatment.setRemark(treatment.getRemark());
							mTreatment.setCreatedDate(mTreatment.getCreatedDate());
							mTreatment.setLastChgBy(userId);
							mTreatment.setUserDefinedDrug(treatment.getUserDefinedDrug());
							mTreatment.setPatientDisability(paDisability);
							mbTreatmentList.add(mTreatment);
						}else {
							treatment.setPatientDisability(paDisability);
							treatment.setCreatedBy(userId);
							mbTreatmentList.add(treatment);
						}
					}

					patDisability.setMbTreatments(mbTreatmentList);
					patDisabilitieList.add(patDisability);

				}else {*/
				paDisability.setDisabilityId(null);
				paDisability.setAppoinmentId(caseSheetBo.getAppointmentId());
				if(paDisability.getCreatedBy()==null || paDisability.getCreatedBy()==0)
					paDisability.setCreatedBy(userId);

				paDisability.setLastChgBy(userId);
				paDisability.setStatus("Y");

				if(paDisability.getMbTreatAdvices()!=null) {
					List<MbTreatAdvice> mbTreatAdvicesList=new ArrayList<MbTreatAdvice>();
					for(MbTreatAdvice mbTAdvice:paDisability.getMbTreatAdvices()) {
						mbTAdvice.setId(null);
						if(mbTAdvice.getCreatedBy()==null || mbTAdvice.getCreatedBy()==0)
							mbTAdvice.setCreatedBy(userId);

						mbTAdvice.setLastChgBy(userId);
						mbTAdvice.setPatientDisability(paDisability);
						mbTreatAdvicesList.add(mbTAdvice); 
					}
					paDisability.setMbTreatAdvices(mbTreatAdvicesList);
				}

				if(paDisability.getMbTreatments()!=null) {
					List<MbTreatment> mbTreatmentList=new ArrayList<MbTreatment>();
					for(MbTreatment mbTreat:paDisability.getMbTreatments()) {
						mbTreat.setId(null);
						if(mbTreat.getCreatedBy()==null || mbTreat.getCreatedBy()==0)
							mbTreat.setCreatedBy(userId); 

						mbTreat.setLastChgBy(userId);
						mbTreat.setPatientDisability(paDisability);
						mbTreatmentList.add(mbTreat);
					}
					paDisability.setMbTreatments(mbTreatmentList);
				}

				if(paDisability.getMbRestrictions()!=null) {
					List<MedicalBoardRestrictionDetail> medicalBoardRestrictionDetailList = new ArrayList<MedicalBoardRestrictionDetail>();
					for (MedicalBoardRestrictionDetail medicalBoardRestrictionDetail : paDisability.getMbRestrictions()) {
						medicalBoardRestrictionDetail.setId(null);
						medicalBoardRestrictionDetail.setPatientDisability(paDisability);
						medicalBoardRestrictionDetailList.add(medicalBoardRestrictionDetail);
					}
					paDisability.setMbRestrictions(medicalBoardRestrictionDetailList);
				}

				paDisability.setAppointmentRegister(appointmetRegister);
				patDisabilitieList.add(paDisability);
			}
			/*}
			try {
				//get previous disability list
				long maxMBAppointmentId=iMedicalBoardDao.getMaxMBAppointmentId(appointmetRegister.getPatientId());
				List<PatientDisability> prevDisabilityList=iMedicalBoardDao.getPreviousDisability(maxMBAppointmentId);

				//get current disability list
				List<PatientDisability> curSavedDisabilityList=iMedicalBoardDao.getPreviousDisability(caseSheetBo.getAppointmentId());

				//remove disability form prevDisabilityList which is exists on curSavedDisabilityList
				for (PatientDisability patientDisability : curSavedDisabilityList) { 
					prevDisabilityList.removeIf(disability ->disability.getIcdId().equals(patientDisability.getIcdId()));
				}

				for (PatientDisability patientDisability : prevDisabilityList) {

					PatientDisability patientDisabilityNew= new PatientDisability();

					patientDisabilityNew.setAppoinmentId(appointmetRegister.getAppointmentId());
					patientDisabilityNew.setIcdId(patientDisability.getIcdId());
					patientDisabilityNew.setUserDefinedIcd(patientDisability.getUserDefinedIcd());
					patientDisabilityNew.setPlaceOfOrigin(patientDisability.getPlaceOfOrigin());
					patientDisabilityNew.setDateOfOrigin(patientDisability.getDateOfOrigin());
					patientDisabilityNew.setCategoryId(patientDisability.getCategoryId());
					patientDisabilityNew.setLastChgBy(patientDisability.getLastChgBy());
					patientDisabilityNew.setPreviousMedCatDate(patientDisability.getPreviousMedCatDate());
					patientDisabilityNew.setNextMedCatDate(patientDisability.getNextMedCatDate());
					patientDisabilityNew.setCreatedBy(patientDisability.getCreatedBy());
					patientDisabilityNew.setCreatedDate(patientDisability.getCreatedDate());
					patientDisabilityNew.setLastChgDate(patientDisability.getLastChgDate());
					patientDisabilityNew.setStatus(patientDisability.getStatus());
					patientDisabilityNew.setDisPeriodInWeeks(patientDisability.getDisPeriodInWeeks());
					patientDisabilityNew.setPermanent(patientDisability.isPermanent());
					patientDisabilityNew.setAppointmentRegister(appointmetRegister);

					List<MbTreatAdvice> mbTreatAdvicesList=new ArrayList<MbTreatAdvice>();
					for(MbTreatAdvice mbTAdvice:patientDisability.getMbTreatAdvices()) {

						MbTreatAdvice mbTAdviceNew=new MbTreatAdvice();

						mbTAdviceNew.setAdvice(mbTAdvice.getAdvice());
						mbTAdviceNew.setCreatedBy(mbTAdvice.getCreatedBy());
						mbTAdviceNew.setCreatedDate(mbTAdvice.getCreatedDate());
						mbTAdviceNew.setLastChgBy(mbTAdvice.getLastChgBy());
						mbTAdviceNew.setLastChgDate(mbTAdvice.getLastChgDate());
						mbTAdviceNew.setPatientDisability(patientDisabilityNew);

						mbTreatAdvicesList.add(mbTAdviceNew); 
					}
					patientDisabilityNew.setMbTreatAdvices(mbTreatAdvicesList);

					List<MbTreatment> mbTreatmentList=new ArrayList<MbTreatment>();
					for(MbTreatment mbTreat:patientDisability.getMbTreatments()) {

						MbTreatment mbTreatNew = new MbTreatment();

						mbTreatNew.setCreatedBy(mbTreat.getCreatedBy());
						mbTreatNew.setCreatedDate(mbTreat.getCreatedDate());
						mbTreatNew.setFrequencyId(mbTreat.getFrequencyId());
						mbTreatNew.setItemId(mbTreat.getItemId());
						mbTreatNew.setUserDefinedDrug(mbTreat.getUserDefinedDrug());
						mbTreatNew.setLastChgBy(mbTreat.getLastChgBy());
						mbTreatNew.setLastChgDate(mbTreat.getLastChgDate());
						mbTreatNew.setPatientDisability(patientDisabilityNew);
						mbTreatNew.setRemark(mbTreat.getRemark());

						mbTreatmentList.add(mbTreatNew);
					}
					patientDisabilityNew.setMbTreatments(mbTreatmentList);

					patDisabilitieList.add(patientDisabilityNew);
				}
				//curSavedDisabilityList.stream().map( map ->prevDisabilityList.removeIf(disability -> disability.getIcdId().equals(map.getIcdId()) ));

			}catch (NullPointerException e) {}*/

			appointmetRegister.setPatientDisabilityList(patDisabilitieList);
			if(appointmetRegister.getMedicalBoardDetail()!=null)
				medicalBoardDetail=appointmetRegister.getMedicalBoardDetail();

			medicalBoardDetail.setAppointmentId(caseSheetBo.getAppointmentId());
			medicalBoardDetail.setAppointmetRegister(appointmetRegister);
			medicalBoardDetail.setReferredHospital(caseSheetBo.getReferredHospital());
			medicalBoardDetail.setBriefSummaryOfCase(caseSheetBo.getBriefSummaryOfCase());
			medicalBoardDetail.setPresentCondition(caseSheetBo.getPresentCondition());
			medicalBoardDetail.setReferredSpecialist(caseSheetBo.getReferredSpecialist());
			medicalBoardDetail.setReferralPurpose(caseSheetBo.getReferralPurpose());

			appointmetRegister.setMedicalBoardDetail(medicalBoardDetail);

			bResult =iMedicalBoardDao.saveCaseSheetData(appointmetRegister);

		}catch(Exception ie) {
			log.error("Error Occured : ", ie);
			bResult=false;
		}
		return bResult;
	}

	@Override
	public Map<String, Object> getConnection() {
		Map<String, Object> map =null;
		try {
			map=iMedicalBoardDao.getConnection();
		}catch (Exception e) {
			log.error("Error Occured : ", e);

		}
		return map;
	}

	@Override
	public MedicalBoardBO getMedicalBoardDetails(long appointmentId,List<String> roles) {
		MedicalBoardBO medicalBoardBO=null;
		PatientBo patientBO=null;
		Patient patient = null;
		long maxMBAppointmentId=0;
		List<PatientDisability> prevDisabilityList=null;

		MedicalBoardDetail medicalBoardDetail=null;
		boolean inOpinionFlag=false;
		AppointmentRegister appointMent = iMedicalBoardDao.findByAppointmentId(appointmentId);
		if(appointMent==null)
			throw new NotFoundException(messageSource.getMessage("7", null, LocaleContextHolder.getLocale()));
		inOpinionFlag=appointMent.getIsOpinion();

		patient=appointMent.getPatient();
		patientBO = new PatientBo();
		patientBO.setPatientId(patient.getPatientId());
		patientBO.setPatientName(patient.getPatientName());
		patientBO.setRelationId(patient.getMasRelation().getRelationId());
		patientBO.setRankId(patient.getMasRank().getRankId());
		patientBO.setRelationName(patient.getMasRelation().getRelationName());
		patientBO.setRankName(patient.getMasRank().getRankName());
		patientBO.setPatientServiceNo(patient.getPatientServiceNo());
		patientBO.setPatientHINNO(patient.getPatientHINNO());
		patientBO.setPatientUnitName(patient.getMasUnit().getUnitName());
		patientBO.setPatientBranchTrade(patient.getMasBranchTrade().getBtCode());
		patientBO.setPatientDOB(patient.getPatientDOB()); 
		patientBO.setPatientGender(AwamssUtil.calculateAge(patient.getPatientDOB(),LocalDate.now()) +"/" +patient.getPatientGender()); 
		patientBO.setPatientCommType(patient.getTypeOfComm()); 
		patientBO.setPatientAddress(patient.getPatientAddress()); 
		patientBO.setPatientDOC(patient.getPatientDOC()); 
		patientBO.setPatientContactNo(patient.getPatientContactNo()); 

		try {
			String preMedCat=iMedicalBoardDao.getPrevMedicalCat(patient.getPatientId());
			patientBO.setPrevMedicalCat(preMedCat);
		}catch(NullPointerException e) {}

		try {
			maxMBAppointmentId=iMedicalBoardDao.getMaxMBAppointmentId(patient.getPatientId());
			prevDisabilityList=iMedicalBoardDao.getPreviousDisability(maxMBAppointmentId);
			String pastHist = prevDisabilityList.stream().map(map -> map.getUserDefinedIcd()).collect(Collectors.joining(","));
			patientBO.setPastMedHist(pastHist);
		}catch (NullPointerException e) {}

		medicalBoardBO=new MedicalBoardBO();
		medicalBoardBO.setPatientDetails(patientBO);
		medicalBoardBO.setAppointmentId(appointMent.getAppointmentId());
		medicalBoardBO.setMedicalBoardDocumentDetail(appointMent.getMBoardDocumentDetail());
		medicalBoardBO.setIsPermanent(appointMent.getIsPermanent() == null?false:appointMent.getIsPermanent());
		medicalBoardBO.setDisPeriodInWeeks(appointMent.getDisPeriodInWeeks());
		medicalBoardBO.setMedCatEffectiveFrom(appointMent.getMedCatEffectiveFrom());

		if(appointMent.getCategory()!=null) {
			medicalBoardBO.setCategoryId(appointMent.getCategoryId());
			medicalBoardBO.setCategoryName(appointMent.getCategory().getCategoryName());
			medicalBoardBO.setIsPermanent(appointMent.getIsPermanent());
			medicalBoardBO.setDisPeriodInWeeks(appointMent.getDisPeriodInWeeks());
			medicalBoardBO.setMedCatEffectiveFrom(appointMent.getMedCatEffectiveFrom());
		}

		if(appointMent.getArObservationList()!=null && !appointMent.getArObservationList().isEmpty()) {
			appointMent.getArObservationList().removeIf(observation -> observation.getStatus().equals("C"));
			medicalBoardBO.setArObservationDetails(appointMent.getArObservationList());
		}

		if(inOpinionFlag==true && roles.contains("MA")){
			try {
				medicalBoardBO.setPatientDisability(prevDisabilityList);
				medicalBoardDetail = iMedicalBoardDao.getMedicalBoardDetail(maxMBAppointmentId);

				medicalBoardBO.setBriefSummaryOfCase(medicalBoardDetail.getBriefSummaryOfCase());
				medicalBoardBO.setPresentCondition(medicalBoardDetail.getPresentCondition());
				medicalBoardBO.setReferredSpecialist(medicalBoardDetail.getReferredSpecialist());
				medicalBoardBO.setReferredHospital(medicalBoardDetail.getReferredHospital());
				medicalBoardBO.setReferralPurpose(medicalBoardDetail.getReferralPurpose());
				medicalBoardBO.setDateOfNextBoard(medicalBoardDetail.getDateOfNextBoard());
				medicalBoardBO.setPlaceOfNextBoard(medicalBoardDetail.getPlaceOfNextBoard());

			}catch (NullPointerException e) {}			

		}else{
			medicalBoardBO.setPatientDisability(appointMent.getPatientDisabilityList());
			medicalBoardDetail = appointMent.getMedicalBoardDetail();
			medicalBoardBO.setBriefSummaryOfCase(medicalBoardDetail.getBriefSummaryOfCase());
			medicalBoardBO.setPresentCondition(medicalBoardDetail.getPresentCondition());
			medicalBoardBO.setReferredSpecialist(medicalBoardDetail.getReferredSpecialist());
			medicalBoardBO.setReferredHospital(medicalBoardDetail.getReferredHospital());
			medicalBoardBO.setReferralPurpose(medicalBoardDetail.getReferralPurpose());
			medicalBoardBO.setDateOfNextBoard(medicalBoardDetail.getDateOfNextBoard());
			medicalBoardBO.setPlaceOfNextBoard(medicalBoardDetail.getPlaceOfNextBoard());
		}

		return medicalBoardBO;
	}

	@Override
	public boolean saveMedicalBoardData(MedicalBoardBO medicalBoardBO, long userId, long hospitalId,String actionStr) {
		AppointmentRegister appointmetRegister = null;
		MedicalBoardDetail medicalBoardDetail = new MedicalBoardDetail();
		List<ArObservation> arObservationDetails=new ArrayList<ArObservation>();

		appointmetRegister = iMedicalBoardDao.findByAppointmentId(medicalBoardBO.getAppointmentId());
		if(appointmetRegister==null)
			throw new NotFoundException(messageSource.getMessage("7", null, LocaleContextHolder.getLocale()));

		List<PatientDisability> patDisabilitieList = new ArrayList<PatientDisability>();

		for (PatientDisability paDisability : medicalBoardBO.getPatientDisability()) {

			paDisability.setAppoinmentId(medicalBoardBO.getAppointmentId());
			if(paDisability.getCreatedBy()==null || paDisability.getCreatedBy()==0)
				paDisability.setCreatedBy(userId);

			paDisability.setLastChgBy(userId);
			paDisability.setStatus("Y");
			if(paDisability.getMbTreatAdvices()!=null) {
				List<MbTreatAdvice> mbTreatAdvicesList = new ArrayList<MbTreatAdvice>();
				for (MbTreatAdvice mbTAdvice : paDisability.getMbTreatAdvices()) {
					if(mbTAdvice.getCreatedBy()==null || mbTAdvice.getCreatedBy()==0)
						mbTAdvice.setCreatedBy(userId);

					mbTAdvice.setLastChgBy(userId);
					mbTAdvice.setPatientDisability(paDisability);
					mbTreatAdvicesList.add(mbTAdvice); 
				}
				paDisability.setMbTreatAdvices(mbTreatAdvicesList);
			}
			if(paDisability.getMbTreatments()!=null) {
				List<MbTreatment> mbTreatmentList = new ArrayList<MbTreatment>();
				for (MbTreatment mbTreat : paDisability.getMbTreatments()) {
					if(mbTreat.getCreatedBy()==null || mbTreat.getCreatedBy()==0)
						mbTreat.setCreatedBy(userId); 

					mbTreat.setLastChgBy(userId);
					mbTreat.setPatientDisability(paDisability);
					mbTreatmentList.add(mbTreat);
				}
				paDisability.setMbTreatments(mbTreatmentList);
			}
			if(paDisability.getMbRestrictions()!=null) {
				List<MedicalBoardRestrictionDetail> medicalBoardRestrictionDetailList = new ArrayList<MedicalBoardRestrictionDetail>();
				for (MedicalBoardRestrictionDetail medicalBoardRestrictionDetail : paDisability.getMbRestrictions()) {
					medicalBoardRestrictionDetail.setPatientDisability(paDisability);
					medicalBoardRestrictionDetailList.add(medicalBoardRestrictionDetail);
				}
				paDisability.setMbRestrictions(medicalBoardRestrictionDetailList);
			}
			paDisability.setAppointmentRegister(appointmetRegister);
			patDisabilitieList.add(paDisability);
		}

		appointmetRegister.setPatientDisabilityList(patDisabilitieList);
		if (appointmetRegister.getMedicalBoardDetail() != null)
			medicalBoardDetail = appointmetRegister.getMedicalBoardDetail();

		medicalBoardDetail.setAppointmentId(medicalBoardBO.getAppointmentId());
		medicalBoardDetail.setAppointmetRegister(appointmetRegister);
		medicalBoardDetail.setDateOfNextBoard(medicalBoardBO.getDateOfNextBoard());
		medicalBoardDetail.setPlaceOfNextBoard(medicalBoardBO.getPlaceOfNextBoard());

		appointmetRegister.setMedicalBoardDetail(medicalBoardDetail);
		appointmetRegister.setCategoryId(medicalBoardBO.getCategoryId());
		appointmetRegister.setIsPermanent(medicalBoardBO.getIsPermanent());
		appointmetRegister.setDisPeriodInWeeks(medicalBoardBO.getDisPeriodInWeeks());
		appointmetRegister.setMedCatEffectiveFrom(medicalBoardBO.getMedCatEffectiveFrom());
		MasStatus masStatus=null;
		if(medicalBoardBO.getArObservationDetails()!=null && medicalBoardBO.getArObservationDetails().size()>0) {
			List<ArObservation> arObservationList =medicalBoardBO.getArObservationDetails();
			for (ArObservation temp : arObservationList) {
				ArObservation arObservation = iMedicalBoardDao.findByObservationId(temp.getObservationId());
				arObservation.setLastChgBy(userId);
				arObservation.setHospitalId(hospitalId);
				arObservation.setLastReply(temp.getLastReply());

				if(temp.getMasStatus().getStatusCode().equalsIgnoreCase("CS")) {
					masStatus=iMedicalBoardDao.getMasStatus("AR_OBSERVATION", "SC");
				}else if(temp.getMasStatus().getStatusCode().equalsIgnoreCase("HS")) {
					masStatus=iMedicalBoardDao.getMasStatus("AR_OBSERVATION", medicalBoardBO.getActionFor());
				}
				arObservation.setActionId(masStatus.getStatusId());

				arObservationDetails.add(arObservation);
			}
			appointmetRegister.setArObservationList(arObservationDetails);

		}

		AppRegTrail appRegTrail=null;
		if(appointmetRegister.getAppRegTrail() != null)
			appRegTrail = appointmetRegister.getAppRegTrail();
		else {
			appRegTrail=new AppRegTrail();
		}

		appRegTrail.setAppointmentId(appointmetRegister.getAppointmentId());

		
		if(actionStr.equalsIgnoreCase("MA") || actionStr.equalsIgnoreCase("MO1") || actionStr.equalsIgnoreCase("MO2")) {
			if(actionStr.equalsIgnoreCase("MA")) {
				appRegTrail.setMaId(userId);
				appRegTrail.setMaApproveDate(LocalDateTime.now());
			}
			String[] sData=medicalBoardBO.getMedicalOfficerId().split("#");

			if(sData[1].contains("MOMB1")) {
				if(medicalBoardBO.getArObservationDetails()!=null && !medicalBoardBO.getArObservationDetails().isEmpty()) {
					masStatus=iMedicalBoardDao.getMasStatus("Appointment_Register", "MBOUMO1");
				}
				else {
					masStatus=iMedicalBoardDao.getMasStatus("Appointment_Register", "MOMB1");
				}
				appRegTrail.setMoMBOneId((long) Integer.parseInt(sData[0]));
				appRegTrail.setMoMBOneDate(LocalDateTime.now());
			}else if(sData[1].contains("MOMB2")) {
				if(medicalBoardBO.getArObservationDetails()!=null && !medicalBoardBO.getArObservationDetails().isEmpty()) {
					masStatus=iMedicalBoardDao.getMasStatus("Appointment_Register", "MBOUMO2");
				}
				else {
					masStatus=iMedicalBoardDao.getMasStatus("Appointment_Register", "MOMB2");
				}
				appRegTrail.setMoMBTwoId((long) Integer.parseInt(sData[0]));
				appRegTrail.setMoMBTwoDate(LocalDateTime.now());

			}else if(sData[1].contains("POMB")) {
				if(medicalBoardBO.getArObservationDetails()!=null && !medicalBoardBO.getArObservationDetails().isEmpty()) {
					masStatus=iMedicalBoardDao.getMasStatus("Appointment_Register", "MBOUPO");
				}
				else {
					masStatus=iMedicalBoardDao.getMasStatus("Appointment_Register", "POMB");
				}
				appRegTrail.setPoMBId((long) Integer.parseInt(sData[0]));
				appRegTrail.setPoMBDate(LocalDateTime.now());
			}
		}
		else if(actionStr.equalsIgnoreCase("POMB")) {
			if(medicalBoardBO.getArObservationDetails()!=null && !medicalBoardBO.getArObservationDetails().isEmpty()) {
				masStatus=iMedicalBoardDao.getMasStatus("Appointment_Register", "MBOUCI");
			}
			else {
				masStatus=iMedicalBoardDao.getMasStatus("Appointment_Register", "ICMB");
			}
		}
		/*else if(actionStr.equalsIgnoreCase("CMBAA")) {
				Integer rankPeriority= appointmetRegister.getPatient().getMasRank().getPeriority();
				if(rankPeriority<3) {
					masStatus=iMedicalBoardDao.getMasStatus("Appointment_Register", "AFICMB");
				}else {
					masStatus=iMedicalBoardDao.getMasStatus("Appointment_Register", "HQMBI");	
				}
			}*/

		appointmetRegister.setAppRegTrail(appRegTrail);
		appointmetRegister.setStatusId(masStatus.getStatusId());

		/*Move Files to Final Folder
			if(medicalBoardBO.getMedicalBoardDocumentDetail() !=null && medicalBoardBO.getMedicalBoardDocumentDetail().size()>0) {
				for(MedicalBoardDocumentDetail mbDocumentDetail:medicalBoardBO.getMedicalBoardDocumentDetail()){

					Path sourcepath = AwamssUtil.getUploadDirLocation("/MB_Docs/Temp").resolve(mbDocumentDetail.getFileName()).normalize();
					Path destinationepath = AwamssUtil.getUploadDirLocation("/MB_Docs/Final").resolve(mbDocumentDetail.getFileName()).normalize();

					Files.move(sourcepath, destinationepath, StandardCopyOption.REPLACE_EXISTING);
				}
			}*/

		return iMedicalBoardDao.saveAppointment(appointmetRegister);
	}

	@Override
	public List<ApproverUserBO> getForm15Officer(long hospitalId, String[] sType) {
		List<ApproverUserBO> approverUserBOList =null;
		try {
			approverUserBOList=iMedicalBoardDao.getForm15Officer(hospitalId,sType);
		}catch (Exception e) {
			log.error("Error Occured : ", e);
		}
		return approverUserBOList;
	}

	@Override
	public List<ApproverUserBO> getMBApprover(long hospitalId, String sType) {
		List<ApproverUserBO> approverUserBOList =null;
		List<Users> userList =null;

		try {
			userList=iMedicalBoardDao.getMBApprover(hospitalId,sType);
			approverUserBOList=ObjectMapperUtils.mapAll(userList, ApproverUserBO.class);
		}catch (Exception e) {
			log.error("Error Occured : ", e);

		}
		return approverUserBOList;
	}

	@Override
	@Transactional
	public boolean bulkUpdateForm15(long userId, long hospitalId, String actionStr,BulkApproveBo bulkApproveBo) {
		List<AppointmentRegister>appointmetRegisterList=new ArrayList<AppointmentRegister>();
		boolean result= false;
		try {
			MasStatus masStatus=null;
			if(actionStr.equalsIgnoreCase("CICMB")) {
				masStatus=	iMedicalBoardDao.getMasStatus("Appointment_Register", "ICMBA");
			}else  if(actionStr.equalsIgnoreCase("AFICMB")) {
				masStatus=	iMedicalBoardDao.getMasStatus("Appointment_Register", "AFMBAA");
			}else  if(actionStr.equalsIgnoreCase("HQICMB")) {
				masStatus=	iMedicalBoardDao.getMasStatus("Appointment_Register", "HQMBA");
			}
			if(bulkApproveBo.getAppointmentIds() !=null && bulkApproveBo.getAppointmentIds().size()>0) {
				for(Long appId:bulkApproveBo.getAppointmentIds()) {
					AppointmentRegister appointmetRegister=iMedicalBoardDao.findByAppointmentId(appId);
					if(actionStr.equalsIgnoreCase("CICMB")) {
						appointmetRegister.setStatusId(masStatus.getStatusId());
						AppRegTrail appRegTrail=appointmetRegister.getAppRegTrail();
						appRegTrail.setCiId(userId);
						appRegTrail.setCiApproveDate(LocalDateTime.now());
						appRegTrail.setCommApproverId(bulkApproveBo.getApproverId());
						appointmetRegister.setAppRegTrail(appRegTrail);
						appointmetRegisterList.add(appointmetRegister);
					}else if(actionStr.equalsIgnoreCase("AFICMB")) {
						appointmetRegister.setStatusId(masStatus.getStatusId());
						AppRegTrail appRegTrail=appointmetRegister.getAppRegTrail();
						appRegTrail.setAfroICId(userId);
						appRegTrail.setAfroICApproveDate(LocalDateTime.now());
						appRegTrail.setAfroApproverId(bulkApproveBo.getApproverId());
						appointmetRegister.setAppRegTrail(appRegTrail);
						appointmetRegisterList.add(appointmetRegister);
					}else if(actionStr.equalsIgnoreCase("HQICMB")) {
						appointmetRegister.setStatusId(masStatus.getStatusId());
						AppRegTrail appRegTrail=appointmetRegister.getAppRegTrail();
						appRegTrail.setAhqICId(userId);
						appRegTrail.setAhqICApproveDate(LocalDateTime.now());
						appRegTrail.setAhqApproverId(bulkApproveBo.getApproverId());
						appointmetRegister.setAppRegTrail(appRegTrail);
						appointmetRegisterList.add(appointmetRegister);
					}
				} 
			}
			result=iMedicalBoardDao.saveAppointmentList(appointmetRegisterList);
		}
		catch (Exception e) {
			log.error("Error Occured : ", e);

		}
		return result;
	}

	@Override
	public boolean peruseForm15(long appointmentId, long userId, long hospitalId,String actionStr) {
		AppointmentRegister apRegister=null;
		AppRegTrail appRegTrail=null;
		boolean isSaved=false;
		try {
			MasStatus masStatus=iMedicalBoardDao.getMasStatus("Appointment_Register", "MBC");
			apRegister=iMedicalBoardDao.findByAppointmentId(appointmentId);
			apRegister.setStatusId(masStatus.getStatusId());
			apRegister.setPerusingDate(LocalDateTime.now());

			appRegTrail=apRegister.getAppRegTrail();

			if(actionStr.equalsIgnoreCase("AFRO")) {
				appRegTrail.setAfroApproverApproveDate(LocalDateTime.now());
			}else {
				appRegTrail.setAhqApproverApproveDate(LocalDateTime.now());
			}
			apRegister.setAppRegTrail(appRegTrail);
			isSaved=iMedicalBoardDao.saveAppointment(apRegister);
		}
		catch(Exception e) {
			log.error("Error Occured : ", e);
			isSaved=false;

		}
		return isSaved;
	}

	/**
	 * Provides the upload directory location based on the application.properties configurations
	 *
	 * @return Path
	 */
	private Path getUploadDirLocation(String addPath) {
		if (!Files.exists(Paths.get(uploadDirLocation.concat(addPath)).toAbsolutePath().normalize())) {
			try {
				Files.createDirectories(Paths.get(uploadDirLocation.concat(addPath)).toAbsolutePath().normalize());
			} catch (IOException ioe) {
				log.error("",ioe);
			}
		}
		return Paths.get(uploadDirLocation.concat(addPath)).toAbsolutePath().normalize();
	}

	@Transactional
	@Override
	public boolean uploadMBDocument(MultipartFile file, long docId, long appointmentId,long userId) {

		boolean result=false;
		MedicalBoardDocumentDetail mBDocDetail =null;

		//Normalize the path by suppressing sequences like "path/.." and inner simple dots.
		String fileName = StringUtils.cleanPath(file.getOriginalFilename());
		fileName=appointmentId+"_"+docId+"_"+userId+"_"+System.currentTimeMillis()+"."+fileName.substring(fileName.lastIndexOf(".") + 1);

		log.info("Original File Name Is : "+file.getOriginalFilename());
		log.info("Changed File Name Is : "+fileName);

		mBDocDetail=iMedicalBoardDao.getMBDocument(appointmentId,docId);

		if(mBDocDetail!=null) {
			try {
				Files.deleteIfExists(getUploadDirLocation("/MB_Docs").resolve(mBDocDetail.getFileName()));
			}catch (Exception e) {
				log.warn(mBDocDetail.getFileName()+" File Not found.");
			}
		}else {
			log.info("No Any Previous Document Found....!");
			mBDocDetail=new MedicalBoardDocumentDetail();
			mBDocDetail.setAppointmentId(appointmentId);
			mBDocDetail.setDocId(docId);
		}
		mBDocDetail.setCreatedBy(userId);
		mBDocDetail.setFileName(fileName);

		iMedicalBoardDao.saveMBDocument(mBDocDetail);

		// we can add additional file validation to discard invalid files
		Path uploadDir = getUploadDirLocation("/MB_Docs").resolve(fileName);

		try {
			//copy the file to the upload directory,it will replace any file with same name.
			Files.copy(file.getInputStream(), uploadDir, StandardCopyOption.REPLACE_EXISTING);
			result=true;
		}catch (Exception e) {
			result=false;
		}

		return result;
	}

	@Override
	public MBFileMetaData downloadMBDocument(String fileName) throws FileNotFoundException {
		Path path = getUploadDirLocation("/MB_Docs").resolve(fileName).normalize();

		try {
			Resource resource = new UrlResource(path.toUri());

			if (resource.exists()) {
				Metadata metadata = AwamssUtil.getFileMetaDataInfo(resource);
				MBFileMetaData fileMetaData = new MBFileMetaData();
				fileMetaData.setResource(resource);
				fileMetaData.setFileName(fileName);
				fileMetaData.setSize(metadata.size());
				fileMetaData.setMime(metadata.get(Metadata.CONTENT_TYPE));
				return fileMetaData;
			} else {
				throw new FileNotFoundException("Not able to find file");
			}
		} catch (MalformedURLException e) {
			log.error("Error Occured : ", e);
			throw new FileNotFoundException("Not able to find file");
		}
	}

	@Override
	public List<MedicalBoardDocumentDetail> getAllMBDocuments(long appointmentId) {
		List<MedicalBoardDocumentDetail> mBDocDetail =null;
		try {
			mBDocDetail=iMedicalBoardDao.getAllMBDocuments(appointmentId);
		}catch (Exception e) {
			log.error("Error Occured : ", e);
		}
		return mBDocDetail;
	}

	@Override
	public boolean saveAppointment(AppointmentRegister appointmetRegister, long userId, long hospitalId) {
		Boolean save = false;
		try {
			save = iMedicalBoardDao.saveAppointment(appointmetRegister,userId,hospitalId);
		} catch (Exception e) {
			log.error("Error Occured : ", e);
		}
		return save;
	}

	@Override
	public PatientDisability getDisabilityData(long disabilityId) {
		PatientDisability patientDisability =iMedicalBoardDao.getPatientDissabliyById(disabilityId);
		if(patientDisability==null )
			throw new NotFoundException(String.format(messageSource.getMessage("7", null, LocaleContextHolder.getLocale())));

		return patientDisability;
	}

	@Override
	public boolean saveDisabilityData(PatientDisability patientDisability, long userId) {
		Boolean save = false;
		try {
			patientDisability.setLastChgBy(userId);
			patientDisability.setAppointmentRegister(null);
			if(patientDisability.getCategoryId()==1 || patientDisability.getCategoryId()==7)
				patientDisability.setStatus("N");
			else {
				patientDisability.setStatus("Y");
			}

			List<MbTreatAdvice> mbTreatAdvicesList=new ArrayList<MbTreatAdvice>();
			for(MbTreatAdvice mbTAdvice:patientDisability.getMbTreatAdvices()) {
				mbTAdvice.setId(null);
				mbTAdvice.setCreatedBy(userId); 
				mbTAdvice.setPatientDisability(patientDisability);
				mbTreatAdvicesList.add(mbTAdvice); 
			}
			patientDisability.setMbTreatAdvices(mbTreatAdvicesList);

			List<MbTreatment> mbTreatmentList=new ArrayList<MbTreatment>();
			for(MbTreatment mbTreat:patientDisability.getMbTreatments()) {
				mbTreat.setId(null);
				mbTreat.setCreatedBy(userId); 
				mbTreat.setPatientDisability(patientDisability);
				mbTreatmentList.add(mbTreat);
			}
			patientDisability.setMbTreatments(mbTreatmentList);

			save = iMedicalBoardDao.saveDisabilityData(patientDisability);
		} catch (Exception e) {
			log.error("Error Occured : ", e);
		}
		return save;
	}

	@Override
	public boolean saveApproverAuth(ObservationBO observationBO, long userId, long hospitalId,String sType) {
		boolean result = false;
		AppointmentRegister appointmetRegister = null;
		AppRegTrail appRegTrail= null;
		MasStatus status=null;
		List<ArObservation> arObservationDetails=new ArrayList<ArObservation>();
		try {
			appointmetRegister = iMedicalBoardDao.findByAppointmentId(observationBO.getAppointmentId());
			appRegTrail=appointmetRegister.getAppRegTrail();

			if(sType.equalsIgnoreCase("CICMB")) {
				appRegTrail.setCiId(userId);
				appRegTrail.setCiApproveDate(LocalDateTime.now());
				appRegTrail.setCommApproverId(observationBO.getApproverId());
				appointmetRegister.setAppRegTrail(appRegTrail);

				if(observationBO.getArObservationDetails()!=null && observationBO.getArObservationDetails().size()>0) {
					status = iMedicalBoardDao.getMasStatus("Appointment_Register","MBOUCA");	
				}else {
					status=	iMedicalBoardDao.getMasStatus("Appointment_Register", "ICMBA");
				}
				appointmetRegister.setStatusId(status.getStatusId());
			}else if(sType.equalsIgnoreCase("AFICMB")) {
				appRegTrail.setAfroICId(userId);
				appRegTrail.setAfroICApproveDate(LocalDateTime.now());
				appRegTrail.setAfroApproverId(observationBO.getApproverId());
				appointmetRegister.setAppRegTrail(appRegTrail);

				if(observationBO.getArObservationDetails()!=null && observationBO.getArObservationDetails().size()>0) {
					status = iMedicalBoardDao.getMasStatus("Appointment_Register","MBOUAA");	
				}else {
					status=	iMedicalBoardDao.getMasStatus("Appointment_Register", "AFMBAA");
				}
				appointmetRegister.setStatusId(status.getStatusId());
			}else if(sType.equalsIgnoreCase("HQICMB")) {
				appRegTrail.setAhqICId(userId);
				appRegTrail.setAhqICApproveDate(LocalDateTime.now());
				appRegTrail.setAhqApproverId(observationBO.getApproverId());
				appointmetRegister.setAppRegTrail(appRegTrail);

				if(observationBO.getArObservationDetails()!=null && observationBO.getArObservationDetails().size()>0) {
					status = iMedicalBoardDao.getMasStatus("Appointment_Register","MBOUHA");	
				}else {
					status=	iMedicalBoardDao.getMasStatus("Appointment_Register", "HQMBA");
				}
				appointmetRegister.setStatusId(status.getStatusId());
			}
			else if(sType.equalsIgnoreCase("CMBAA")) {
				appRegTrail.setCommApproverApproveDate(LocalDateTime.now());
				appointmetRegister.setAppRegTrail(appRegTrail);

				//start
				String flag="close";
				if(observationBO.getArObservationDetails()!=null && !observationBO.getArObservationDetails().isEmpty()) {
					status=iMedicalBoardDao.getMasStatus("AR_OBSERVATION", observationBO.getActionFor());	
					for (ArObservation temp : observationBO.getArObservationDetails()) {
						ArObservation arObservation=new ArObservation();
						if(temp.getObservationId()!=null && temp.getObservationId()>0) {
							arObservation = iMedicalBoardDao.findByObservationId(temp.getObservationId());
							arObservation.setLastReply(temp.getLastReply());
							arObservation.setHospitalId(hospitalId);
							arObservation.setLastChgBy(userId);
							arObservation.setActionId(status.getStatusId());
							if(temp.getStatus()!=null && temp.getStatus().equalsIgnoreCase("O")) {
								arObservation.setStatus("O");
								flag="open";
							}else
								arObservation.setStatus("C");	
							arObservationDetails.add(arObservation);
						}else {
							arObservation.setAppointmentId(observationBO.getAppointmentId());
							arObservation.setCreatedBy(userId);
							arObservation.setLastChgBy(userId);
							arObservation.setHospitalId(hospitalId);
							//arObservation.setFieldId(arObservation1.getFieldId());
							arObservation.setObservation(temp.getObservation());
							arObservation.setLastReply(temp.getLastReply());
							arObservation.setActionId(status.getStatusId());
							if(temp.getStatus()!=null && temp.getStatus().equalsIgnoreCase("O")) {
								arObservation.setStatus("O");
								flag="open";
							}else
								arObservation.setStatus("C");	
							arObservationDetails.add(arObservation);
						}
						if(observationBO.getActionFor().equalsIgnoreCase("CH") || observationBO.getActionFor().equalsIgnoreCase("CA"))
							flag="close";
					}
					appointmetRegister.setArObservationList(arObservationDetails);
				}

				if(observationBO.getArObservationDetails()!=null && flag.equalsIgnoreCase("open")) {
					status = iMedicalBoardDao.getMasStatus("Appointment_Register","MBOUMA");
				}else {
					Integer rankPeriority= appointmetRegister.getPatient().getMasRank().getPeriority();
					if(rankPeriority<3) {
						if(observationBO.getArObservationDetails()!=null && !observationBO.getArObservationDetails().isEmpty() && flag.equalsIgnoreCase("close"))
							status=iMedicalBoardDao.getMasStatus("Appointment_Register", "MBOUAI");
						else
							status=iMedicalBoardDao.getMasStatus("Appointment_Register", "AFICMB");
					}else {
						if(observationBO.getArObservationDetails()!=null && !observationBO.getArObservationDetails().isEmpty() && flag.equalsIgnoreCase("close"))
							status=iMedicalBoardDao.getMasStatus("Appointment_Register", "MBOUHI");
						else
							status=iMedicalBoardDao.getMasStatus("Appointment_Register", "HQMBI");	
					}
				}
				appointmetRegister.setStatusId(status.getStatusId());
			}

			// Observation part start for all level IC Only
			if(sType.equalsIgnoreCase("CICMB") || sType.equalsIgnoreCase("AFICMB") || sType.equalsIgnoreCase("HQICMB")) {
				if(observationBO.getArObservationDetails()!=null && !observationBO.getArObservationDetails().isEmpty()) {
					status=iMedicalBoardDao.getMasStatus("AR_OBSERVATION", observationBO.getActionFor());	
					for (ArObservation temp : observationBO.getArObservationDetails()) {
						ArObservation arObservation=new ArObservation();
						if(temp.getObservationId()!=null && temp.getObservationId()>0) {
							arObservation = iMedicalBoardDao.findByObservationId(temp.getObservationId());
							arObservation.setLastReply(temp.getLastReply());
							arObservation.setHospitalId(hospitalId);
							arObservation.setLastChgBy(userId);
							arObservation.setActionId(status.getStatusId());
							if(temp.getStatus()!=null && temp.getStatus().equalsIgnoreCase("O")) {
								arObservation.setStatus("O");
							}else
								arObservation.setStatus("C");	
							
							arObservationDetails.add(arObservation);
						}else {
							arObservation.setAppointmentId(observationBO.getAppointmentId());
							arObservation.setCreatedBy(userId);
							arObservation.setLastChgBy(userId);
							arObservation.setHospitalId(hospitalId);
							//arObservation.setFieldId(arObservation1.getFieldId());
							arObservation.setObservation(temp.getObservation());
							arObservation.setLastReply(temp.getLastReply());
							arObservation.setActionId(status.getStatusId());
							if(temp.getStatus()!=null && temp.getStatus().equalsIgnoreCase("O")) {
								arObservation.setStatus("O");
							}else
								arObservation.setStatus("C");	
							arObservationDetails.add(arObservation);
						}
					}
					appointmetRegister.setArObservationList(arObservationDetails);
				}
			}
			// Observation part End for all level IC Only

			

			result=iMedicalBoardDao.saveAppointment(appointmetRegister);
		}catch (Exception e) {
			log.error("Error Occured : ", e);
		}
		return result;
	}

	@Override
	public List<OverdueListBO> getOverDueList(Date asOnDate, long hospitalId,String HospitalType) {
		List<OverdueListBO> overDueListBOList=null;
		List<Object> dataList = null;
		LocalDate Date =LocalDate.parse( new SimpleDateFormat("yyyy-MM-dd").format(asOnDate) );
		String date1=AwamssUtil.getDateFormat(Date.toString(),"yyyy-MM-dd","dd-MM-yy");
		dataList= iMedicalBoardDao.getOverDueList(date1, hospitalId,HospitalType);
		if(dataList==null || dataList.isEmpty())
			throw new NotFoundException(messageSource.getMessage("7", null, LocaleContextHolder.getLocale()));
		else {
			if(dataList!=null && dataList.size()>0) {
				overDueListBOList=new  ArrayList<OverdueListBO>();

				for(int i=0;i<dataList.size();i++) {
					OverdueListBO overdueListBO = new OverdueListBO();
					Object[] sData=(Object[]) dataList.get(i);

					overdueListBO.setPatientRealation((String)sData[0]);
					overdueListBO.setPatientServiceNo((String)sData[1]);
					overdueListBO.setRankName((String)sData[2]);
					overdueListBO.setPatientName((String)sData[3]);
					overdueListBO.setPatientUnitName((String)sData[4]);

					//long patientId=(((BigDecimal)sData[5]).longValue());

					overdueListBO.setLastExamDate((Date)sData[6]);
					overdueListBO.setDueOnDate((Date)sData[7]);
					overdueListBO.setDayDiffrence(((BigDecimal)sData[8]).intValue());

					if(((String)sData[9])!=null && !((String)sData[9]).equals(""))
						overdueListBO.setCategory((String)sData[9]);

					if(((String)sData[10])!=null && !((String)sData[10]).equals(""))
						overdueListBO.setDiagnosis((String)sData[10]);

					if(((String)sData[11])!=null && !((String)sData[11]).equals(""))
						overdueListBO.setCurrentStatus((String)sData[11]);

					overDueListBOList.add(overdueListBO);
				}
			}
			return overDueListBOList;
		}
	}

	@Override
	public List<SiezeDataBO> getSiezeForm15Data(Long patientId, Long hospitalId, String HospitalType) {
		List<SiezeDataBO> sieze3BDataBOList=null;
		List<Object[]> listData=null;

		boolean isPrint=iMedicalBoardDao.isPrint(patientId,hospitalId,HospitalType);

		if(isPrint) {
			listData= iMedicalBoardDao.getSiezeForm15Data(patientId);
			if(listData==null || listData.isEmpty())
				throw new NotFoundException(messageSource.getMessage("7", null, LocaleContextHolder.getLocale()));

			if(listData!=null && listData.size()>0) {
				sieze3BDataBOList=new  ArrayList<SiezeDataBO>();
				for(Object obj[] : listData) {
					SiezeDataBO bo=new SiezeDataBO();
					bo.setSiezeId(Integer.parseInt(obj[0].toString()));
					bo.setExamDate(obj[1].toString());
					bo.setName(obj[2].toString());
					bo.setRankName(obj[3].toString());
					bo.setUnitName(obj[4].toString());
					bo.setTradeName(obj[5].toString());
					bo.setCatName(obj[6].toString());
					bo.setRelation(obj[7].toString());
					sieze3BDataBOList.add(bo);	
				}
			}
		}
		else {
			throw new NotFoundException(messageSource.getMessage("7", null, LocaleContextHolder.getLocale()));
		}
		return sieze3BDataBOList;
	}

}