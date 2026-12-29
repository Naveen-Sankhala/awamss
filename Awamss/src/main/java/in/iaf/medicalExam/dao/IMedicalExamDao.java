package in.iaf.medicalExam.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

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
import in.iaf.database.awamss.entity.Patient;
import in.iaf.database.awamss.entity.PatientImmunizationDetails;
import in.iaf.database.awamss.entity.SysExam;
import in.iaf.database.awamss.entity.Users;
import in.iaf.medicalExam.bo.BulkApproveBo;

/**
 * @author Shubham Gupta
 *
 */

@Service
public interface IMedicalExamDao {

	Patient getPatientDetails(long patientId,long appointmentId);
	Boolean saveAppointment(AppointmentRegister appointmetRegister, long userId, long hospitalId);
	List<Object> getMEWaitingList(String serviceNo,long hospitalId,String sType, long userId);
	HashMap<String, Object> saveInvestigationDetail(InvestigationRaiseDetail investigationDetail,long userId,long hospitalId);
	DentalDetails getDentalDetails(Long dentalDetailsId);
	Boolean saveDentalDetails(DentalDetails dentalDetails);
	AppointmentRegister get3BFormData(long appointMentId,long hospitalId);
	Boolean saveInvestigatedBy(InvestigationSetting investigationSetting) throws Exception;
	Boolean approveDentalDetails(DentalDetails dentalDetails);
	List<Patient> getHinDetailsByServiceNo(String serviceNo);	
	List<AppointmentRegister> pendingAppointment(long patientId,String appointmentType,long occationId);
	boolean save3BFormData(AppointmentRegister appointmetRegister);
	
	Approver3BSetting is3BApprover(long hospitalId);
	boolean save3BApprover(boolean is3BApprover, long userId, long hospitalId) throws Exception;
	
	SysExam getsysexam3BFormData(long maxAppointmentId);
	LifeStyleFactors getlifeStyle3BFormData(long maxAppointmentId);
	EyeEnt geteyeEnt3BFormData(long maxAppointmentId);
	DentalDetails getdentalDetails3BFormData(long maxAppointmentId);
	long maxAppointmentId(long patientId) throws Exception;
	Map<String, Object> getConnection() throws Exception;
	MasStatus getMasStatus(String tableName, String statusCode);
	List<Users> get3BMEApprovers(long hospitalId, String Stype);
	AppointmentRegister findByAppointmentId(long appointmentId);
	Long getMaxDentalId(long patientId) throws Exception;
	List<PatientImmunizationDetails> getPatientImmunizationDetails(long patientId) throws Exception;
	boolean savePatientImmunization(List<PatientImmunizationDetails> patientImmunizationDetails);
	Users getDentalOfficer(Long long1);
	boolean saveBulkApproverAuth(BulkApproveBo bulkApproveBo, long userId, String sType);
	String getPrevMedCat(long patientId) throws Exception;
	String getPastMedHist(long patientId) ;
	boolean deleteFamilyHistory(List<FamilyHistory> list);
	InvestigationHeader findByHeaderId(Long headerId);
	InvestigationDetails findByDetailId(Long detailId);
	Long getPrevMedicalCatId(Long patientId);
	List<Object[]> getSieze3bdataByPatientId(Long PatientId);
	boolean is3BPrint(Long patientId, Long hospitalId, String HospitalType);
	ArObservation findByObservationId(Long observationId);
	List<Object> getOverDueList(String asOnDate, long hospitalId,String HospitalType);
	List<ArObservationTrail> getObservationDetails(Long observationId);
	long getSiezeId(Long appointmentId);
}
