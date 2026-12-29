package in.iaf.medicalBoard.dao;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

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
import in.iaf.database.awamss.entity.Users;
import in.iaf.medicalExam.bo.ApproverUserBO;

/**
 * @author Shubham Gupta
 *
 */

@Service
public interface IMedicalBoardDao {

	List<Object> getMBWaitingList(String serviceNo, long hospitalId, String sType, long userId);

	Patient getPatientDetails(long patientId);

	List<InvestigationHeader> getInvestigationDetails(long patientId) ;

	AppointmentRegister findByAppointmentId(Long appointmentId);

	MasStatus getMasStatus(String tableName, String statusCode) ;

	boolean saveAppointment(AppointmentRegister appointmetRegister);

	Long getMaxMBAppointmentId(Long patientId) ;

	List<PatientDisability> getPreviousDisability(Long appointmentId);

	MedicalBoardDetail getMedicalBoardDetail(long maxMBAppointmentId);

	Long getMaxAppointmentId(Long patientId) ;

	SysExam getSysExamDetail(Long maxAppointmentId);

	EyeEnt getEyeEntDetail(Long maxAppointmentId);

	boolean saveCaseSheetData(AppointmentRegister appointmetRegister) throws Exception;

	PatientDisability getPatientDissabliyById(Long id);

	MbTreatAdvice getTreatAdviceById(Long id) throws Exception;

	MbTreatment getTreatmentById(Long id) throws Exception;
	Map<String, Object> getConnection() throws Exception;

	List<ApproverUserBO> getForm15Officer(long hospitalId, String[] sType)throws Exception;

	List<Users> getMBApprover(long hospitalId, String sType) throws Exception;

	boolean saveAppointmentList(List<AppointmentRegister> appointmetRegisterList)throws Exception;

	MedicalBoardDocumentDetail getMBDocument(long appointmentId, long docId);

	boolean saveMBDocument(MedicalBoardDocumentDetail mBDocDetail);

	List<MedicalBoardDocumentDetail> getAllMBDocuments(long appointmentId) throws Exception;
	
	Boolean saveAppointment(AppointmentRegister appointmetRegister, long userId, long hospitalId) throws Exception;

	List<MasSubInvestigation> getSubInvestigation(Long invstigationId) ;

	InvestigationHeader findByHeaderId(Long headerId) throws Exception;

	InvestigationDetails findByDetailId(Long detailId) throws Exception;

	Boolean saveDisabilityData(PatientDisability patientDisability) throws Exception;

	String getPrevMedicalCat(long patientId) ;

	DentalDetails getDentalDetail(long patientId);

	ArObservation findByObservationId(Long observationId);

	List<Object> getOverDueList(String asOnDate, long hospitalId,String HospitalType);

	boolean isPrint(Long patientId, Long hospitalId, String hospitalType);

	List<Object[]> getSiezeForm15Data(Long patientId);


}
