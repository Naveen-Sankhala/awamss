package in.iaf.medicalExam.service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.iaf.common.bo.ObservationBO;
import in.iaf.common.bo.OverdueListBO;
import in.iaf.common.bo.PatientBo;
import in.iaf.common.bo.SiezeDataBO;
import in.iaf.database.awamss.entity.AppRegTrail;
import in.iaf.database.awamss.entity.AppointmentRegister;
import in.iaf.database.awamss.entity.Approver3BSetting;
import in.iaf.database.awamss.entity.ArObservation;
import in.iaf.database.awamss.entity.ArObservationTrail;
import in.iaf.database.awamss.entity.DentalDetails;
import in.iaf.database.awamss.entity.DentalMissingTeethDetails;
import in.iaf.database.awamss.entity.DentalUnsaveableTeethDetails;
import in.iaf.database.awamss.entity.EyeEnt;
import in.iaf.database.awamss.entity.FamilyHistory;
import in.iaf.database.awamss.entity.InvestigationDetails;
import in.iaf.database.awamss.entity.InvestigationHeader;
import in.iaf.database.awamss.entity.InvestigationRaiseDetail;
import in.iaf.database.awamss.entity.InvestigationSetting;
import in.iaf.database.awamss.entity.LifeStyleFactors;
import in.iaf.database.awamss.entity.MasStatus;
import in.iaf.database.awamss.entity.Patient;
import in.iaf.database.awamss.entity.PatientImmunizationDetails;
import in.iaf.database.awamss.entity.SysExam;
import in.iaf.database.awamss.entity.Users;
import in.iaf.medicalExam.bo.AppointmentWaitingListBO;
import in.iaf.medicalExam.bo.ApproverUserBO;
import in.iaf.medicalExam.bo.BulkApproveBo;
import in.iaf.medicalExam.bo.DentalDetailsBo;
import in.iaf.medicalExam.bo.Form3BBo;
import in.iaf.medicalExam.bo.HinNoDetailsBo;
import in.iaf.medicalExam.bo.InvestigationSettingBO;
import in.iaf.medicalExam.dao.IMedicalExamDao;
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
public class MedicalExamService implements IMedicalExamService {

	@Autowired
	private MessageSource messageSource; 
	
	@Autowired
	private IMedicalExamDao iMedicalExamDao;

	public List<HinNoDetailsBo> getHinDetailsByServiceNo(String serviceNo) {
		List<Patient> patientList = iMedicalExamDao.getHinDetailsByServiceNo(serviceNo);
		if(patientList==null || patientList.isEmpty())
			throw new NotFoundException(String.format(messageSource.getMessage("14", null, LocaleContextHolder.getLocale()),serviceNo));

		return patientList.stream().map(patient -> new HinNoDetailsBo(patient.getPatientId(),
				(patient.getMasRelation().getRelationCode().equalsIgnoreCase("06")?patient.getMasRank().getRankName()+" ":"")+patient.getPatientName()+ " ["+patient.getMasRelation().getRelationName()+"]"))
				.collect(Collectors.toList());
	}

	@Override
	public PatientBo getPatientDetails(long patientId ,long appointmentId) {
		Patient patient = iMedicalExamDao.getPatientDetails(patientId,appointmentId);
		if(patient==null )
			throw new NotFoundException(messageSource.getMessage("7", null, LocaleContextHolder.getLocale()));

		LocalDate currentDate =LocalDate.now(); 
		PatientBo patientBo = null;
		patientBo=ObjectMapperUtils.map(patient, PatientBo.class);
		patientBo.setPatientGender(AwamssUtil.calculateAge(patient.getPatientDOB(),currentDate) +"/" +patient.getPatientGender()); 
		patientBo.setRankName(patient.getMasRank().getRankName());
		patientBo.setRelationName(patient.getMasRelation().getRelationName());
		patientBo.setPatientUnitName(patient.getMasUnit().getUnitName());
		patientBo.setPatientCommType(patient.getTypeOfComm());
		try {
			String pastHist = iMedicalExamDao.getPastMedHist(patient.getPatientId());
			patientBo.setPastMedHist(pastHist);

			String preMedCat=iMedicalExamDao.getPrevMedCat(patient.getPatientId());
			patientBo.setPrevMedicalCat(preMedCat);
		}catch (Exception e) {}

		return patientBo;
	}

	@Override
	public Boolean isPendingAppointmentRequest(long patientId, String appointmentType,long occationId) {
		Boolean isPending=false;
		List<AppointmentRegister>pendingList= iMedicalExamDao.pendingAppointment(patientId, appointmentType, occationId);
		if(pendingList!=null && pendingList.size()>0) {
			isPending=true;
			throw new NotFoundException(String.format(messageSource.getMessage("25", null, LocaleContextHolder.getLocale()),pendingList.get(0).getMasHospital().getHospitalName()));
		}
		return isPending;
	}

	@Override
	public Boolean saveAppointment(AppointmentRegister appointmetRegister, long userId, long hospitalId) {
		return iMedicalExamDao.saveAppointment(appointmetRegister,userId,hospitalId);
	}

	@Override
	public List<AppointmentWaitingListBO> getMEWaitingList(String serviceNo,long hospitalId,String sType, long userId) {
		List<AppointmentWaitingListBO> appointmentWaitingListBO = null;
		List<Object> dataList = iMedicalExamDao.getMEWaitingList(serviceNo,hospitalId,sType,userId);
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
			if(sType.equalsIgnoreCase("DA") || sType.equalsIgnoreCase("DO"))
				appointmentWaitingBO.setDentalId(Integer.valueOf(((BigDecimal)sData[12]).intValue()));

			if(sType.equalsIgnoreCase("CIME") || sType.equalsIgnoreCase("HQMEI") || sType.equalsIgnoreCase("AFMEI") || sType.equalsIgnoreCase("AHQC") || sType.equalsIgnoreCase("AFROC")) {
				appointmentWaitingBO.setDOB((String) sData[12]);
				appointmentWaitingBO.setPhyCapHeight(Double.valueOf(((BigDecimal)sData[13]).doubleValue()));
				appointmentWaitingBO.setPhyCapWeight(Double.valueOf(((BigDecimal)sData[14]).doubleValue()));
				appointmentWaitingBO.setPhyCapWHR(Double.valueOf(((BigDecimal)sData[15]).doubleValue()));
				appointmentWaitingBO.setPhyCapBMI(Double.valueOf(((BigDecimal)sData[16]).doubleValue()));
				appointmentWaitingBO.setPhyCapIdealWeight(Integer.valueOf(((BigDecimal)sData[17]).intValue()));
				appointmentWaitingBO.setPhyCapOverWeight((String) sData[18]);
				appointmentWaitingBO.setCardioPulse(Integer.valueOf(((BigDecimal)sData[19]).intValue()));
				appointmentWaitingBO.setCardioBP((String) sData[20]);
				appointmentWaitingBO.setPresentMedCat((String) sData[21]);
			}
			appointmentWaitingListBO.add(appointmentWaitingBO);
		}
		return appointmentWaitingListBO;
	}

	@SuppressWarnings("rawtypes")
	@Override
	public boolean saveInvestigationDetail(InvestigationRaiseDetail investigationDetail,long userId,long hospitalId) {
		HashMap<String, Object> returnMap = iMedicalExamDao.saveInvestigationDetail(investigationDetail,userId,hospitalId);
		if(returnMap!=null && returnMap.containsKey("error") && ((List)returnMap.get("error")).contains("dental")) {
			throw new NotFoundException(messageSource.getMessage("11", null, LocaleContextHolder.getLocale()));
		}
		return true;
	}

	@Override
	public DentalDetailsBo getDentalDetails(long dentalId,long patientId,String sType) {
		DentalDetailsBo dentalBo = new DentalDetailsBo();
		Long dentalDetailsId=null,maxDentalId=null;
		Users medicalOfficer=null;
		if (patientId>0 && sType.equalsIgnoreCase("DA")) {
			try {
				maxDentalId= iMedicalExamDao.getMaxDentalId(patientId);	
			}catch(Exception e) {}

			if(maxDentalId !=null && maxDentalId>0)
				dentalDetailsId=maxDentalId;
			else
				dentalDetailsId=dentalId;

		}else {
			dentalDetailsId=dentalId;
		}

		DentalDetails dentalDetails =iMedicalExamDao.getDentalDetails(dentalDetailsId);
		if(dentalDetails==null)
			throw new NotFoundException(messageSource.getMessage("20", null, LocaleContextHolder.getLocale()));
		//dentalDetails.setDentalId(dentalId);
		LocalDate currentDate =LocalDate.now(); 
		dentalBo.setDentalId(dentalId);
		//dentalBo.setAppointmentId(dentalDetails.getAppointmentId());
		dentalBo.setPatientName(dentalDetails.getAppointmetRegister().getPatient().getPatientName());
		dentalBo.setPatientServiceNo(dentalDetails.getAppointmetRegister().getPatient().getPatientServiceNo());
		dentalBo.setRankName(dentalDetails.getAppointmetRegister().getPatient().getMasRank().getRankName());
		dentalBo.setPatientHINNO(dentalDetails.getAppointmetRegister().getPatient().getPatientHINNO());
		dentalBo.setRelationName(dentalDetails.getAppointmetRegister().getPatient().getMasRelation().getRelationName());
		dentalBo.setPatientUnitName(dentalDetails.getAppointmetRegister().getPatient().getMasUnit().getUnitName());
		dentalBo.setPatientBranchId(dentalDetails.getAppointmetRegister().getPatient().getMasBranchTrade().getBtCode());
		dentalBo.setPatientDOB(dentalDetails.getAppointmetRegister().getPatient().getPatientDOB());
		dentalBo.setPatientDOC(dentalDetails.getAppointmetRegister().getPatient().getPatientDOC());
		dentalBo.setOccationName(dentalDetails.getAppointmetRegister().getMasOccation().getOccationName());
		dentalBo.setPatientCommType(dentalDetails.getAppointmetRegister().getPatient().getTypeOfComm());
		dentalBo.setPatientGender(AwamssUtil.calculateAge(dentalDetails.getAppointmetRegister().getPatient().getPatientDOB(),currentDate) +"/" +dentalDetails.getAppointmetRegister().getPatient().getPatientGender());

		dentalBo.setTotalNoOfTeeth(dentalDetails.getTotalNoOfTeeth());
		dentalBo.setTotalNoOfDefectiveTeeth(dentalDetails.getTotalNoOfDefectiveTeeth());
		dentalBo.setTotalNoOfDentalPoints(dentalDetails.getTotalNoOfDentalPoints());
		dentalBo.setTotalMissing(dentalDetails.getTotalMissing());
		dentalBo.setTotalUnsaveable(dentalDetails.getTotalUnsaveable());
		dentalBo.setConditionOfGums(dentalDetails.getConditionOfGums());
		dentalBo.setRemarks(dentalDetails.getRemarks());

		try {
			String pastHist = iMedicalExamDao.getPastMedHist(dentalDetails.getAppointmetRegister().getPatient().getPatientId());
			dentalBo.setPastMedHist(pastHist);

			String preMedCat=iMedicalExamDao.getPrevMedCat(dentalDetails.getAppointmetRegister().getPatient().getPatientId());
			dentalBo.setPrevMedicalCat(preMedCat);
		}catch (Exception e) {}

		if(sType.equalsIgnoreCase("DO")) {
			/* Set Missing TeethId at time Dental Office Open
			 * Dental Online And Set UnsaveableTeethId*/
			dentalBo.setMissingTeethId(dentalDetails.getDentalMissingTeethDetails().getId());
			dentalBo.setUnsaveableTeethId(dentalDetails.getDentalUnsaveableTeethDetails().getId());

			//get Medical OfficerName
			medicalOfficer=iMedicalExamDao.getDentalOfficer(dentalDetails.getMedicalOfficerId());
			dentalBo.setMedicalOfficerID(medicalOfficer.getUserId());
			dentalBo.setMedicalOfficer(medicalOfficer.getLoginName());
		}

		//		if (dentalDetails.getDentalMissingTeethDetails() != null) {
		dentalBo.setMissedTeethLL1(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLL1());
		dentalBo.setMissedTeethLL2(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLL2());
		dentalBo.setMissedTeethLL3(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLL3());
		dentalBo.setMissedTeethLL4(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLL4());
		dentalBo.setMissedTeethLL5(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLL5());
		dentalBo.setMissedTeethLL6(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLL6());
		dentalBo.setMissedTeethLL7(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLL7());
		dentalBo.setMissedTeethLL8(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLL8());

		dentalBo.setMissedTeethLR1(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLR1());
		dentalBo.setMissedTeethLR2(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLR2());
		dentalBo.setMissedTeethLR3(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLR3());
		dentalBo.setMissedTeethLR4(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLR4());
		dentalBo.setMissedTeethLR5(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLR5());
		dentalBo.setMissedTeethLR6(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLR6());
		dentalBo.setMissedTeethLR7(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLR7());
		dentalBo.setMissedTeethLR8(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethLR8());

		dentalBo.setMissedTeethUL1(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUL1());
		dentalBo.setMissedTeethUL2(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUL2());
		dentalBo.setMissedTeethUL3(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUL3());
		dentalBo.setMissedTeethUL4(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUL4());
		dentalBo.setMissedTeethUL5(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUL5());
		dentalBo.setMissedTeethUL6(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUL6());
		dentalBo.setMissedTeethUL7(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUL7());
		dentalBo.setMissedTeethUL8(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUL8());

		dentalBo.setMissedTeethUR1(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUR1());
		dentalBo.setMissedTeethUR2(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUR2());
		dentalBo.setMissedTeethUR3(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUR3());
		dentalBo.setMissedTeethUR4(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUR4());
		dentalBo.setMissedTeethUR5(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUR5());
		dentalBo.setMissedTeethUR6(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUR6());
		dentalBo.setMissedTeethUR7(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUR7());
		dentalBo.setMissedTeethUR8(dentalDetails.getDentalMissingTeethDetails()==null?false:dentalDetails.getDentalMissingTeethDetails().getMissedTeethUR8());
		//	}

		//if (dentalDetails.getDentalUnsaveableTeethDetails() != null) {
		dentalBo.setUnsaveableTeethLL1(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL1());
		dentalBo.setUnsaveableTeethLL2(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL2());
		dentalBo.setUnsaveableTeethLL3(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL3());
		dentalBo.setUnsaveableTeethLL4(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL4());
		dentalBo.setUnsaveableTeethLL5(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL5());
		dentalBo.setUnsaveableTeethLL6(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL6());
		dentalBo.setUnsaveableTeethLL7(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL7());
		dentalBo.setUnsaveableTeethLL8(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL8());

		dentalBo.setUnsaveableTeethLR1(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR1());
		dentalBo.setUnsaveableTeethLR2(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR2());
		dentalBo.setUnsaveableTeethLR3(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR3());
		dentalBo.setUnsaveableTeethLR4(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR4());
		dentalBo.setUnsaveableTeethLR5(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR5());
		dentalBo.setUnsaveableTeethLR6(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR6());
		dentalBo.setUnsaveableTeethLR7(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR7());
		dentalBo.setUnsaveableTeethLR8(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR8());

		dentalBo.setUnsaveableTeethUL1(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL1());
		dentalBo.setUnsaveableTeethUL2(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL2());
		dentalBo.setUnsaveableTeethUL3(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL3());
		dentalBo.setUnsaveableTeethUL4(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL4());
		dentalBo.setUnsaveableTeethUL5(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL5());
		dentalBo.setUnsaveableTeethUL6(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL6());
		dentalBo.setUnsaveableTeethUL7(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL7());
		dentalBo.setUnsaveableTeethUL8(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL8());

		dentalBo.setUnsaveableTeethUR1(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR1());
		dentalBo.setUnsaveableTeethUR2(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR2());
		dentalBo.setUnsaveableTeethUR3(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR3());
		dentalBo.setUnsaveableTeethUR4(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR4());
		dentalBo.setUnsaveableTeethUR5(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR5());
		dentalBo.setUnsaveableTeethUR6(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR6());
		dentalBo.setUnsaveableTeethUR7(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR7());
		dentalBo.setUnsaveableTeethUR8(dentalDetails.getDentalUnsaveableTeethDetails()==null?false:dentalDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR8());

		return dentalBo;
	}

	@Override
	public Boolean saveDentalDetails(DentalDetailsBo dentalDetailBo,long userId) {

		DentalDetails dentalDetails = null;
		DentalMissingTeethDetails missingTeethDetails=null;
		DentalUnsaveableTeethDetails unsaveableTeethDetails=null;

		dentalDetails=iMedicalExamDao.getDentalDetails(dentalDetailBo.getDentalId());
		if(dentalDetails==null) {
			dentalDetails=new DentalDetails();
			dentalDetails.setCreatedDate(LocalDateTime.now());
			dentalDetails.setCreatedBy(userId);
		}

		missingTeethDetails = new DentalMissingTeethDetails();

		missingTeethDetails.setMissedTeethUL1(dentalDetailBo.getMissedTeethUL1()==null?false:dentalDetailBo.getMissedTeethUL1());
		missingTeethDetails.setMissedTeethUL2(dentalDetailBo.getMissedTeethUL2());
		missingTeethDetails.setMissedTeethUL3(dentalDetailBo.getMissedTeethUL3());
		missingTeethDetails.setMissedTeethUL4(dentalDetailBo.getMissedTeethUL4());
		missingTeethDetails.setMissedTeethUL5(dentalDetailBo.getMissedTeethUL5());
		missingTeethDetails.setMissedTeethUL6(dentalDetailBo.getMissedTeethUL6());
		missingTeethDetails.setMissedTeethUL7(dentalDetailBo.getMissedTeethUL7());
		missingTeethDetails.setMissedTeethUL8(dentalDetailBo.getMissedTeethUL8());

		missingTeethDetails.setMissedTeethLL1(dentalDetailBo.getMissedTeethLL1());
		missingTeethDetails.setMissedTeethLL2(dentalDetailBo.getMissedTeethLL2());
		missingTeethDetails.setMissedTeethLL3(dentalDetailBo.getMissedTeethLL3());
		missingTeethDetails.setMissedTeethLL4(dentalDetailBo.getMissedTeethLL4());
		missingTeethDetails.setMissedTeethLL5(dentalDetailBo.getMissedTeethLL5());
		missingTeethDetails.setMissedTeethLL6(dentalDetailBo.getMissedTeethLL6());
		missingTeethDetails.setMissedTeethLL7(dentalDetailBo.getMissedTeethLL7());
		missingTeethDetails.setMissedTeethLL8(dentalDetailBo.getMissedTeethLL8());

		missingTeethDetails.setMissedTeethLR1(dentalDetailBo.getMissedTeethLR1());
		missingTeethDetails.setMissedTeethLR2(dentalDetailBo.getMissedTeethLR2());
		missingTeethDetails.setMissedTeethLR3(dentalDetailBo.getMissedTeethLR3());
		missingTeethDetails.setMissedTeethLR4(dentalDetailBo.getMissedTeethLR4());
		missingTeethDetails.setMissedTeethLR5(dentalDetailBo.getMissedTeethLR5());
		missingTeethDetails.setMissedTeethLR6(dentalDetailBo.getMissedTeethLR6());
		missingTeethDetails.setMissedTeethLR7(dentalDetailBo.getMissedTeethLR7());
		missingTeethDetails.setMissedTeethLR8(dentalDetailBo.getMissedTeethLR8());

		missingTeethDetails.setMissedTeethUR1(dentalDetailBo.getMissedTeethUR1());
		missingTeethDetails.setMissedTeethUR2(dentalDetailBo.getMissedTeethUR2());
		missingTeethDetails.setMissedTeethUR3(dentalDetailBo.getMissedTeethUR3());
		missingTeethDetails.setMissedTeethUR4(dentalDetailBo.getMissedTeethUR4());
		missingTeethDetails.setMissedTeethUR5(dentalDetailBo.getMissedTeethUR5());
		missingTeethDetails.setMissedTeethUR6(dentalDetailBo.getMissedTeethUR6());
		missingTeethDetails.setMissedTeethUR7(dentalDetailBo.getMissedTeethUR7());
		missingTeethDetails.setMissedTeethUR8(dentalDetailBo.getMissedTeethUR8());
		missingTeethDetails.setDentalDetails(dentalDetails);

		unsaveableTeethDetails = new DentalUnsaveableTeethDetails();
		unsaveableTeethDetails.setUnsaveableTeethUL1(dentalDetailBo.getUnsaveableTeethUL1());
		unsaveableTeethDetails.setUnsaveableTeethUL2(dentalDetailBo.getUnsaveableTeethUL2());
		unsaveableTeethDetails.setUnsaveableTeethUL3(dentalDetailBo.getUnsaveableTeethUL3());
		unsaveableTeethDetails.setUnsaveableTeethUL4(dentalDetailBo.getUnsaveableTeethUL4());
		unsaveableTeethDetails.setUnsaveableTeethUL5(dentalDetailBo.getUnsaveableTeethUL5());
		unsaveableTeethDetails.setUnsaveableTeethUL6(dentalDetailBo.getUnsaveableTeethUL6());
		unsaveableTeethDetails.setUnsaveableTeethUL7(dentalDetailBo.getUnsaveableTeethUL7());
		unsaveableTeethDetails.setUnsaveableTeethUL8(dentalDetailBo.getUnsaveableTeethUL8());

		unsaveableTeethDetails.setUnsaveableTeethLL1(dentalDetailBo.getUnsaveableTeethLL1());
		unsaveableTeethDetails.setUnsaveableTeethLL2(dentalDetailBo.getUnsaveableTeethLL2());
		unsaveableTeethDetails.setUnsaveableTeethLL3(dentalDetailBo.getUnsaveableTeethLL3());
		unsaveableTeethDetails.setUnsaveableTeethLL4(dentalDetailBo.getUnsaveableTeethLL4());
		unsaveableTeethDetails.setUnsaveableTeethLL5(dentalDetailBo.getUnsaveableTeethLL5());
		unsaveableTeethDetails.setUnsaveableTeethLL6(dentalDetailBo.getUnsaveableTeethLL6());
		unsaveableTeethDetails.setUnsaveableTeethLL7(dentalDetailBo.getUnsaveableTeethLL7());
		unsaveableTeethDetails.setUnsaveableTeethLL8(dentalDetailBo.getUnsaveableTeethLL8());

		unsaveableTeethDetails.setUnsaveableTeethLR1(dentalDetailBo.getUnsaveableTeethLR1());
		unsaveableTeethDetails.setUnsaveableTeethLR2(dentalDetailBo.getUnsaveableTeethLR2());
		unsaveableTeethDetails.setUnsaveableTeethLR3(dentalDetailBo.getUnsaveableTeethLR3());
		unsaveableTeethDetails.setUnsaveableTeethLR4(dentalDetailBo.getUnsaveableTeethLR4());
		unsaveableTeethDetails.setUnsaveableTeethLR5(dentalDetailBo.getUnsaveableTeethLR5());
		unsaveableTeethDetails.setUnsaveableTeethLR6(dentalDetailBo.getUnsaveableTeethLR6());
		unsaveableTeethDetails.setUnsaveableTeethLR7(dentalDetailBo.getUnsaveableTeethLR7());
		unsaveableTeethDetails.setUnsaveableTeethLR8(dentalDetailBo.getUnsaveableTeethLR8());

		unsaveableTeethDetails.setUnsaveableTeethUR1(dentalDetailBo.getUnsaveableTeethUR1());
		unsaveableTeethDetails.setUnsaveableTeethUR2(dentalDetailBo.getUnsaveableTeethUR2());
		unsaveableTeethDetails.setUnsaveableTeethUR3(dentalDetailBo.getUnsaveableTeethUR3());
		unsaveableTeethDetails.setUnsaveableTeethUR4(dentalDetailBo.getUnsaveableTeethUR4());
		unsaveableTeethDetails.setUnsaveableTeethUR5(dentalDetailBo.getUnsaveableTeethUR5());
		unsaveableTeethDetails.setUnsaveableTeethUR6(dentalDetailBo.getUnsaveableTeethUR6());
		unsaveableTeethDetails.setUnsaveableTeethUR7(dentalDetailBo.getUnsaveableTeethUR7());
		unsaveableTeethDetails.setUnsaveableTeethUR8(dentalDetailBo.getUnsaveableTeethUR8());
		unsaveableTeethDetails.setDentalDetails(dentalDetails);
		dentalDetails.setDentalId(dentalDetailBo.getDentalId());
		dentalDetails.setConditionOfGums(dentalDetailBo.getConditionOfGums());
		dentalDetails.setDentalUnsaveableTeethDetails(unsaveableTeethDetails);
		dentalDetails.setDentalMissingTeethDetails(missingTeethDetails);
		//dentalDetails.setPatientHINNO(dentalDetailBo.getPatientHINNO());
		dentalDetails.setLastChgBy(userId);
		dentalDetails.setRemarks(dentalDetailBo.getRemarks());
		dentalDetails.setTotalMissing(dentalDetailBo.getTotalMissing());
		dentalDetails.setTotalNoOfDefectiveTeeth(dentalDetailBo.getTotalNoOfDefectiveTeeth());
		dentalDetails.setTotalNoOfDentalPoints(dentalDetailBo.getTotalNoOfDentalPoints());
		dentalDetails.setTotalNoOfTeeth(dentalDetailBo.getTotalNoOfTeeth());
		dentalDetails.setTotalUnsaveable(dentalDetailBo.getTotalUnsaveable());
		dentalDetails.setMedicalOfficerId(dentalDetailBo.getMedicalOfficerID());

		return iMedicalExamDao.saveDentalDetails(dentalDetails);
	}

	@Override
	public Form3BBo get3BFormData(long appointMentId,long hospitalId) {
		List<PatientImmunizationDetails> patientImmunizationDetails =null;
		SysExam sysexamPatientDetails =null;
		LifeStyleFactors lifeStyleFactorsPatientDetails =null;
		EyeEnt eyeEntPatientDetails =null;
		DentalDetails dentalPatientDetails=null;
		List<InvestigationHeader> investigationHeaderDetails;
		Form3BBo form3BBo = new Form3BBo();
		long patientId=0;
		long maxAppointmentId=0;
		Users medicalOfficer=null;

		AppointmentRegister appReg = iMedicalExamDao.get3BFormData(appointMentId,hospitalId);
		if(appReg==null)
			throw new NotFoundException(messageSource.getMessage("7", null, LocaleContextHolder.getLocale()));

		patientId=appReg.getPatient().getPatientId();
		form3BBo.setAppointmentId(appointMentId);
		try{				
			maxAppointmentId=iMedicalExamDao.maxAppointmentId(patientId);
		}
		catch(Exception e){}

		try{	
			String prevMedCat=iMedicalExamDao.getPrevMedCat(patientId);
			form3BBo.setPrevMedicalCat(prevMedCat!=null?prevMedCat:"");
		}
		catch(Exception e){}

		Long prevMedCatId=iMedicalExamDao.getPrevMedicalCatId(patientId);
		try{
			String pastMedHist=iMedicalExamDao.getPastMedHist(patientId);
			form3BBo.setPastMedHist(pastMedHist!=null?pastMedHist:"");
		}catch(Exception e){}
		dentalPatientDetails=appReg.getDentalDetails();	
		//form3BBo.setDentalId(dentalPatientDetails.getDentalId());
		if((dentalPatientDetails==null || dentalPatientDetails.getDentalMissingTeethDetails()==null) && maxAppointmentId!=0){
			dentalPatientDetails = iMedicalExamDao.getdentalDetails3BFormData(maxAppointmentId);
		}else {
			if(dentalPatientDetails!=null && dentalPatientDetails.getDentalMissingTeethDetails() !=null){
				form3BBo.setDentalMtId(dentalPatientDetails.getDentalMissingTeethDetails().getId());
				form3BBo.setDentalUtId(dentalPatientDetails.getDentalUnsaveableTeethDetails().getId());
				form3BBo.setMedicalOfficerId(dentalPatientDetails.getMedicalOfficerId());
				if(dentalPatientDetails.getMedicalOfficerId()!=null) {
					medicalOfficer=iMedicalExamDao.getDentalOfficer(dentalPatientDetails.getMedicalOfficerId());
					form3BBo.setMedicalOfficer(medicalOfficer.getLoginName());
				}
			}
		}
		if(dentalPatientDetails!=null){
			form3BBo.setTotalNoOfTeeth(dentalPatientDetails.getTotalNoOfTeeth());
			form3BBo.setTotalNoOfDefectiveTeeth(dentalPatientDetails.getTotalNoOfDefectiveTeeth());
			form3BBo.setTotalNoOfDentalPoints(dentalPatientDetails.getTotalNoOfDentalPoints());
			form3BBo.setTotalMissing(dentalPatientDetails.getTotalMissing());
			form3BBo.setTotalUnsaveable(dentalPatientDetails.getTotalUnsaveable());
			form3BBo.setConditionOfGums(dentalPatientDetails.getConditionOfGums());
			form3BBo.setRemarks(dentalPatientDetails.getRemarks());

			if(dentalPatientDetails.getDentalMissingTeethDetails()!=null){
				form3BBo.setMissedTeethUL1(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL1());
				form3BBo.setMissedTeethUL2(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL2());
				form3BBo.setMissedTeethUL3(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL3());
				form3BBo.setMissedTeethUL4(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL4());
				form3BBo.setMissedTeethUL5(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL5());
				form3BBo.setMissedTeethUL6(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL6());
				form3BBo.setMissedTeethUL7(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL7());
				form3BBo.setMissedTeethUL8(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUL8());

				form3BBo.setMissedTeethLL1(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL1());
				form3BBo.setMissedTeethLL2(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL2());
				form3BBo.setMissedTeethLL3(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL3());
				form3BBo.setMissedTeethLL4(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL4());
				form3BBo.setMissedTeethLL5(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL5());
				form3BBo.setMissedTeethLL6(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL6());
				form3BBo.setMissedTeethLL7(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL7());
				form3BBo.setMissedTeethLL8(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLL8());

				form3BBo.setMissedTeethLR1(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR1());
				form3BBo.setMissedTeethLR2(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR2());
				form3BBo.setMissedTeethLR3(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR3());
				form3BBo.setMissedTeethLR4(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR4());
				form3BBo.setMissedTeethLR5(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR5());
				form3BBo.setMissedTeethLR6(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR6());
				form3BBo.setMissedTeethLR7(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR7());
				form3BBo.setMissedTeethLR8(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethLR8());

				form3BBo.setMissedTeethUR1(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR1());
				form3BBo.setMissedTeethUR2(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR2());
				form3BBo.setMissedTeethUR3(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR3());
				form3BBo.setMissedTeethUR4(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR4());
				form3BBo.setMissedTeethUR5(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR5());
				form3BBo.setMissedTeethUR6(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR6());
				form3BBo.setMissedTeethUR7(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR7());
				form3BBo.setMissedTeethUR8(dentalPatientDetails.getDentalMissingTeethDetails().getMissedTeethUR8());
			}
			if(dentalPatientDetails.getDentalUnsaveableTeethDetails()!=null){
				form3BBo.setUnsaveableTeethUL1(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL1());
				form3BBo.setUnsaveableTeethUL2(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL2());
				form3BBo.setUnsaveableTeethUL3(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL3());
				form3BBo.setUnsaveableTeethUL4(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL4());
				form3BBo.setUnsaveableTeethUL5(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL5());
				form3BBo.setUnsaveableTeethUL6(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL6());
				form3BBo.setUnsaveableTeethUL7(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL7());
				form3BBo.setUnsaveableTeethUL8(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUL8());

				form3BBo.setUnsaveableTeethLL1(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL1());
				form3BBo.setUnsaveableTeethLL2(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL2());
				form3BBo.setUnsaveableTeethLL3(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL3());
				form3BBo.setUnsaveableTeethLL4(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL4());
				form3BBo.setUnsaveableTeethLL5(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL5());
				form3BBo.setUnsaveableTeethLL6(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL6());
				form3BBo.setUnsaveableTeethLL7(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL7());
				form3BBo.setUnsaveableTeethLL8(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLL8());

				form3BBo.setUnsaveableTeethLR1(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR1());
				form3BBo.setUnsaveableTeethLR2(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR2());
				form3BBo.setUnsaveableTeethLR3(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR3());
				form3BBo.setUnsaveableTeethLR4(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR4());
				form3BBo.setUnsaveableTeethLR5(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR5());
				form3BBo.setUnsaveableTeethLR6(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR6());
				form3BBo.setUnsaveableTeethLR7(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR7());
				form3BBo.setUnsaveableTeethLR8(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethLR8());

				form3BBo.setUnsaveableTeethUR1(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR1());
				form3BBo.setUnsaveableTeethUR2(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR2());
				form3BBo.setUnsaveableTeethUR3(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR3());
				form3BBo.setUnsaveableTeethUR4(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR4());
				form3BBo.setUnsaveableTeethUR5(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR5());
				form3BBo.setUnsaveableTeethUR6(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR6());
				form3BBo.setUnsaveableTeethUR7(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR7());
				form3BBo.setUnsaveableTeethUR8(dentalPatientDetails.getDentalUnsaveableTeethDetails().getUnsaveableTeethUR8());
			}
		}

		investigationHeaderDetails=appReg.getInvestigationHeader();
		if(investigationHeaderDetails!=null){
			form3BBo.setInvestigationHeaderList(investigationHeaderDetails);
		}

		try {
		patientImmunizationDetails = iMedicalExamDao.getPatientImmunizationDetails(patientId);
		form3BBo.setPatientImmunizationDetails(patientImmunizationDetails);
		}catch(Exception e) {}
		
		sysexamPatientDetails=appReg.getSysExam();
		if(sysexamPatientDetails==null && maxAppointmentId!=0){
			sysexamPatientDetails = iMedicalExamDao.getsysexam3BFormData(maxAppointmentId);
		}

		lifeStyleFactorsPatientDetails=appReg.getLifeStyleFactors();
		if(lifeStyleFactorsPatientDetails==null && maxAppointmentId!=0){
			lifeStyleFactorsPatientDetails = iMedicalExamDao.getlifeStyle3BFormData(maxAppointmentId);
		}

		eyeEntPatientDetails=appReg.getEyeEnt();
		if(eyeEntPatientDetails==null && maxAppointmentId!=0){
			eyeEntPatientDetails = iMedicalExamDao.geteyeEnt3BFormData(maxAppointmentId);
		}

		LocalDate currentDate =LocalDate.now(); 
		if(appReg!=null){				
			form3BBo.setPatientName(appReg.getPatient().getPatientName());
			form3BBo.setPatientId(appReg.getPatientId());
			form3BBo.setPatientHINNO(appReg.getPatient().getPatientHINNO());
			form3BBo.setPatientServiceNo(appReg.getPatient().getPatientServiceNo());
			form3BBo.setPatientUnitName(appReg.getPatient().getMasUnit().getUnitName());
			form3BBo.setPatientGender(AwamssUtil.calculateAge(appReg.getPatient().getPatientDOB(),currentDate) +"/" +appReg.getPatient().getPatientGender());
			form3BBo.setPatientDOB(appReg.getPatient().getPatientDOB());
			form3BBo.setPatientDOC(appReg.getPatient().getPatientDOC());
			form3BBo.setPatientCommType(appReg.getPatient().getTypeOfComm());
			form3BBo.setRankName(appReg.getPatient().getMasRank().getRankName());
			form3BBo.setPatientRealation(appReg.getPatient().getMasRelation().getRelationName());
			form3BBo.setPatientBranchId(appReg.getPatient().getMasBranchTrade().getBtCode());
			form3BBo.setOccationName(appReg.getMasOccation().getOccationName());
			form3BBo.setPatientAddress(appReg.getPatient().getPatientAddress() == null?" ":appReg.getPatient().getPatientAddress().trim());
			form3BBo.setPatientContactNo(appReg.getPatient().getPatientContactNo());
			if(appReg.getCategoryId() !=null && appReg.getCategoryId() >0) {
				form3BBo.setNewMedicalCatId(appReg.getCategoryId());
				form3BBo.setIsPermanent(appReg.getIsPermanent());
				form3BBo.setDisPeriodInWeeks(appReg.getDisPeriodInWeeks());
			}else if(prevMedCatId!=null && prevMedCatId>0) {
				form3BBo.setNewMedicalCatId(prevMedCatId);
			}

			//getting ObservationDetails(Anita)
			if(appReg.getArObservationList()!=null && !appReg.getArObservationList().isEmpty()) {
				appReg.getArObservationList().removeIf(observation -> observation.getStatus().equals("C"));
				form3BBo.setArObservationDetails(appReg.getArObservationList());
			}
		}

		if(eyeEntPatientDetails!=null){
			form3BBo.setVisionDistVsnwithoutGlsR( eyeEntPatientDetails.getVisionDistVsnwithoutGlsR());
			form3BBo.setVisionDistVsnWithoutGlsL( eyeEntPatientDetails.getVisionDistVsnWithoutGlsL());
			form3BBo.setVisionDistVsnWithGlsR( eyeEntPatientDetails.getVisionDistVsnWithGlsR());
			form3BBo.setVisionDistVsnWithGlsL( eyeEntPatientDetails.getVisionDistVsnWithGlsL());
			form3BBo.setVisionNearVsnWithoutGlsR( eyeEntPatientDetails.getVisionNearVsnWithoutGlsR());
			form3BBo.setVisionNearVsnWithoutGlsL( eyeEntPatientDetails.getVisionNearVsnWithoutGlsL());
			form3BBo.setVisionNearVsnWithGlsR( eyeEntPatientDetails.getVisionNearVsnWithGlsR());
			form3BBo.setVisionNearVsnWithGlsL( eyeEntPatientDetails.getVisionNearVsnWithGlsL());
			form3BBo.setVisionColourPercaption(eyeEntPatientDetails.getVisionColourPercaption());
			form3BBo.setHearingFWR( eyeEntPatientDetails.getHearingFWR());
			form3BBo.setHearingFWL( eyeEntPatientDetails.getHearingFWL());
			form3BBo.setHearingFWBoth( eyeEntPatientDetails.getHearingFWBoth());
			form3BBo.setHearingRCV( eyeEntPatientDetails.getHearingRCV());
			form3BBo.setHearingLCV( eyeEntPatientDetails.getHearingLCV());
			form3BBo.setHearingCVBoth( eyeEntPatientDetails.getHearingCVBoth());
			form3BBo.setHearingTympMembraneLeft( eyeEntPatientDetails.getHearingTympMembraneLeft());
			form3BBo.setHearingTympMembraneRight( eyeEntPatientDetails.getHearingTympMembraneRight());
			form3BBo.setHearingMobilityR( eyeEntPatientDetails.getHearingMobilityR());
			form3BBo.setHearingMobilityL( eyeEntPatientDetails.getHearingMobilityL());
			form3BBo.setHearingNoseThroatSinuses(eyeEntPatientDetails.getHearingNoseThroatSinuses());
			form3BBo.setHearingAudiometryRecord( eyeEntPatientDetails.getHearingAudiometryRecord());
		}
		if(lifeStyleFactorsPatientDetails!=null){
			form3BBo.setCoronaryRiskFactors(lifeStyleFactorsPatientDetails.getCoronaryRiskFactors());
			//form3BBo.setFamilyHistory(lifeStyleFactorsPatientDetails.getFamilyHistory());
			ArrayList<Long> list=new ArrayList<Long>();
			List<FamilyHistory> familyHistoryList = lifeStyleFactorsPatientDetails.getFamilyHistory();
			familyHistoryList.forEach(elem ->{
				list.add(elem.getFamilyHistoryId());
			});
			form3BBo.setFamilyHistory(list);
			form3BBo.setAllergies(lifeStyleFactorsPatientDetails.getAllergies());
			form3BBo.setAlcohol(lifeStyleFactorsPatientDetails.getAlcohol());
			form3BBo.setIsSmoker(lifeStyleFactorsPatientDetails.getIsSmoker());
			form3BBo.setGt10Smoker(lifeStyleFactorsPatientDetails.getGt10Smoker());
			form3BBo.setIsAdvice(lifeStyleFactorsPatientDetails.getIsAdvice());
			form3BBo.setObservation(lifeStyleFactorsPatientDetails.getObservation());
		}
		if(sysexamPatientDetails!=null){
			form3BBo.setPhyCapHeight( sysexamPatientDetails.getPhyCapHeight());
			form3BBo.setPhyCapWeight( sysexamPatientDetails.getPhyCapWeight());
			form3BBo.setPhyCapIdealWeight( sysexamPatientDetails.getPhyCapIdealWeight());
			form3BBo.setPhyCapOverWeight( sysexamPatientDetails.getPhyCapOverWeight());
			form3BBo.setPhyCapBMI( sysexamPatientDetails.getPhyCapBMI());
			form3BBo.setPhyCapWaist( sysexamPatientDetails.getPhyCapWaist());
			form3BBo.setPhyCapHip( sysexamPatientDetails.getPhyCapHip());
			form3BBo.setPhyCapWHR( sysexamPatientDetails.getPhyCapWHR());
			form3BBo.setPhyCapChestFullexpiration( sysexamPatientDetails.getPhyCapChestFullexpiration());
			form3BBo.setPhyCapRangeOfExpansion( sysexamPatientDetails.getPhyCapRangeOfExpansion());
			form3BBo.setPhyCapSportsman( sysexamPatientDetails.getPhyCapSportsman());
			form3BBo.setCardioPulse( sysexamPatientDetails.getCardioPulse());
			form3BBo.setCardioBP( sysexamPatientDetails.getCardioBP());
			form3BBo.setCardioPeripheralPulsation( sysexamPatientDetails.getCardioPeripheralPulsation());
			form3BBo.setCardioHeartSize( sysexamPatientDetails.getCardioHeartSize());
			form3BBo.setCardioSounds( sysexamPatientDetails.getCardioSounds());
			form3BBo.setCardioRhythm( sysexamPatientDetails.getCardioRhythm());
			form3BBo.setRespiratorySystem( sysexamPatientDetails.getRespiratorySystem());
			form3BBo.setGastroLiver( sysexamPatientDetails.getGastroLiver());
			form3BBo.setGastroSpleen( sysexamPatientDetails.getGastroSpleen());
			form3BBo.setCentralHigherMentalFunction( sysexamPatientDetails.getCentralHigherMentalFunction());
			form3BBo.setCentralSpeech( sysexamPatientDetails.getCentralSpeech());
			form3BBo.setCentralReflexes( sysexamPatientDetails.getCentralReflexes());
			form3BBo.setCentralTremors( sysexamPatientDetails.getCentralTremors());
			form3BBo.setCentralSelfBalancing( sysexamPatientDetails.getCentralSelfBalancing());
			form3BBo.setLocomotorSystem( sysexamPatientDetails.getLocomotorSystem());
			form3BBo.setSpine( sysexamPatientDetails.getSpine());
			form3BBo.setHernia( sysexamPatientDetails.getHernia());
			form3BBo.setHydrocele( sysexamPatientDetails.getHydrocele());
			form3BBo.setHemorrhoids( sysexamPatientDetails.getHemorrhoids());
			form3BBo.setBreast( sysexamPatientDetails.getBreast());
			form3BBo.setGynecologyMenstrualHistory( sysexamPatientDetails.getGynecologyMenstrualHistory());
			form3BBo.setGynecologyLMP(sysexamPatientDetails.getGynecologyLMP());
			form3BBo.setGynecologyNoOfPregnancy( sysexamPatientDetails.getGynecologyNoOfPregnancy());
			form3BBo.setGynecologyNoOfAbortions( sysexamPatientDetails.getGynecologyNoOfAbortions());
			form3BBo.setGynecologyNoOfChildren( sysexamPatientDetails.getGynecologyNoOfChildren());
			form3BBo.setGynecologyLastConfinementOn(sysexamPatientDetails.getGynecologyLastConfinementOn());
			form3BBo.setGynecologyVaginalDischarge( sysexamPatientDetails.getGynecologyVaginalDischarge() );
			form3BBo.setGynecologyProlapse( sysexamPatientDetails.getGynecologyProlapse());
			form3BBo.setGynecologyUSGAbdomen( sysexamPatientDetails.getGynecologyUSGAbdomen());
		}
		return form3BBo;
	}

	@Override
	public Boolean saveInvestigatedBy(InvestigationSettingBO investigationSetting, long userId, long hospitalId){
		Boolean save = false;
		String investigatedBy="";

		if (investigationSetting == null) {
			return save;
		}

		if(investigationSetting.getInvestigateMB()!=null){
			investigatedBy="MB";
		}
		if(investigationSetting.getInvestigateME()!=null){
			investigatedBy="ME";
		}

		InvestigationSetting  investigationSetting1 = new InvestigationSetting();
		investigationSetting1.setInvestigatedBy(investigatedBy);
		investigationSetting1.setHospital_Id(hospitalId);
		try {
			save = iMedicalExamDao.saveInvestigatedBy(investigationSetting1);

		} catch (Exception e) {
			log.error("Error Occured : ", e);
		}
		return save;
	}

	@Override
	public Boolean approveDentalDetails(DentalDetailsBo dentalDetailBo,long userId) {

		DentalMissingTeethDetails missingTeethDetails=null;
		DentalDetails dentalDetails=null;
		DentalUnsaveableTeethDetails unsaveableTeethDetails=null;

		dentalDetails =iMedicalExamDao.getDentalDetails(dentalDetailBo.getDentalId());
		missingTeethDetails = new DentalMissingTeethDetails();

		missingTeethDetails.setId(dentalDetailBo.getMissingTeethId());
		missingTeethDetails.setMissedTeethUL1(dentalDetailBo.getMissedTeethUL1()==null?false:dentalDetailBo.getMissedTeethUL1());
		missingTeethDetails.setMissedTeethUL2(dentalDetailBo.getMissedTeethUL2());
		missingTeethDetails.setMissedTeethUL3(dentalDetailBo.getMissedTeethUL3());
		missingTeethDetails.setMissedTeethUL4(dentalDetailBo.getMissedTeethUL4());
		missingTeethDetails.setMissedTeethUL5(dentalDetailBo.getMissedTeethUL5());
		missingTeethDetails.setMissedTeethUL6(dentalDetailBo.getMissedTeethUL6());
		missingTeethDetails.setMissedTeethUL7(dentalDetailBo.getMissedTeethUL7());
		missingTeethDetails.setMissedTeethUL8(dentalDetailBo.getMissedTeethUL8());

		missingTeethDetails.setMissedTeethLL1(dentalDetailBo.getMissedTeethLL1());
		missingTeethDetails.setMissedTeethLL2(dentalDetailBo.getMissedTeethLL2());
		missingTeethDetails.setMissedTeethLL3(dentalDetailBo.getMissedTeethLL3());
		missingTeethDetails.setMissedTeethLL4(dentalDetailBo.getMissedTeethLL4());
		missingTeethDetails.setMissedTeethLL5(dentalDetailBo.getMissedTeethLL5());
		missingTeethDetails.setMissedTeethLL6(dentalDetailBo.getMissedTeethLL6());
		missingTeethDetails.setMissedTeethLL7(dentalDetailBo.getMissedTeethLL7());
		missingTeethDetails.setMissedTeethLL8(dentalDetailBo.getMissedTeethLL8());

		missingTeethDetails.setMissedTeethLR1(dentalDetailBo.getMissedTeethLR1());
		missingTeethDetails.setMissedTeethLR2(dentalDetailBo.getMissedTeethLR2());
		missingTeethDetails.setMissedTeethLR3(dentalDetailBo.getMissedTeethLR3());
		missingTeethDetails.setMissedTeethLR4(dentalDetailBo.getMissedTeethLR4());
		missingTeethDetails.setMissedTeethLR5(dentalDetailBo.getMissedTeethLR5());
		missingTeethDetails.setMissedTeethLR6(dentalDetailBo.getMissedTeethLR6());
		missingTeethDetails.setMissedTeethLR7(dentalDetailBo.getMissedTeethLR7());
		missingTeethDetails.setMissedTeethLR8(dentalDetailBo.getMissedTeethLR8());

		missingTeethDetails.setMissedTeethUR1(dentalDetailBo.getMissedTeethUR1());
		missingTeethDetails.setMissedTeethUR2(dentalDetailBo.getMissedTeethUR2());
		missingTeethDetails.setMissedTeethUR3(dentalDetailBo.getMissedTeethUR3());
		missingTeethDetails.setMissedTeethUR4(dentalDetailBo.getMissedTeethUR4());
		missingTeethDetails.setMissedTeethUR5(dentalDetailBo.getMissedTeethUR5());
		missingTeethDetails.setMissedTeethUR6(dentalDetailBo.getMissedTeethUR6());
		missingTeethDetails.setMissedTeethUR7(dentalDetailBo.getMissedTeethUR7());
		missingTeethDetails.setMissedTeethUR8(dentalDetailBo.getMissedTeethUR8());
		missingTeethDetails.setDentalDetails(dentalDetails);

		unsaveableTeethDetails = new DentalUnsaveableTeethDetails();
		unsaveableTeethDetails.setId(dentalDetailBo.getUnsaveableTeethId());
		unsaveableTeethDetails.setUnsaveableTeethUL1(dentalDetailBo.getUnsaveableTeethUL1());
		unsaveableTeethDetails.setUnsaveableTeethUL2(dentalDetailBo.getUnsaveableTeethUL2());
		unsaveableTeethDetails.setUnsaveableTeethUL3(dentalDetailBo.getUnsaveableTeethUL3());
		unsaveableTeethDetails.setUnsaveableTeethUL4(dentalDetailBo.getUnsaveableTeethUL4());
		unsaveableTeethDetails.setUnsaveableTeethUL5(dentalDetailBo.getUnsaveableTeethUL5());
		unsaveableTeethDetails.setUnsaveableTeethUL6(dentalDetailBo.getUnsaveableTeethUL6());
		unsaveableTeethDetails.setUnsaveableTeethUL7(dentalDetailBo.getUnsaveableTeethUL7());
		unsaveableTeethDetails.setUnsaveableTeethUL8(dentalDetailBo.getUnsaveableTeethUL8());

		unsaveableTeethDetails.setUnsaveableTeethLL1(dentalDetailBo.getUnsaveableTeethLL1());
		unsaveableTeethDetails.setUnsaveableTeethLL2(dentalDetailBo.getUnsaveableTeethLL2());
		unsaveableTeethDetails.setUnsaveableTeethLL3(dentalDetailBo.getUnsaveableTeethLL3());
		unsaveableTeethDetails.setUnsaveableTeethLL4(dentalDetailBo.getUnsaveableTeethLL4());
		unsaveableTeethDetails.setUnsaveableTeethLL5(dentalDetailBo.getUnsaveableTeethLL5());
		unsaveableTeethDetails.setUnsaveableTeethLL6(dentalDetailBo.getUnsaveableTeethLL6());
		unsaveableTeethDetails.setUnsaveableTeethLL7(dentalDetailBo.getUnsaveableTeethLL7());
		unsaveableTeethDetails.setUnsaveableTeethLL8(dentalDetailBo.getUnsaveableTeethLL8());

		unsaveableTeethDetails.setUnsaveableTeethLR1(dentalDetailBo.getUnsaveableTeethLR1());
		unsaveableTeethDetails.setUnsaveableTeethLR2(dentalDetailBo.getUnsaveableTeethLR2());
		unsaveableTeethDetails.setUnsaveableTeethLR3(dentalDetailBo.getUnsaveableTeethLR3());
		unsaveableTeethDetails.setUnsaveableTeethLR4(dentalDetailBo.getUnsaveableTeethLR4());
		unsaveableTeethDetails.setUnsaveableTeethLR5(dentalDetailBo.getUnsaveableTeethLR5());
		unsaveableTeethDetails.setUnsaveableTeethLR6(dentalDetailBo.getUnsaveableTeethLR6());
		unsaveableTeethDetails.setUnsaveableTeethLR7(dentalDetailBo.getUnsaveableTeethLR7());
		unsaveableTeethDetails.setUnsaveableTeethLR8(dentalDetailBo.getUnsaveableTeethLR8());

		unsaveableTeethDetails.setUnsaveableTeethUR1(dentalDetailBo.getUnsaveableTeethUR1());
		unsaveableTeethDetails.setUnsaveableTeethUR2(dentalDetailBo.getUnsaveableTeethUR2());
		unsaveableTeethDetails.setUnsaveableTeethUR3(dentalDetailBo.getUnsaveableTeethUR3());
		unsaveableTeethDetails.setUnsaveableTeethUR4(dentalDetailBo.getUnsaveableTeethUR4());
		unsaveableTeethDetails.setUnsaveableTeethUR5(dentalDetailBo.getUnsaveableTeethUR5());
		unsaveableTeethDetails.setUnsaveableTeethUR6(dentalDetailBo.getUnsaveableTeethUR6());
		unsaveableTeethDetails.setUnsaveableTeethUR7(dentalDetailBo.getUnsaveableTeethUR7());
		unsaveableTeethDetails.setUnsaveableTeethUR8(dentalDetailBo.getUnsaveableTeethUR8());
		unsaveableTeethDetails.setDentalDetails(dentalDetails);

		dentalDetails.setConditionOfGums(dentalDetailBo.getConditionOfGums());
		dentalDetails.setDentalUnsaveableTeethDetails(unsaveableTeethDetails);
		dentalDetails.setDentalMissingTeethDetails(missingTeethDetails);
		//dentalDetails.setPatientHINNO(dentalDetailBo.getPatientHINNO());
		dentalDetails.setRemarks(dentalDetailBo.getRemarks());
		dentalDetails.setTotalMissing(dentalDetailBo.getTotalMissing());
		dentalDetails.setTotalNoOfDefectiveTeeth(dentalDetailBo.getTotalNoOfDefectiveTeeth());
		dentalDetails.setTotalNoOfDentalPoints(dentalDetailBo.getTotalNoOfDentalPoints());
		dentalDetails.setTotalNoOfTeeth(dentalDetailBo.getTotalNoOfTeeth());
		dentalDetails.setTotalUnsaveable(dentalDetailBo.getTotalUnsaveable());
		dentalDetails.setMedicalOfficerId(dentalDetailBo.getMedicalOfficerID());
		dentalDetails.setLastChgBy(userId);

		return iMedicalExamDao.approveDentalDetails(dentalDetails);
	}

	@Override
	@Transactional
	public boolean save3BFormData(Form3BBo form3bBo, long userId, long hospitalId, String sType) {
		boolean bResult = false;
		AppointmentRegister appointmetRegister =null;
		DentalDetails dentalDetails=new DentalDetails();
		DentalMissingTeethDetails dentalMissingTeethDetails= new DentalMissingTeethDetails();
		DentalUnsaveableTeethDetails dentalUnsaveableTeethDetails=new DentalUnsaveableTeethDetails();
		EyeEnt eyeEnt=new EyeEnt();
		SysExam sysExam=new SysExam();
		LifeStyleFactors lifeStyleFactors=new LifeStyleFactors();
		List<PatientImmunizationDetails> patientImmunizationDetails=new ArrayList<PatientImmunizationDetails>();
		List<ArObservation> arObservationDetails=new ArrayList<ArObservation>();
		List<InvestigationHeader> invHeaderList=new ArrayList<InvestigationHeader>();
		MasStatus status=null;
		AppRegTrail appRegTrail=null;

		//get Appointment Register Detail 

		appointmetRegister=iMedicalExamDao.findByAppointmentId(form3bBo.getAppointmentId());

		dentalDetails =appointmetRegister.getDentalDetails();
		dentalDetails.setLastChgBy(userId);
		dentalDetails.setRemarks(form3bBo.getRemarks());
		dentalDetails.setTotalNoOfTeeth(form3bBo.getTotalNoOfTeeth());
		dentalDetails.setTotalNoOfDentalPoints(form3bBo.getTotalNoOfDentalPoints());
		dentalDetails.setTotalNoOfDefectiveTeeth(form3bBo.getTotalNoOfDefectiveTeeth());
		dentalDetails.setTotalMissing(form3bBo.getTotalMissing());
		dentalDetails.setTotalUnsaveable(form3bBo.getTotalUnsaveable());
		dentalDetails.setMedicalOfficerId(form3bBo.getMedicalOfficerId());
		dentalDetails.setConditionOfGums(form3bBo.getConditionOfGums());

		dentalMissingTeethDetails.setDentalDetails(dentalDetails);
		if(dentalDetails.getDentalMissingTeethDetails() !=null)
			dentalMissingTeethDetails=dentalDetails.getDentalMissingTeethDetails();

		dentalMissingTeethDetails.setMissedTeethLL1(form3bBo.getMissedTeethLL1());
		dentalMissingTeethDetails.setMissedTeethLL2(form3bBo.getMissedTeethLL2());
		dentalMissingTeethDetails.setMissedTeethLL3(form3bBo.getMissedTeethLL3());
		dentalMissingTeethDetails.setMissedTeethLL4(form3bBo.getMissedTeethLL4());
		dentalMissingTeethDetails.setMissedTeethLL5(form3bBo.getMissedTeethLL5());
		dentalMissingTeethDetails.setMissedTeethLL6(form3bBo.getMissedTeethLL6());
		dentalMissingTeethDetails.setMissedTeethLL7(form3bBo.getMissedTeethLL7());
		dentalMissingTeethDetails.setMissedTeethLL8(form3bBo.getMissedTeethLL8());

		dentalMissingTeethDetails.setMissedTeethLR1(form3bBo.getMissedTeethLR1());
		dentalMissingTeethDetails.setMissedTeethLR2(form3bBo.getMissedTeethLR2());
		dentalMissingTeethDetails.setMissedTeethLR3(form3bBo.getMissedTeethLR3());
		dentalMissingTeethDetails.setMissedTeethLR4(form3bBo.getMissedTeethLR4());
		dentalMissingTeethDetails.setMissedTeethLR5(form3bBo.getMissedTeethLR5());
		dentalMissingTeethDetails.setMissedTeethLR6(form3bBo.getMissedTeethLR6());
		dentalMissingTeethDetails.setMissedTeethLR7(form3bBo.getMissedTeethLR7());
		dentalMissingTeethDetails.setMissedTeethLR8(form3bBo.getMissedTeethLR8());

		dentalMissingTeethDetails.setMissedTeethUL1(form3bBo.getMissedTeethUL1());
		dentalMissingTeethDetails.setMissedTeethUL2(form3bBo.getMissedTeethUL2());
		dentalMissingTeethDetails.setMissedTeethUL3(form3bBo.getMissedTeethUL3());
		dentalMissingTeethDetails.setMissedTeethUL4(form3bBo.getMissedTeethUL4());
		dentalMissingTeethDetails.setMissedTeethUL5(form3bBo.getMissedTeethUL5());
		dentalMissingTeethDetails.setMissedTeethUL6(form3bBo.getMissedTeethUL6());
		dentalMissingTeethDetails.setMissedTeethUL7(form3bBo.getMissedTeethUL7());
		dentalMissingTeethDetails.setMissedTeethUL8(form3bBo.getMissedTeethUL8());

		dentalMissingTeethDetails.setMissedTeethUR1(form3bBo.getMissedTeethUR1());
		dentalMissingTeethDetails.setMissedTeethUR2(form3bBo.getMissedTeethUR2());
		dentalMissingTeethDetails.setMissedTeethUR3(form3bBo.getMissedTeethUR3());
		dentalMissingTeethDetails.setMissedTeethUR4(form3bBo.getMissedTeethUR4());
		dentalMissingTeethDetails.setMissedTeethUR5(form3bBo.getMissedTeethUR5());
		dentalMissingTeethDetails.setMissedTeethUR6(form3bBo.getMissedTeethUR6());
		dentalMissingTeethDetails.setMissedTeethUR7(form3bBo.getMissedTeethUR7());
		dentalMissingTeethDetails.setMissedTeethUR8(form3bBo.getMissedTeethUR8());

		dentalDetails.setDentalMissingTeethDetails(dentalMissingTeethDetails);

		/*****************************/
		dentalUnsaveableTeethDetails.setDentalDetails(dentalDetails);
		if(dentalDetails.getDentalUnsaveableTeethDetails() !=null)
			dentalUnsaveableTeethDetails=dentalDetails.getDentalUnsaveableTeethDetails();

		dentalUnsaveableTeethDetails.setUnsaveableTeethLL1(form3bBo.getMissedTeethLL1());
		dentalUnsaveableTeethDetails.setUnsaveableTeethLL2(form3bBo.getMissedTeethLL2());
		dentalUnsaveableTeethDetails.setUnsaveableTeethLL3(form3bBo.getMissedTeethLL3());
		dentalUnsaveableTeethDetails.setUnsaveableTeethLL4(form3bBo.getMissedTeethLL4());
		dentalUnsaveableTeethDetails.setUnsaveableTeethLL5(form3bBo.getMissedTeethLL5());
		dentalUnsaveableTeethDetails.setUnsaveableTeethLL6(form3bBo.getMissedTeethLL6());
		dentalUnsaveableTeethDetails.setUnsaveableTeethLL7(form3bBo.getMissedTeethLL7());
		dentalUnsaveableTeethDetails.setUnsaveableTeethLL8(form3bBo.getMissedTeethLL8());

		dentalUnsaveableTeethDetails.setUnsaveableTeethLR1(form3bBo.getUnsaveableTeethLR1());
		dentalUnsaveableTeethDetails.setUnsaveableTeethLR2(form3bBo.getUnsaveableTeethLR2());
		dentalUnsaveableTeethDetails.setUnsaveableTeethLR3(form3bBo.getUnsaveableTeethLR3());
		dentalUnsaveableTeethDetails.setUnsaveableTeethLR4(form3bBo.getUnsaveableTeethLR4());
		dentalUnsaveableTeethDetails.setUnsaveableTeethLR5(form3bBo.getUnsaveableTeethLR5());
		dentalUnsaveableTeethDetails.setUnsaveableTeethLR6(form3bBo.getUnsaveableTeethLR6());
		dentalUnsaveableTeethDetails.setUnsaveableTeethLR7(form3bBo.getUnsaveableTeethLR7());
		dentalUnsaveableTeethDetails.setUnsaveableTeethLR8(form3bBo.getUnsaveableTeethLR8());

		dentalUnsaveableTeethDetails.setUnsaveableTeethUL1(form3bBo.getUnsaveableTeethUL1());
		dentalUnsaveableTeethDetails.setUnsaveableTeethUL2(form3bBo.getUnsaveableTeethUL2());
		dentalUnsaveableTeethDetails.setUnsaveableTeethUL3(form3bBo.getUnsaveableTeethUL3());
		dentalUnsaveableTeethDetails.setUnsaveableTeethUL4(form3bBo.getUnsaveableTeethUL4());
		dentalUnsaveableTeethDetails.setUnsaveableTeethUL5(form3bBo.getUnsaveableTeethUL5());
		dentalUnsaveableTeethDetails.setUnsaveableTeethUL6(form3bBo.getUnsaveableTeethUL6());
		dentalUnsaveableTeethDetails.setUnsaveableTeethUL7(form3bBo.getUnsaveableTeethUL7());
		dentalUnsaveableTeethDetails.setUnsaveableTeethUL8(form3bBo.getUnsaveableTeethUL8());

		dentalUnsaveableTeethDetails.setUnsaveableTeethUR1(form3bBo.getUnsaveableTeethUR1());
		dentalUnsaveableTeethDetails.setUnsaveableTeethUR2(form3bBo.getUnsaveableTeethUR2());
		dentalUnsaveableTeethDetails.setUnsaveableTeethUR3(form3bBo.getUnsaveableTeethUR3());
		dentalUnsaveableTeethDetails.setUnsaveableTeethUR4(form3bBo.getUnsaveableTeethUR4());
		dentalUnsaveableTeethDetails.setUnsaveableTeethUR5(form3bBo.getUnsaveableTeethUR5());
		dentalUnsaveableTeethDetails.setUnsaveableTeethUR6(form3bBo.getUnsaveableTeethUR6());
		dentalUnsaveableTeethDetails.setUnsaveableTeethUR7(form3bBo.getUnsaveableTeethUR7());
		dentalUnsaveableTeethDetails.setUnsaveableTeethUR8(form3bBo.getUnsaveableTeethUR8());
		dentalDetails.setDentalUnsaveableTeethDetails(dentalUnsaveableTeethDetails);
		dentalDetails.setAppointmetRegister(appointmetRegister);
		appointmetRegister.setDentalDetails(dentalDetails);

		if(appointmetRegister.getEyeEnt()!=null)
			eyeEnt=appointmetRegister.getEyeEnt();

		eyeEnt.setAppointmentId(form3bBo.getAppointmentId());
		eyeEnt.setAppointmetRegister(appointmetRegister);
		eyeEnt.setHearingAudiometryRecord(form3bBo.getHearingAudiometryRecord());
		eyeEnt.setHearingCVBoth(form3bBo.getHearingCVBoth());
		eyeEnt.setHearingFWBoth(form3bBo.getHearingCVBoth());
		eyeEnt.setHearingFWL(form3bBo.getHearingFWL());
		eyeEnt.setHearingFWR(form3bBo.getHearingFWR());
		eyeEnt.setHearingLCV(form3bBo.getHearingLCV());
		eyeEnt.setHearingMobilityL(form3bBo.getHearingMobilityL());
		eyeEnt.setHearingMobilityR(form3bBo.getHearingMobilityR());
		eyeEnt.setHearingNoseThroatSinuses(form3bBo.getHearingNoseThroatSinuses());
		eyeEnt.setHearingRCV(form3bBo.getHearingRCV());
		eyeEnt.setHearingTympMembraneLeft(form3bBo.getHearingTympMembraneLeft());
		eyeEnt.setHearingTympMembraneRight(form3bBo.getHearingTympMembraneRight());
		eyeEnt.setVisionColourPercaption(form3bBo.getVisionColourPercaption());
		eyeEnt.setVisionDistVsnWithGlsL(form3bBo.getVisionDistVsnWithGlsL());
		eyeEnt.setVisionDistVsnWithGlsR(form3bBo.getVisionDistVsnWithGlsR());
		eyeEnt.setVisionDistVsnWithoutGlsL(form3bBo.getVisionDistVsnWithoutGlsL());
		eyeEnt.setVisionDistVsnwithoutGlsR(form3bBo.getVisionDistVsnwithoutGlsR());
		eyeEnt.setVisionNearVsnWithGlsL(form3bBo.getVisionNearVsnWithGlsL());
		eyeEnt.setVisionNearVsnWithGlsR(form3bBo.getVisionNearVsnWithGlsR());
		eyeEnt.setVisionNearVsnWithoutGlsL(form3bBo.getVisionNearVsnWithoutGlsL());
		eyeEnt.setVisionNearVsnWithoutGlsR(form3bBo.getVisionNearVsnWithoutGlsR());
		eyeEnt.setStatus("Y");
		appointmetRegister.setEyeEnt(eyeEnt);

		if(appointmetRegister.getSysExam()!=null)
			sysExam=appointmetRegister.getSysExam();

		sysExam.setAppointmentId(form3bBo.getAppointmentId());
		sysExam.setAppointmetRegister(appointmetRegister);
		sysExam.setPhyCapHeight(form3bBo.getPhyCapHeight());
		sysExam.setPhyCapWeight(form3bBo.getPhyCapWeight());
		sysExam.setPhyCapIdealWeight(form3bBo.getPhyCapIdealWeight());
		sysExam.setPhyCapOverWeight(form3bBo.getPhyCapOverWeight());
		sysExam.setPhyCapBMI(form3bBo.getPhyCapBMI());
		sysExam.setPhyCapWaist(form3bBo.getPhyCapWaist());
		sysExam.setPhyCapHip(form3bBo.getPhyCapHip());
		sysExam.setPhyCapWHR(form3bBo.getPhyCapWHR());
		sysExam.setPhyCapChestFullexpiration(form3bBo.getPhyCapChestFullexpiration());
		sysExam.setPhyCapRangeOfExpansion(form3bBo.getPhyCapRangeOfExpansion());
		sysExam.setPhyCapSportsman(form3bBo.getPhyCapSportsman());
		sysExam.setCardioPulse(form3bBo.getCardioPulse());
		sysExam.setCardioBP(form3bBo.getCardioBP());
		sysExam.setCardioPeripheralPulsation(form3bBo.getCardioPeripheralPulsation());
		sysExam.setCardioHeartSize(form3bBo.getCardioHeartSize());
		sysExam.setCardioSounds(form3bBo.getCardioSounds());
		sysExam.setCardioRhythm(form3bBo.getCardioRhythm());
		sysExam.setRespiratorySystem(form3bBo.getRespiratorySystem());
		sysExam.setGastroLiver(form3bBo.getGastroLiver());
		sysExam.setGastroSpleen(form3bBo.getGastroSpleen());
		sysExam.setCentralHigherMentalFunction(form3bBo.getCentralHigherMentalFunction());
		sysExam.setCentralSpeech(form3bBo.getCentralSpeech());
		sysExam.setCentralReflexes(form3bBo.getCentralReflexes());
		sysExam.setCentralTremors(form3bBo.getCentralTremors());
		sysExam.setCentralSelfBalancing(form3bBo.getCentralSelfBalancing());
		sysExam.setLocomotorSystem(form3bBo.getLocomotorSystem());
		sysExam.setSpine(form3bBo.getSpine());
		sysExam.setHernia(form3bBo.getHernia());
		sysExam.setHydrocele(form3bBo.getHydrocele());
		sysExam.setHemorrhoids(form3bBo.getHemorrhoids());
		sysExam.setBreast(form3bBo.getBreast());
		sysExam.setGynecologyMenstrualHistory(form3bBo.getGynecologyMenstrualHistory());
		sysExam.setGynecologyLMP(form3bBo.getGynecologyLMP());
		sysExam.setGynecologyNoOfPregnancy(form3bBo.getGynecologyNoOfPregnancy());
		sysExam.setGynecologyNoOfAbortions(form3bBo.getGynecologyNoOfAbortions());
		sysExam.setGynecologyNoOfChildren(form3bBo.getGynecologyNoOfChildren());
		sysExam.setGynecologyLastConfinementOn(form3bBo.getGynecologyLastConfinementOn());
		sysExam.setGynecologyVaginalDischarge(form3bBo.getGynecologyVaginalDischarge());
		sysExam.setGynecologyProlapse(form3bBo.getGynecologyProlapse());
		sysExam.setGynecologyUSGAbdomen(form3bBo.getGynecologyUSGAbdomen());
		sysExam.setStatus("Y");
		appointmetRegister.setSysExam(sysExam);

		if(appointmetRegister.getLifeStyleFactors()!=null)
			lifeStyleFactors=appointmetRegister.getLifeStyleFactors();

		lifeStyleFactors.setAlcohol(form3bBo.getAlcohol());
		lifeStyleFactors.setAllergies(form3bBo.getAllergies());
		lifeStyleFactors.setAppointmentId(form3bBo.getAppointmentId());
		lifeStyleFactors.setCoronaryRiskFactors(form3bBo.getCoronaryRiskFactors());
		lifeStyleFactors.setIsSmoker(form3bBo.getIsSmoker());
		lifeStyleFactors.setGt10Smoker(form3bBo.getGt10Smoker());
		lifeStyleFactors.setIsAdvice(form3bBo.getIsAdvice());
		lifeStyleFactors.setObservation(form3bBo.getObservation());
		lifeStyleFactors.setStatus("Y");
		lifeStyleFactors.setAppointmetRegister(appointmetRegister);


		if(sType.equalsIgnoreCase("MA") || sType.equalsIgnoreCase("MO") ||sType.equalsIgnoreCase("SMO")) {
			if(lifeStyleFactors.getLifeStyleFactorsId() !=null) {
				iMedicalExamDao.deleteFamilyHistory(lifeStyleFactors.getFamilyHistory()); 
			}

			List<FamilyHistory> familyHistoryList = new ArrayList<FamilyHistory>();
			FamilyHistory familyHistory =null;
			if(form3bBo.getFamilyHistory()!=null && form3bBo.getFamilyHistory().size()>0) {
				for(Long familyHistorys:form3bBo.getFamilyHistory()) { 
					familyHistory=new FamilyHistory(); 
					familyHistory.setFamilyHistoryId(familyHistorys.longValue());
					familyHistory.setLifeStyleFactors(lifeStyleFactors);
					familyHistoryList.add(familyHistory); 
				}
				lifeStyleFactors.setFamilyHistory(familyHistoryList);
			}


		}
		appointmetRegister.setLifeStyleFactors(lifeStyleFactors);

		//patientImmunizationDetails = iMedicalExamDao.getPatientImmunizationDetails(appointmetRegister.getPatientId());
		for (PatientImmunizationDetails patientImmunizationDetail : form3bBo.getPatientImmunizationDetails()) {
			patientImmunizationDetail.setLastChgBy(userId);
			patientImmunizationDetail.setHospitalId(hospitalId);
			patientImmunizationDetail.setPatientId(appointmetRegister.getPatientId());
			patientImmunizationDetail.setStatus("Y");
			patientImmunizationDetails.add(patientImmunizationDetail);
		}

		status = iMedicalExamDao.getMasStatus("INVESTIGATION_DETAILS","C");

		for(InvestigationHeader invHeader:form3bBo.getInvestigationHeaderList()) {
			InvestigationHeader invHeader1= iMedicalExamDao.findByHeaderId(invHeader.getHeaderId());
			invHeader1.setApprovedBy(userId);
			invHeader1.setApprovedDate(LocalDateTime.now());

			List<InvestigationDetails> invDetailList= new ArrayList<InvestigationDetails>();

			for (InvestigationDetails investigationDetails : invHeader.getInvestigationDetailsList()) {
				InvestigationDetails investigationDetails1 = iMedicalExamDao.findByDetailId(investigationDetails.getDetailId());
				investigationDetails1.setStatusId(status.getStatusId());
				investigationDetails1.setResult(investigationDetails.getResult());
				investigationDetails1.setLastChgDate(LocalDateTime.now());
				invDetailList.add(investigationDetails1);
			}

			invHeader1.setInvestigationDetailsList(invDetailList);
			invHeaderList.add(invHeader1);
		}

		appointmetRegister.setInvestigationHeader(invHeaderList);

		if(appointmetRegister.getAppRegTrail() != null)
			appRegTrail = appointmetRegister.getAppRegTrail();

		Integer rankPeriority= appointmetRegister.getPatient().getMasRank().getPeriority();

		//adding observation(Anita)

		if(form3bBo.getArObservationDetails()!=null && form3bBo.getArObservationDetails().size()>0) {
			List<ArObservation> arObservationList =form3bBo.getArObservationDetails();
			for (ArObservation temp : arObservationList) {
				ArObservation arObservation = iMedicalExamDao.findByObservationId(temp.getObservationId());
				arObservation.setLastChgBy(userId);
				arObservation.setHospitalId(hospitalId);
				arObservation.setLastReply(temp.getLastReply());
				arObservationDetails.add(arObservation);
			}
			appointmetRegister.setArObservationList(arObservationDetails);

		}
		if(sType.equalsIgnoreCase("MA")) {
			//By Anita
			if(form3bBo.getArObservationDetails()!=null && !form3bBo.getArObservationDetails().isEmpty()) {
				status = iMedicalExamDao.getMasStatus("Appointment_Register","MEOUMO");	
				appRegTrail.setMaId(userId);
				appRegTrail.setMaApproveDate(LocalDateTime.now());
			}
			else {
				status = iMedicalExamDao.getMasStatus("Appointment_Register","MO");
				appRegTrail = new AppRegTrail();
				appRegTrail.setMaId(userId);
				appRegTrail.setMaApproveDate(LocalDateTime.now());
				appRegTrail.setAppointmentId(appointmetRegister.getAppointmentId());
			}
		}
		else if(sType.equalsIgnoreCase("MO")) {

			appRegTrail.setMoId(userId);
			appRegTrail.setMoApproveDate(LocalDateTime.now());

			Approver3BSetting approver3BSetting=iMedicalExamDao.is3BApprover(hospitalId);
			boolean is3BApprover=false;
			if(approver3BSetting!=null) {
				is3BApprover=approver3BSetting.is3BApprover();
			}
			//By Anita   

			if(is3BApprover && rankPeriority==1) {
				if(form3bBo.getArObservationDetails()!=null && !form3bBo.getArObservationDetails().isEmpty()) {
					status = iMedicalExamDao.getMasStatus("Appointment_Register","MEOUSMO");	
				}else
					status = iMedicalExamDao.getMasStatus("Appointment_Register","SMO");
			}else if(is3BApprover && rankPeriority>1){
				if(form3bBo.getArObservationDetails()!=null && !form3bBo.getArObservationDetails().isEmpty()) {
					status = iMedicalExamDao.getMasStatus("Appointment_Register","MEOUCI");	
				}else
					status = iMedicalExamDao.getMasStatus("Appointment_Register","CIME");
			}else if(!is3BApprover){
				if(form3bBo.getArObservationDetails()!=null && !form3bBo.getArObservationDetails().isEmpty()) {
					status = iMedicalExamDao.getMasStatus("Appointment_Register","MEOUCI");	
				}else
					status = iMedicalExamDao.getMasStatus("Appointment_Register","CIME");
			}

		}
		else if(sType.equalsIgnoreCase("SMO")) {
			status = iMedicalExamDao.getMasStatus("Appointment_Register","MEC");
			appointmetRegister.setPerusingDate(LocalDateTime.now());
			appRegTrail.setSmoId(userId);
			appRegTrail.setSmoApproveDate(LocalDateTime.now());
		}

		appointmetRegister.setAppRegTrail(appRegTrail);
		appointmetRegister.setStatusId(status.getStatusId());
		appointmetRegister.setCategoryId(form3bBo.getNewMedicalCatId());
		appointmetRegister.setIsPermanent(form3bBo.getIsPermanent());
		appointmetRegister.setDisPeriodInWeeks(form3bBo.getDisPeriodInWeeks());
		//appointmetRegister.setMedCatEffectiveFrom(form3bBo.getMedCatEffectiveFrom());

		bResult= iMedicalExamDao.save3BFormData(appointmetRegister);

		if(patientImmunizationDetails.size()>0)
			bResult= iMedicalExamDao.savePatientImmunization(patientImmunizationDetails);

		return bResult;
	}

	@Override
	public boolean is3BApprover(long hospitalId) {
		Approver3BSetting approver3BSetting = null;
		boolean is3BApprover=false;
		try {
			approver3BSetting=iMedicalExamDao.is3BApprover(hospitalId);
			if(approver3BSetting!=null)
				is3BApprover=approver3BSetting.is3BApprover();
		}catch (Exception e) {
			log.error("Error Occured : ", e);
			
		}
		return is3BApprover;
	}

	@Override
	public boolean save3BApprover(boolean is3BApprover, long userId, long hospitalId) {
		boolean bResult = false;
		try {
			bResult= iMedicalExamDao.save3BApprover(is3BApprover,userId,hospitalId);
		}catch (Exception e) {
			log.error("Error Occured : ", e);
			
		}
		return bResult;
	}

	@Override
	public Map<String, Object> getConnection() {
		Map<String, Object> map =null;
		try {
			map=iMedicalExamDao.getConnection();
		}catch (Exception e) {
			log.error("Error Occured : ", e);
			
		}
		return map;
	}

	@Override
	public List<ApproverUserBO> get3BMEApprovers(long hospitalId,String sType) {
		List<Users> userList=iMedicalExamDao.get3BMEApprovers(hospitalId,sType);
		if(userList==null || userList.isEmpty())
			throw new NotFoundException(messageSource.getMessage("21", null, LocaleContextHolder.getLocale()));

		return ObjectMapperUtils.mapAll(userList, ApproverUserBO.class);
	}

	@Override
	public boolean saveApproverAuth(ObservationBO observationBO, long userId, long hospitalId,	String sType) {
		AppointmentRegister appointmetRegister = null;
		AppRegTrail appRegTrail= null;
		MasStatus status=null;
		appointmetRegister = iMedicalExamDao.findByAppointmentId(observationBO.getAppointmentId());
		appRegTrail=appointmetRegister.getAppRegTrail();
		if(sType.equalsIgnoreCase("CI")) {
			appRegTrail.setCiId(userId);
			appRegTrail.setCiApproveDate(LocalDateTime.now());
			appRegTrail.setCommApproverId(observationBO.getApproverId());
			appointmetRegister.setAppRegTrail(appRegTrail);
			
			List<ArObservation> arObservationDetails=new ArrayList<ArObservation>();
			if(observationBO.getArObservationDetails()!=null && !observationBO.getArObservationDetails().isEmpty()) {
				for (ArObservation temp : observationBO.getArObservationDetails()) {
					ArObservation arObservation=new ArObservation();
					if(temp.getObservationId()!=null && temp.getObservationId()>0) {
						arObservation = iMedicalExamDao.findByObservationId(temp.getObservationId());
						arObservation.setLastReply(temp.getLastReply());
						arObservation.setHospitalId(hospitalId);
						arObservation.setLastChgBy(userId);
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
						if(temp.getStatus()!=null && temp.getStatus().equalsIgnoreCase("O")) {
							arObservation.setStatus("O");
						}else
							arObservation.setStatus("C");	
						arObservationDetails.add(arObservation);
					}
				}
				appointmetRegister.setArObservationList(arObservationDetails);
			}
			
			//By Anita
			if(appointmetRegister.getArObservationList()!=null && appointmetRegister.getArObservationList().size()>0) {
				status = iMedicalExamDao.getMasStatus("Appointment_Register","MEOUCA");	
			}else {
				status = iMedicalExamDao.getMasStatus("Appointment_Register","CIMEA");
			}
		}else if(sType.equalsIgnoreCase("CA")) {

			//adding observation(Anita)
			List<ArObservation> arObservationDetails=new ArrayList<ArObservation>();
			String flag="close";
			if(observationBO.getArObservationDetails()!=null && !observationBO.getArObservationDetails().isEmpty()) {
				for (ArObservation temp : observationBO.getArObservationDetails()) {
					ArObservation arObservation=new ArObservation();
					if(temp.getObservationId()!=null && temp.getObservationId()>0) {
						arObservation = iMedicalExamDao.findByObservationId(temp.getObservationId());
						arObservation.setLastReply(temp.getLastReply());
						arObservation.setHospitalId(hospitalId);
						arObservation.setLastChgBy(userId);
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
						if(temp.getStatus()!=null && temp.getStatus().equalsIgnoreCase("O")) {
							arObservation.setStatus("O");
							flag="open";
						}else
							arObservation.setStatus("C");	
						arObservationDetails.add(arObservation);
					}
				}
				appointmetRegister.setArObservationList(arObservationDetails);
			}

			//By Anita
			if(observationBO.getArObservationDetails()!=null && flag.equalsIgnoreCase("open")) {
				status = iMedicalExamDao.getMasStatus("Appointment_Register","MEOUMA");
			}else {
				appRegTrail.setCommApproverApproveDate(LocalDateTime.now());
				appointmetRegister.setAppRegTrail(appRegTrail);

				appointmetRegister.setPerusingDate(LocalDateTime.now());
				status = iMedicalExamDao.getMasStatus("Appointment_Register","MEC");
			}

		}else if(sType.equalsIgnoreCase("AFROIC")) {
			appRegTrail.setAfroICId(userId);
			appRegTrail.setAfroICApproveDate(LocalDateTime.now());
			appRegTrail.setAfroApproverId(observationBO.getApproverId());
			appointmetRegister.setAppRegTrail(appRegTrail);

			status = iMedicalExamDao.getMasStatus("Appointment_Register","AFMEA");

		}else if(sType.equalsIgnoreCase("AFROAPP")) {
			appRegTrail.setAfroApproverApproveDate(LocalDateTime.now());
			appointmetRegister.setAppRegTrail(appRegTrail);
			appointmetRegister.setPerusingDate(LocalDateTime.now());
			status = iMedicalExamDao.getMasStatus("Appointment_Register","MEC");

		}else if(sType.equalsIgnoreCase("AHQIC")) {
			appRegTrail.setAhqICId(userId);
			appRegTrail.setAhqICApproveDate(LocalDateTime.now());
			appRegTrail.setAhqApproverId(observationBO.getApproverId());
			appointmetRegister.setAppRegTrail(appRegTrail);

			status = iMedicalExamDao.getMasStatus("Appointment_Register","HQMEA");

		}else if(sType.equalsIgnoreCase("AHQAPP")) {
			appRegTrail.setAhqApproverApproveDate(LocalDateTime.now());
			appointmetRegister.setAppRegTrail(appRegTrail);
			appointmetRegister.setPerusingDate(LocalDateTime.now());
			status = iMedicalExamDao.getMasStatus("Appointment_Register","MEC");

		}
		appointmetRegister.setStatusId(status.getStatusId());
		return iMedicalExamDao.save3BFormData(appointmetRegister);
	}

	@Override
	@Transactional
	public boolean saveBulkApproverAuth(BulkApproveBo bulkApproveBo, long userId,String sType) {
			return iMedicalExamDao.saveBulkApproverAuth(bulkApproveBo,userId,sType);
	}
	
	@Override
	public List<SiezeDataBO> getSieze3bdataByPatientId(Long patientId, Long hospitalId, String HospitalType) {
		List<SiezeDataBO> sieze3BDataBOList=null;
		List<Object[]> list3BData=null;
		
		boolean is3BPrint=iMedicalExamDao.is3BPrint(patientId,hospitalId,HospitalType);
		
		if(is3BPrint) {
			list3BData= iMedicalExamDao.getSieze3bdataByPatientId(patientId);
			if(list3BData==null || list3BData.isEmpty())
				throw new NotFoundException(messageSource.getMessage("7", null, LocaleContextHolder.getLocale()));

			if(list3BData!=null && list3BData.size()>0) {
				sieze3BDataBOList=new  ArrayList<SiezeDataBO>();
				for(Object obj[] : list3BData) {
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

	@Override
	public List<ArObservationTrail> getObservationDetails(Long observationId) {
		List<ArObservationTrail> arObservationTrailList=iMedicalExamDao.getObservationDetails(observationId);
		if(arObservationTrailList==null || arObservationTrailList.isEmpty())
			throw new NotFoundException(String.format(messageSource.getMessage("7", null, LocaleContextHolder.getLocale())));

		return arObservationTrailList;
	}
	
	@Override
	public List<OverdueListBO> getOverDueList(Date asOnDate, long hospitalId,String HospitalType) {
		List<OverdueListBO> overDueListBOList=null;
		List<Object> dataList = null;
		LocalDate Date =LocalDate.parse( new SimpleDateFormat("yyyy-MM-dd").format(asOnDate) );
		String date1=AwamssUtil.getDateFormat(Date.toString(),"yyyy-MM-dd","dd-MM-yy");
		dataList= iMedicalExamDao.getOverDueList(date1, hospitalId,HospitalType);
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
	public long getSiezeId(Long appointmentId) {
		long siezeId=iMedicalExamDao.getSiezeId(appointmentId);
		if(siezeId==0)
			throw new NotFoundException(messageSource.getMessage("7", null, LocaleContextHolder.getLocale()));
		return siezeId;
	}


}
