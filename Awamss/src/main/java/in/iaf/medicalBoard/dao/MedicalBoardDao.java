package in.iaf.medicalBoard.dao;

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
import in.iaf.database.awamss.entity.ArObservation;
import in.iaf.database.awamss.entity.DentalDetails;
import in.iaf.database.awamss.entity.EyeEnt;
import in.iaf.database.awamss.entity.InvestigationDetails;
import in.iaf.database.awamss.entity.InvestigationHeader;
import in.iaf.database.awamss.entity.MasStatus;
import in.iaf.database.awamss.entity.MasSubInvestigation;
import in.iaf.database.awamss.entity.MbTreatAdvice;
import in.iaf.database.awamss.entity.MbTreatment;
import in.iaf.database.awamss.entity.MedicalBoardDetail;
import in.iaf.database.awamss.entity.MedicalBoardDocumentDetail;
import in.iaf.database.awamss.entity.Patient;
import in.iaf.database.awamss.entity.PatientDisability;
import in.iaf.database.awamss.entity.SysExam;
import in.iaf.database.awamss.entity.UserRoles;
import in.iaf.database.awamss.entity.Users;
import in.iaf.database.awamss.repo.AppointmentRegisterJpaRepository;
import in.iaf.database.awamss.repo.ArObservationJpaRepository;
import in.iaf.database.awamss.repo.DentalDetailsJpaRepository;
import in.iaf.database.awamss.repo.EyeEntJpaRepository;
import in.iaf.database.awamss.repo.InvestigationDetailsJpaRepository;
import in.iaf.database.awamss.repo.InvestigationHeaderJpaRepository;
import in.iaf.database.awamss.repo.MBDocDetailJpaRepository;
import in.iaf.database.awamss.repo.MasHospitalJpaRepository;
import in.iaf.database.awamss.repo.MasStatusJpaRepository;
import in.iaf.database.awamss.repo.MasSubInvestigationJpaRepository;
import in.iaf.database.awamss.repo.MbTreatAdviceJpaRepository;
import in.iaf.database.awamss.repo.MbTreatmentJpaRepository;
import in.iaf.database.awamss.repo.MedicalBoardDetailJpaRepository;
import in.iaf.database.awamss.repo.PatientDisabilityJpaRepository;
import in.iaf.database.awamss.repo.PatientJpaRepository;
import in.iaf.database.awamss.repo.SiezeMbDataJpaRepository;
import in.iaf.database.awamss.repo.SysExamJpaRepository;
import in.iaf.database.awamss.repo.UserRolesJpaRepository;
import in.iaf.medicalExam.bo.AppointmentWaitingListBO;
import in.iaf.medicalExam.bo.ApproverUserBO;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Shubham Gupta
 *
 */

@Slf4j
@Service
public class MedicalBoardDao implements IMedicalBoardDao {

	@PersistenceContext
	@Autowired
	private EntityManager em;
	
	@Autowired
	private AppointmentRegisterJpaRepository appointmentRegisterJpaRepo;
	
	@Autowired
	private PatientJpaRepository patientJpaRepo;
	
	@Autowired
	private MasStatusJpaRepository masStatusJpaRepo;
	
	@Autowired
	private PatientDisabilityJpaRepository patientDisabilityJpaRepo;
	
	@Autowired
	private MedicalBoardDetailJpaRepository medicalBoardDetailJpaRepo;
	
	@Autowired
	private SysExamJpaRepository sysExamJpaRepo;
	
	@Autowired
	private EyeEntJpaRepository eyeEntJpaRepo;
	
	@Autowired
	private MbTreatAdviceJpaRepository mbTreatAdviceJpaRepo;
	
	@Autowired
	private MbTreatmentJpaRepository mbTreatmentJpaRepo;
	
	@Autowired
	private UserRolesJpaRepository userRolesJpaRepos;
	
	@Autowired
	private MBDocDetailJpaRepository mBDocDetailJpaRepo;
	
	@Autowired
	private MasSubInvestigationJpaRepository masSubInvestigationJpaRepo;
	
	@Autowired
	private InvestigationHeaderJpaRepository investigationHeaderJpaRepo;
	
	@Autowired
	private InvestigationDetailsJpaRepository investigationDetailsJpaRepo;
	
	@Autowired
	private DentalDetailsJpaRepository dentalDetailsJpaRepo;
	
	@Autowired
	private ArObservationJpaRepository arObservationJpaRepo;
	
	@Autowired
	private MasHospitalJpaRepository masHospitalJpaRepo;
	
	@Autowired
	private SiezeMbDataJpaRepository siezeMbDataJpaRepo;
	
	@SuppressWarnings("unchecked")
	@Override
	public List<Object> getMBWaitingList(String serviceNo, long hospitalId, String sType, long userId) {
		List<Object> appointmentWaitingListBO = null;

		log.info("Going to call PROC_GET_MBWAITINGLIST for "+sType+" by Shubham ");
		StoredProcedureQuery storedProcedure = em.createStoredProcedureQuery("PROC_GET_MBWAITINGLIST");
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
	public Patient getPatientDetails(long patientId) {
		return patientJpaRepo.findByPatientIdAndStatus(patientId, "Y");
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<InvestigationHeader> getInvestigationDetails(long patientId) {
		
		StoredProcedureQuery proc = em.createNamedStoredProcedureQuery("PROC_GET_LATEST_INV_DETAILS");
		proc.setParameter("V_PATIENT_ID", patientId);
		proc.execute();

		List<InvestigationHeader> investigationHeaderList =  (List<InvestigationHeader>)proc.getResultList();
		return investigationHeaderList;
	}
	
	@Override
	public AppointmentRegister findByAppointmentId(Long appointmentId) {
		return appointmentRegisterJpaRepo.findByAppointmentId(appointmentId);
	}
	
	@Override
	public MasStatus getMasStatus(String tableName, String statusCode) {
		MasStatus status= masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining(tableName,statusCode);
		return status;
	}
	
	@Override
	public boolean saveAppointment(AppointmentRegister appointmetRegister) {
		return appointmentRegisterJpaRepo.saveAndFlush(appointmetRegister) != null;
	}

	@Override
	public Long getMaxMBAppointmentId(Long patientId) {
		return appointmentRegisterJpaRepo.maxAppointmentIdByType(patientId, "MB");
	}

	@Override
	public List<PatientDisability> getPreviousDisability(Long appointmentId) {
		return patientDisabilityJpaRepo.findByAppoinmentIdAndStatus(appointmentId,"Y");
	}

	@Override
	public MedicalBoardDetail getMedicalBoardDetail(long maxMBAppointmentId) {
		return medicalBoardDetailJpaRepo.findByAppointmentId(maxMBAppointmentId);
	}

	@Override
	public Long getMaxAppointmentId(Long patientId) {
		return appointmentRegisterJpaRepo.maxAppointmentId(patientId);
	}

	@Override
	public SysExam getSysExamDetail(Long maxAppointmentId) {
		return sysExamJpaRepo.findByAppointmentId(maxAppointmentId);
	}

	@Override
	public EyeEnt getEyeEntDetail(Long maxAppointmentId) {
		return eyeEntJpaRepo.findByAppointmentId(maxAppointmentId);
	}

	@Override
	public boolean saveCaseSheetData(AppointmentRegister appointmetRegister) {
		return appointmentRegisterJpaRepo.saveAndFlush(appointmetRegister) != null;
	}

	@Override
	public PatientDisability getPatientDissabliyById(Long id) {
		return patientDisabilityJpaRepo.findByDisabilityIdAndStatus(id, "Y");
	}

	@Override
	public MbTreatAdvice getTreatAdviceById(Long id) {
	       return mbTreatAdviceJpaRepo.findById(id).get();
	}

	@Override
	public MbTreatment getTreatmentById(Long id) {
		return mbTreatmentJpaRepo.findById(id).get();
	}

	Connection connection = null;

	//@Override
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
	public List<ApproverUserBO> getForm15Officer(long hospitalId, String[] sType) throws Exception {
		ApproverUserBO approverUserBO=null;
		List<UserRoles> userRoleList=null;
		List<ApproverUserBO> approverUserBOList=new ArrayList<ApproverUserBO>();

		userRoleList=userRolesJpaRepos.findByHospitalIdAndStatusAndMasRoleRoleCodeIn(hospitalId,"Y",sType);

		for (UserRoles userRoles : userRoleList) {
			approverUserBO=new ApproverUserBO(userRoles.getUsers().getUserId()+"#"+userRoles.getMasRole().getRoleCode(),
					userRoles.getUsers().getLoginName()+ "["+userRoles.getMasRole().getRoleName()+" ("+userRoles.getMasRole().getRoleCode()+")]");
			approverUserBOList.add(approverUserBO);
		}
		return approverUserBOList;
	}

	public List<Users> getMBApprover(long hospitalId, String sType) throws Exception{
		List<Users> userList=new ArrayList<Users>();
		Users user=null;
		List<UserRoles> userRoleList=null;
				
		if(sType.equalsIgnoreCase("CA")){
			userRoleList=userRolesJpaRepos.findByHospitalIdAndStatusAndMasRoleRoleCode(hospitalId,"Y","CMBAA");

		}else if(sType.equalsIgnoreCase("AFRO")) {
			userRoleList=userRolesJpaRepos.findByHospitalIdAndStatusAndMasRoleRoleCode(hospitalId,"Y","AFMBAA");
			
		}else if(sType.equalsIgnoreCase("AHQ")) {
			userRoleList=userRolesJpaRepos.findByHospitalIdAndStatusAndMasRoleRoleCode(hospitalId,"Y","HQMBAA");
			
		}
		
		
		for (UserRoles userRoles : userRoleList) {
			user=userRoles.getUsers();
			userList.add(user);
		}
		return userList;
	}

	@Override
	public boolean saveAppointmentList(List<AppointmentRegister> appointmetRegisterList) throws Exception {
		return appointmentRegisterJpaRepo.saveAll(appointmetRegisterList) != null;
	}

	@Override
	public MedicalBoardDocumentDetail getMBDocument(long appointmentId, long docId) {
		return mBDocDetailJpaRepo.findByAppointmentIdAndDocId(appointmentId,docId);
	}

	@Override
	public boolean saveMBDocument(MedicalBoardDocumentDetail mBDocDetail) {
		return mBDocDetailJpaRepo.save(mBDocDetail) != null;
	}

	@Override
	public List<MedicalBoardDocumentDetail> getAllMBDocuments(long appointmentId) throws Exception {
		return mBDocDetailJpaRepo.findByAppointmentId(appointmentId);
	}

	@Override
	public Boolean saveAppointment(AppointmentRegister appointmetRegister, long userId, long hospitalId)
			throws Exception {
		MasStatus appointmentStatus = null;
		Boolean isSaved = false;
		if (appointmetRegister.getIsOpinion())
			appointmentStatus = masStatusJpaRepo.findByStatusTableContainingAndStatusCodeContaining("Appointment_Register", "15");
		else
			appointmentStatus = masStatusJpaRepo.findByStatusAppointmentInitiated();

		appointmetRegister.setStatusId(appointmentStatus.getStatusId());
		appointmetRegister.setCreatedBy(userId);
		appointmetRegister.setApprovedBy(userId);
		appointmetRegister.setHospitalId(hospitalId);
		appointmetRegister.setApproveDate(LocalDateTime.now());
		appointmentRegisterJpaRepo.save(appointmetRegister);
		isSaved = true;
		return isSaved;
	}

	@Override
	public List<MasSubInvestigation> getSubInvestigation(Long invstigationId) {
		return masSubInvestigationJpaRepo.findByInvestigationIdAndStatus(invstigationId,"Y");
	}

	@Override
	public InvestigationHeader findByHeaderId(Long headerId) throws Exception {
		return investigationHeaderJpaRepo.findByHeaderId(headerId);
	}

	@Override
	public InvestigationDetails findByDetailId(Long detailId) throws Exception {
		return investigationDetailsJpaRepo.findByDetailId(detailId);
	}

	@Override
	public Boolean saveDisabilityData(PatientDisability patientDisability) throws Exception {
		return patientDisabilityJpaRepo.save(patientDisability)!= null;
	}

	@Override
	public String getPrevMedicalCat(long patientId) {
		return appointmentRegisterJpaRepo.getPrevMedicalCat(patientId);
	}

	@Override
	public DentalDetails getDentalDetail(long patientId) {
		return dentalDetailsJpaRepo.findFirstByPatientIdAndMasStatusStatusCodeOrderByDentalIdDesc(patientId,"A");
	}
	
	@Override
	public ArObservation findByObservationId(Long observationId) {
		return arObservationJpaRepo.findByObservationId(observationId);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Object> getOverDueList(String asOnDate, long hospitalId,String HospitalType) {

		List<Object> overdueListBO = null;

		log.info("Going to call PROC_GET_OVERDUELIST for Medical Board As on date "+asOnDate+" by Shubham ");
		StoredProcedureQuery storedProcedure = em.createStoredProcedureQuery("PROC_GET_OVERDUELIST");
		// set parameters
		storedProcedure.registerStoredProcedureParameter("l_hospitalid", Long.class, ParameterMode.IN);
		storedProcedure.registerStoredProcedureParameter("l_type", String.class, ParameterMode.IN);
		storedProcedure.registerStoredProcedureParameter("l_hospitalType", String.class, ParameterMode.IN);
		storedProcedure.registerStoredProcedureParameter("l_asondate", String.class, ParameterMode.IN);
		storedProcedure.registerStoredProcedureParameter("CUR", OverdueListBO.class, ParameterMode.REF_CURSOR);
		storedProcedure.setParameter("l_hospitalid", hospitalId);
		storedProcedure.setParameter("l_type", "MB");
		storedProcedure.setParameter("l_hospitalType", HospitalType);
		storedProcedure.setParameter("l_asondate", asOnDate);
		// execute SP
		storedProcedure.execute();

		overdueListBO =  (List<Object>)storedProcedure.getResultList();

		return overdueListBO;
	}
	
	@Override
	public boolean isPrint(Long patientId, Long hospitalId, String HospitalType) {
		boolean isPrint=false;
		List<Patient> patientList=null;

		if(HospitalType.equalsIgnoreCase("C")) {
			List<Long> hospitals=masHospitalJpaRepo.findByParentIdAndStatus(hospitalId,"Y").stream().map(map-> map.getHospitalId()).collect(Collectors.toList());
			patientList=patientJpaRepo.findByPatientIdAndMasUnitHospitalIdIn(patientId,hospitals);

			Optional<Patient> findFirst = patientList.stream()
					.filter(patient -> patient.getPatientId().equals(patientId)).findFirst();

			if (findFirst.isPresent()) {
				isPrint= true;
			}
		}
		else if(HospitalType.equalsIgnoreCase("Q") || HospitalType.equalsIgnoreCase("A")) {
			isPrint=true;
		}
		else {
			patientList=patientJpaRepo.findByPatientIdAndMasUnitHospitalId(patientId,hospitalId);
			Optional<Patient> findFirst = patientList.stream()
					.filter(patient -> patient.getPatientId().equals(patientId)).findFirst();

			if (findFirst.isPresent()) {
				isPrint= true;
			}
		}

		return isPrint;
	}
	
	@Override
	public List<Object[]> getSiezeForm15Data(Long PatientId){
		return siezeMbDataJpaRepo.getSiezeForm15dDataByPatientId(PatientId);
	}

}
