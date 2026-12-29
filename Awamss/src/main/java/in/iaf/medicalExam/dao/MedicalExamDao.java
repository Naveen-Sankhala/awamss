package in.iaf.medicalExam.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;

import org.hibernate.Session;
import org.hibernate.jdbc.Work;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.iaf.common.bo.OverdueListBO;
import in.iaf.database.awamss.entity.AppointmentRegister;
import in.iaf.database.awamss.entity.Approver3BSetting;
import in.iaf.database.awamss.entity.ArObservation;
import in.iaf.database.awamss.entity.ArObservationTrail;
import in.iaf.database.awamss.entity.DentalDetails;
import in.iaf.database.awamss.entity.EyeEnt;
import in.iaf.database.awamss.entity.FamilyHistory;
import in.iaf.database.awamss.entity.InvestigationDetails;
import in.iaf.database.awamss.entity.InvestigationHeader;
import in.iaf.database.awamss.entity.InvestigationRaiseDetail;
import in.iaf.database.awamss.entity.InvestigationSetting;
import in.iaf.database.awamss.entity.LifeStyleFactors;
import in.iaf.database.awamss.entity.MasStatus;
import in.iaf.database.awamss.entity.MasSubInvestigation;
import in.iaf.database.awamss.entity.Patient;
import in.iaf.database.awamss.entity.PatientImmunizationDetails;
import in.iaf.database.awamss.entity.SysExam;
import in.iaf.database.awamss.entity.UserRoles;
import in.iaf.database.awamss.entity.Users;
import in.iaf.database.awamss.repo.AppointmentRegisterJpaRepository;
import in.iaf.database.awamss.repo.Approver3BSettingJpaRepository;
import in.iaf.database.awamss.repo.ArObservationJpaRepository;
import in.iaf.database.awamss.repo.ArObservationTrailJpaRepository;
import in.iaf.database.awamss.repo.DentalDetailsJpaRepository;
import in.iaf.database.awamss.repo.DentalHospitalMappingJpaRepository;
import in.iaf.database.awamss.repo.EyeEntJpaRepository;
import in.iaf.database.awamss.repo.FamilyHistoryJpaRepository;
import in.iaf.database.awamss.repo.InvestigationDetailsJpaRepository;
import in.iaf.database.awamss.repo.InvestigationHeaderJpaRepository;
import in.iaf.database.awamss.repo.InvestigationSettingJpaRepository;
import in.iaf.database.awamss.repo.LifeStyleFactorsJpaRepository;
import in.iaf.database.awamss.repo.MasHospitalJpaRepository;
import in.iaf.database.awamss.repo.MasStatusJpaRepository;
import in.iaf.database.awamss.repo.MasSubInvestigationJpaRepository;
import in.iaf.database.awamss.repo.PatientDisabilityJpaRepository;
import in.iaf.database.awamss.repo.PatientImmunizationDetailsJpaRepository;
import in.iaf.database.awamss.repo.PatientJpaRepository;
import in.iaf.database.awamss.repo.Sieze3BDataRepository;
import in.iaf.database.awamss.repo.SysExamJpaRepository;
import in.iaf.database.awamss.repo.UserRolesJpaRepository;
import in.iaf.database.awamss.repo.UsersJpaRepository;
import in.iaf.medicalExam.bo.AppointmentWaitingListBO;
import in.iaf.medicalExam.bo.BulkApproveBo;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Shubham Gupta
 *
 */

@Slf4j
@Service
public class MedicalExamDao implements IMedicalExamDao {

	@PersistenceContext
	@Autowired
	private EntityManager em;
	
	@Autowired
	private PatientJpaRepository patientJpaRepo;

	@Autowired
	private AppointmentRegisterJpaRepository appointmentRegisterJpaRepo;

	@Autowired
	private MasStatusJpaRepository masStatusJpaRepo;

	@Autowired
	private DentalDetailsJpaRepository dentalDetailsJpaRepo;
	
	@Autowired
	private InvestigationSettingJpaRepository investigationSettingJpaRepo;
	
	@Autowired
	private Approver3BSettingJpaRepository approver3BSettingJpaRepo;
	
	@Autowired
	private SysExamJpaRepository sysexamJpaRepo;
	
	@Autowired
	private LifeStyleFactorsJpaRepository lifestylefactorsJpaRepo;
	
	@Autowired
	private EyeEntJpaRepository eyeEntJpaRepo;
	
	@Autowired
	private UserRolesJpaRepository userRolesJpaRepos;
	
	@Autowired
	private PatientImmunizationDetailsJpaRepository patientImmunizationDetailsJpaRepo;
	
	@Autowired
	private UsersJpaRepository usersJpaRepo;
	
	@Autowired
	private PatientDisabilityJpaRepository patientDisabilityJpaRepo;
	
	@Autowired
	private MasSubInvestigationJpaRepository masSubInvestigationJpaRepo;
	
	@Autowired
	private FamilyHistoryJpaRepository familyHistoryJpaRepo;
	
	@Autowired
	private InvestigationHeaderJpaRepository investigationHeaderJpaRepo;
	
	@Autowired
	private InvestigationDetailsJpaRepository investigationDetailsJpaRepo;
	
	@Autowired
	private Sieze3BDataRepository sieze3BDataRepo;
	
	@Autowired
	private ArObservationJpaRepository arObservationJpaRepo;
	
	@Autowired
	private DentalHospitalMappingJpaRepository dentalHospitalMappingJpaRepo;
	
	@Autowired
	private MasHospitalJpaRepository masHospitalJpaRepo;
	
	@Autowired
	private ArObservationTrailJpaRepository arObservationTrailJpaRepo;
	
	@Override
	public List<Patient> getHinDetailsByServiceNo(String serviceNo){
		return patientJpaRepo.findByPatientServiceNoAndStatusAndMasRelationRelationCode(serviceNo,"Y","06");
	}
	
	@Override
	public Patient getPatientDetails(long patientId,long appointmentId) {
		if(appointmentId > 0 ) {
			return appointmentRegisterJpaRepo.findByAppointmentId(appointmentId).getPatient();
		}
		return patientJpaRepo.findByPatientIdAndStatus(patientId, "Y");
	}

	@Override
	public List<AppointmentRegister> pendingAppointment(long patientId, String appointmentType,long occationId) {
		return appointmentRegisterJpaRepo.findByPatientIdAndAppointmentTypeAndOccationId(patientId, appointmentType,occationId);
	}

	@Override
	public Boolean saveAppointment(AppointmentRegister appointmetRegister,long userId, long hospitalId) {
		MasStatus appointmentStatus=null;
		if(appointmetRegister.getIsOpinion())
			appointmentStatus=masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining("Appointment_Register","15");
		else
			appointmentStatus = masStatusJpaRepo.findByStatusAppointmentInitiated();
		
		appointmetRegister.setStatusId(appointmentStatus.getStatusId());
		appointmetRegister.setCreatedBy(userId);
		appointmetRegister.setApprovedBy(userId);
		appointmetRegister.setHospitalId(hospitalId);
		appointmetRegister.setApproveDate(LocalDateTime.now());
		return appointmentRegisterJpaRepo.save(appointmetRegister)!=null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Object> getMEWaitingList(String patientServiceNo,long hospitalId,String sType, long userId){
		List<Object> appointmentWaitingListBO = null;

		log.info("Going to call PROC_GET_MEWAITINGLIST for "+sType+" by Shubham ");
		StoredProcedureQuery storedProcedure = em.createStoredProcedureQuery("PROC_GET_MEWAITINGLIST");
		// set parameters
		storedProcedure.registerStoredProcedureParameter("l_hospitalid", Long.class, ParameterMode.IN);
		storedProcedure.registerStoredProcedureParameter("l_type", String.class, ParameterMode.IN);
		storedProcedure.registerStoredProcedureParameter("l_userid", Long.class, ParameterMode.IN);
		storedProcedure.registerStoredProcedureParameter("CUR1", AppointmentWaitingListBO.class, ParameterMode.REF_CURSOR);
		storedProcedure.setParameter("l_hospitalid", hospitalId);
		storedProcedure.setParameter("l_type", sType.toUpperCase());
		storedProcedure.setParameter("l_userid", userId);
		// execute SP
		storedProcedure.execute();

		appointmentWaitingListBO =  (List<Object>)storedProcedure.getResultList();

		return appointmentWaitingListBO;
	}
	
	@Override
	public HashMap<String, Object> saveInvestigationDetail(InvestigationRaiseDetail investigationDetail,long userId,long hospitalId){
		HashMap<String, Object> returnMap = new HashMap<String, Object>();
		List<String> errorList = new ArrayList<String>();
		Long dentalHospitalId=null;

		List<InvestigationHeader> invHeaderList = new ArrayList<InvestigationHeader>();
		DentalDetails dentalDetails =new DentalDetails();

		AppointmentRegister appointMent = appointmentRegisterJpaRepo.findByAppointmentId(investigationDetail.getAppointmentId());

		if(investigationDetail.isForwardToDentalMO()) {
			MasStatus dentalStatus = masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining("DENTAL_DETAILS", "I");
			try {
				dentalHospitalId=dentalHospitalMappingJpaRepo.findByHospitalId(hospitalId).getDentalHospitalId();
			}catch(NullPointerException e) {
				errorList.add("dental");
				returnMap.put("error", errorList);
				return returnMap;
			}

			dentalDetails.setDentalHospitalId(dentalHospitalId);
			dentalDetails.setAppointmentId(investigationDetail.getAppointmentId());
			dentalDetails.setPatientId(appointMent.getPatientId());
			dentalDetails.setStatusId(dentalStatus.getStatusId());
			dentalDetails.setCreatedBy(userId);
			//dentalDetailsJpaRepo.save(dentalDetails);
		}else {
			MasStatus dentalStatus = masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining("DENTAL_DETAILS", "A");
			dentalDetails.setAppointmentId(investigationDetail.getAppointmentId());
			dentalDetails.setPatientId(appointMent.getPatientId());
			dentalDetails.setStatusId(dentalStatus.getStatusId());
			dentalDetails.setCreatedBy(userId);
			dentalDetails.setLastChgBy(userId);
			//dentalDetailsJpaRepo.save(dentalDetails);
		}
		appointMent.setDentalDetails(dentalDetails);

		List<Long> hisList = investigationDetail.getOnLineInvestigationHis();
		List<Long> mednetList = investigationDetail.getOnLineInvestigationMednet();
		List<Long> offLineList = investigationDetail.getOffLineInvestigation();

		MasStatus invHeaderStatus = masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining("INVESTIGATION_HEADER", "P");
		MasStatus invDetailStatus = masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining("INVESTIGATION_DETAILS", "P");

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
				List<MasSubInvestigation> masSubInvestigation = masSubInvestigationJpaRepo.findByInvestigationIdAndStatus(hisList.get(i),"Y");

				if(masSubInvestigation!=null) {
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
				List<MasSubInvestigation> masSubInvestigation = masSubInvestigationJpaRepo.findByInvestigationIdAndStatus(mednetList.get(i),"Y");

				if(masSubInvestigation!=null) {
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
			MasStatus invHeaderComStatus = masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining("INVESTIGATION_HEADER", "C");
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
				List<MasSubInvestigation> masSubInvestigation = masSubInvestigationJpaRepo.findByInvestigationIdAndStatus(offLineList.get(i),"Y");

				if(masSubInvestigation!=null) {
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

		appointMent.setInvestigationHeader(invHeaderList);

		// update Appointment Register Status
		if(investigationDetail.isForwardToDentalMO() && 
				((hisList !=null && hisList.size() >0) || (mednetList !=null && mednetList.size() >0))) {
			MasStatus appointmentStatus = masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining("Appointment_Register", "ID");
			appointMent.setStatusId(appointmentStatus.getStatusId());
		}else if(investigationDetail.isForwardToDentalMO() && 
				!(hisList !=null && hisList.size() >0) && !(mednetList !=null && mednetList.size() >0) 
				&& offLineList !=null && offLineList.size() >0) {
			MasStatus appointmentStatus = masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining("Appointment_Register", "DP");
			appointMent.setStatusId(appointmentStatus.getStatusId());
		}else if(!investigationDetail.isForwardToDentalMO() && 
				!(hisList !=null && hisList.size() >0 && mednetList !=null && mednetList.size() >0) 
				&& offLineList !=null && offLineList.size() >0) {
			MasStatus appointmentStatus = masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining("Appointment_Register", "3B");
			appointMent.setStatusId(appointmentStatus.getStatusId());
		}else if(!investigationDetail.isForwardToDentalMO() && 
				((hisList !=null && hisList.size() >0) || (mednetList !=null && mednetList.size() >0))) {
			MasStatus appointmentStatus = masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining("Appointment_Register", "IP");
			appointMent.setStatusId(appointmentStatus.getStatusId());
		}
		appointmentRegisterJpaRepo.save(appointMent);
		returnMap.put("success", true);
		return returnMap; 
	}
	
	@Override
	public DentalDetails getDentalDetails(Long dentalId){
		return dentalDetailsJpaRepo.findByDentalId(dentalId);
	}

	@Override
	public Boolean saveDentalDetails(DentalDetails dentalDetails) {
		dentalDetails.setStatusId(masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining("DENTAL_DETAILS", "P").getStatusId());
		return dentalDetailsJpaRepo.saveAndFlush(dentalDetails)!=null;
	}
	
	@Override
	public Boolean approveDentalDetails(DentalDetails dentalDetails) {
		MasStatus dentalStatus = masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining("DENTAL_DETAILS","A");
		dentalDetails.setStatusId(dentalStatus.getStatusId());

		AppointmentRegister appointMent = appointmentRegisterJpaRepo.findByAppointmentId(dentalDetails.getAppointmentId());

		List<String> invHeaderStatus = appointMent.getInvestigationHeader().stream().map(mapper -> mapper.getMasStatus().getStatusCode()).collect(Collectors.toList());

		if(invHeaderStatus.contains("P")) {
			MasStatus appointmentStatus = masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining("Appointment_Register", "IP");
			appointMent.setStatusId(appointmentStatus.getStatusId());
		}
		else if(invHeaderStatus.contains("C")) {
			MasStatus appointmentStatus = masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining("Appointment_Register", "3B");
			appointMent.setStatusId(appointmentStatus.getStatusId());
		}
		appointMent.setDentalDetails(dentalDetails);
		return appointmentRegisterJpaRepo.save(appointMent)!=null;
	}

	@Override
	public AppointmentRegister get3BFormData(long appointMentId,long hospitalId){
		
		/*StoredProcedureQuery proc = em.createNamedStoredProcedureQuery("GET_3B_DATA");
		proc.setParameter("L_AAPID", appointMentId);
		proc.execute();

		Object patient = (Object) proc.getOutputParameterValue("CUR1");
		
		DentalDetails dentalDetails = (DentalDetails) proc.getOutputParameterValue("CUR2");
		InvestigationHeader investigationHeader = (InvestigationHeader) proc.getOutputParameterValue("CUR3");
		SysExam sysExam = (SysExam) proc.getOutputParameterValue("CUR4");
		EyeEnt eyeEnt = (EyeEnt) proc.getOutputParameterValue("CUR5");
		Immunization immunization = (Immunization) proc.getOutputParameterValue("CUR6");
		LifeStyleFactors lifeStyleFactors = (LifeStyleFactors) proc.getOutputParameterValue("CUR7");*/
		
		return appointmentRegisterJpaRepo.findByAppointmentId(appointMentId);
	}

	@Override
	public Boolean saveInvestigatedBy(InvestigationSetting investigationSetting) throws Exception {
		Boolean isSaved = false;
		investigationSettingJpaRepo.save(investigationSetting);
		isSaved = true;
		return isSaved;
	}

	@Override
	public boolean save3BFormData(AppointmentRegister appointmetRegister){
		return appointmentRegisterJpaRepo.saveAndFlush(appointmetRegister) != null;
	}

	@Override
	public Approver3BSetting is3BApprover(long hospitalId) {
		return approver3BSettingJpaRepo.findByHospitalId(hospitalId);
	}

	@Override
	public boolean save3BApprover(boolean is3BApprover, long userId, long hospitalId) throws Exception {
		boolean result = false;
		Approver3BSetting approver3BSetting = approver3BSettingJpaRepo.findByHospitalId(hospitalId);
		if(approver3BSetting==null) {
			approver3BSetting = new Approver3BSetting();
			approver3BSetting.setCreatedBy(userId);
		}else {
			approver3BSetting.setLastChgBy(userId);
		}
		approver3BSetting.set3BApprover(is3BApprover);
		approver3BSetting.setHospitalId(hospitalId);
		approver3BSettingJpaRepo.save(approver3BSetting);
		result = true;

		return result;
	}

	@Override
	public SysExam getsysexam3BFormData(long appointMentId){
		return sysexamJpaRepo.findByAppointmentId(appointMentId);
	}
	
	@Override
	public LifeStyleFactors getlifeStyle3BFormData(long appointMentId){
		return lifestylefactorsJpaRepo.findByAppointmentId(appointMentId);
	}
	
	@Override
	public EyeEnt geteyeEnt3BFormData(long appointMentId){
		return eyeEntJpaRepo.findByAppointmentId(appointMentId);
	}
	
	@Override
	public DentalDetails getdentalDetails3BFormData(long appointMentId){
		return dentalDetailsJpaRepo.findByAppointmentId(appointMentId);
	}
	
	@Override
	public long maxAppointmentId(long patientId) throws Exception{
		return appointmentRegisterJpaRepo.maxAppointmentIdByType(patientId,"ME");
	}
	
	Connection connection = null;
	
	@Override
	public Map<String, Object> getConnection() throws Exception{
		Map<String, Object> map = new HashMap<String, Object>();
		Session session = (Session) em.getDelegate();
		
		session.doWork(new Work() {
			@Override
			public void execute(Connection conn) throws SQLException{
				connection = conn;
			}
		});
		
		map.put("conn", connection);
		return map;
	}
	
	@Override
	public MasStatus getMasStatus(String tableName, String statusCode){
		return masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining(tableName,statusCode);
	}

	@Override
	public List<Users> get3BMEApprovers(long hospitalId, String sType){
		List<Users> userList=new ArrayList<Users>();
		Users user=null;
		List<UserRoles> userRoleList=null;
				
		if(sType.equalsIgnoreCase("CA")){
			userRoleList=userRolesJpaRepos.findByHospitalIdAndStatusAndMasRoleRoleCode(hospitalId,"Y","CMEA");

		}else if(sType.equalsIgnoreCase("AFRO")) {
			userRoleList=userRolesJpaRepos.findByHospitalIdAndStatusAndMasRoleRoleCode(hospitalId,"Y","AMEA");
			
		}else if(sType.equalsIgnoreCase("AHQ")) {
			userRoleList=userRolesJpaRepos.findByHospitalIdAndStatusAndMasRoleRoleCode(hospitalId,"Y","HQMEA");
			
		}else if(sType.equalsIgnoreCase("DO")) {
			userRoleList=userRolesJpaRepos.findByHospitalIdAndStatusAndMasRoleRoleCode(hospitalId,"Y","DO");
			
			if(userRoleList==null || userRoleList.isEmpty())
				userRoleList=userRolesJpaRepos.findByHospitalIdAndStatusAndMasRoleRoleCode(hospitalId,"Y","MO");
		}
		
		for (UserRoles userRoles : userRoleList) {
			user=userRoles.getUsers();
			userList.add(user);
		}
		return userList;
	}

	@Override
	public AppointmentRegister findByAppointmentId(long appointmentId) {
		return appointmentRegisterJpaRepo.findByAppointmentId(appointmentId);
	}

	@Override
	public Long getMaxDentalId(long patientId) throws Exception{
		return dentalDetailsJpaRepo.getMaxDentalId(patientId);
	}
	
	@Override
	public List<PatientImmunizationDetails> getPatientImmunizationDetails(long patientId) throws Exception{
		return patientImmunizationDetailsJpaRepo.findByPatientIdAndStatus(patientId, "Y");
	}

	@Override
	public boolean savePatientImmunization(List<PatientImmunizationDetails> patientImmunizationDetails){
		return patientImmunizationDetailsJpaRepo.saveAll(patientImmunizationDetails)!=null;
	}

	@Override
	public Users getDentalOfficer(Long medicalOfficerId){
		return usersJpaRepo.findByUserId(medicalOfficerId);
	}

	@Override
	public boolean saveBulkApproverAuth(BulkApproveBo bulkApproveBo, long userId, String sType) {
		boolean result=false;
		String sSql="",appointmentIds="";
		int countUpdated =0;
		List<ArObservation> arObservation =null;
		appointmentIds=bulkApproveBo.getAppointmentIds().stream().map(String::valueOf).collect(Collectors.joining(","));

		if(sType.equalsIgnoreCase("CIBULK")) {
			sSql="update appreg_trail set CI_ID="+userId+",CI_APPROVEDATE=sysdate,COMM_APPROVER_ID="+bulkApproveBo.getApproverId()+" "
					+ " where appointment_id in ("+appointmentIds+")";

			log.info("AppReg Sql :: "+sSql);

			countUpdated =em.createNativeQuery(sSql).executeUpdate();
			if(countUpdated>0) {
				countUpdated=0;
				for(Long appointmentId:bulkApproveBo.getAppointmentIds()) {
					arObservation = arObservationJpaRepo.findByAppointmentId(appointmentId);

					Optional<ArObservation> findFirst = arObservation.stream()
							.filter(observation -> observation.getAppointmentId().equals(appointmentId)).findFirst();

					if (findFirst.isPresent()) {
						sSql="update appointment_register set "
								+ "status_id=(select status_id from mas_status where status_code='MEOUCA' and status_table='Appointment_Register') "
								+ "where appointment_id = "+appointmentId;
					}
					else {
						sSql="update appointment_register set "
								+ "status_id=(select status_id from mas_status where status_code='CIMEA' and status_table='Appointment_Register') "
								+ "where appointment_id = "+appointmentId;
					}
					log.info("Appointment Register Sql :: "+sSql);

					countUpdated =em.createNativeQuery(sSql).executeUpdate();
					if(countUpdated>0) {
						result=true;
					}
				}
			}
		}
		return result;
	}

	@Override
	public String getPrevMedCat(long patientId) throws Exception {
		return appointmentRegisterJpaRepo.getPrevMedicalCat(patientId);
	}

	@Override
	public String getPastMedHist(long patientId)  {
		String pastDis=null;
		long maxAppId=0;
		try {
			maxAppId=appointmentRegisterJpaRepo.maxAppointmentIdByType(patientId,"MB");
		}catch(NullPointerException e) {}
		if(maxAppId>0) {
			pastDis=patientDisabilityJpaRepo.findByAppoinmentId(maxAppId).stream().map(map -> map.getUserDefinedIcd())
					.collect(Collectors.joining(",")).toString();
		}
		return pastDis;
	}

	@Override
	public boolean deleteFamilyHistory(List<FamilyHistory> list) {
		ArrayList<Long> addList=new ArrayList<Long>();
		list.forEach(elem ->{
			addList.add(elem.getId());
			});
		 familyHistoryJpaRepo.deleteByIdIn(addList);
		 return true;
	}

	@Override
	public InvestigationHeader findByHeaderId(Long headerId) {
		return investigationHeaderJpaRepo.findByHeaderId(headerId);
	}

	@Override
	public InvestigationDetails findByDetailId(Long detailId) {
		return investigationDetailsJpaRepo.findByDetailId(detailId);
	}
	
	@Override
	public Long getPrevMedicalCatId(Long patientId) {
		return appointmentRegisterJpaRepo.getPrevMedicalCatId(patientId);
	}

	@Override
	public List<Object[]> getSieze3bdataByPatientId(Long PatientId){
		return sieze3BDataRepo.getSieze3bdataByPatientId(PatientId);
	}

	@Override
	public boolean is3BPrint(Long patientId, Long hospitalId, String HospitalType) {
		boolean is3BPrint=false;
		List<Patient> patientList=null;

		if(HospitalType.equalsIgnoreCase("C")) {
			List<Long> hospitals=masHospitalJpaRepo.findByParentIdAndStatus(hospitalId,"Y").stream().map(map-> map.getHospitalId()).collect(Collectors.toList());
			patientList=patientJpaRepo.findByPatientIdAndMasUnitHospitalIdIn(patientId,hospitals);
			
			Optional<Patient> findFirst = patientList.stream()
					.filter(patient -> patient.getPatientId().equals(patientId)).findFirst();

			if (findFirst.isPresent()) {
				is3BPrint= true;
			}
		}
		else if(HospitalType.equalsIgnoreCase("Q") || HospitalType.equalsIgnoreCase("A")) {
			is3BPrint=true;
		}
		else {
			patientList=patientJpaRepo.findByPatientIdAndMasUnitHospitalId(patientId,hospitalId);
			Optional<Patient> findFirst = patientList.stream()
					.filter(patient -> patient.getPatientId().equals(patientId)).findFirst();

			if (findFirst.isPresent()) {
				is3BPrint= true;
			}
		}
		
		return is3BPrint;
	}

	@Override
	public ArObservation findByObservationId(Long observationId) {
		return arObservationJpaRepo.findByObservationId(observationId);
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<Object> getOverDueList(String asOnDate, long hospitalId,String HospitalType) {

		List<Object> overdueListBO = null;

		log.info("Going to call PROC_GET_OVERDUELIST for Medical Exam As on date "+asOnDate+" by Shubham ");
		StoredProcedureQuery storedProcedure = em.createStoredProcedureQuery("PROC_GET_OVERDUELIST");
		// set parameters
		storedProcedure.registerStoredProcedureParameter("l_hospitalid", Long.class, ParameterMode.IN);
		storedProcedure.registerStoredProcedureParameter("l_type", String.class, ParameterMode.IN);
		storedProcedure.registerStoredProcedureParameter("l_hospitalType", String.class, ParameterMode.IN);
		storedProcedure.registerStoredProcedureParameter("l_asondate", String.class, ParameterMode.IN);
		storedProcedure.registerStoredProcedureParameter("CUR", OverdueListBO.class, ParameterMode.REF_CURSOR);
		storedProcedure.setParameter("l_hospitalid", hospitalId);
		storedProcedure.setParameter("l_type", "ME");
		storedProcedure.setParameter("l_hospitalType", HospitalType);
		storedProcedure.setParameter("l_asondate", asOnDate);
		// execute SP
		storedProcedure.execute();

		overdueListBO =  (List<Object>)storedProcedure.getResultList();

		return overdueListBO;
	}

	@Override
	public List<ArObservationTrail> getObservationDetails(Long observationId) {
		return arObservationTrailJpaRepo.findByObservationIdOrderByTrailId(observationId);
	}

	@Override
	public long getSiezeId(Long appointmentId) {
		return sieze3BDataRepo.findByAppointmentId(appointmentId).getSiezeId();
	}

}
