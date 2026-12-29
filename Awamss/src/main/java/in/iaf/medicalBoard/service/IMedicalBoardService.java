package in.iaf.medicalBoard.service;

import java.io.FileNotFoundException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import in.iaf.common.bo.ObservationBO;
import in.iaf.common.bo.OverdueListBO;
import in.iaf.common.bo.SiezeDataBO;
import in.iaf.database.awamss.entity.AppointmentRegister;
import in.iaf.database.awamss.entity.MedicalBoardDocumentDetail;
import in.iaf.database.awamss.entity.PatientDisability;
import in.iaf.medicalBoard.bo.CaseSheetBO;
import in.iaf.medicalBoard.bo.InvestigationDetailsBO;
import in.iaf.medicalBoard.bo.MBFileMetaData;
import in.iaf.medicalBoard.bo.MedicalBoardBO;
import in.iaf.medicalExam.bo.AppointmentWaitingListBO;
import in.iaf.medicalExam.bo.ApproverUserBO;
import in.iaf.medicalExam.bo.BulkApproveBo;

/**
 * @author Shubham Gupta
 *
 */

@Service
public interface IMedicalBoardService {

	List<AppointmentWaitingListBO> getMBWaitingList(String serviceNo, long hospitalId, String sType, long userId);

	InvestigationDetailsBO getInvestigationDetails(long patientId);

	boolean saveInvestigationDetails(InvestigationDetailsBO investigationDetailsBO, long userId);

	CaseSheetBO getCaseSheetData( long appointmentId);

	boolean saveCaseSheetData(CaseSheetBO caseSheetBo, long userId, long hospitalId);
	
	Map<String, Object> getConnection();
    MedicalBoardBO getMedicalBoardDetails(long appointmentId, List<String> roles);

	boolean saveMedicalBoardData(MedicalBoardBO medicalBoardBO, long userId, long hospitalId, String actionStr);

	List<ApproverUserBO> getForm15Officer(long hospitalId, String[] sType);

	List<ApproverUserBO> getMBApprover(long hospitalId, String sType);

	boolean bulkUpdateForm15(long userId, long hospitalId, String actionStr,BulkApproveBo bulkApproveBo);
	boolean peruseForm15( long appointmentId, long userId, long hospitalId, String actionStr);

	boolean uploadMBDocument(MultipartFile file, long docId, long appointmentId, long userId) ;

	MBFileMetaData downloadMBDocument(String fileName) throws FileNotFoundException;

	List<MedicalBoardDocumentDetail> getAllMBDocuments(long appointmentId);

	boolean saveAppointment(AppointmentRegister appointmetRegister, long userId, long hospitalId);

	PatientDisability getDisabilityData( long disabilityId);

	boolean saveDisabilityData( PatientDisability patientDisability, long userId);

	boolean saveApproverAuth(ObservationBO observationBO, long userId, long hospitalId, String sType);

	List<OverdueListBO> getOverDueList(Date asOnDate, long hospitalId,String HospitalType);

	List<SiezeDataBO> getSiezeForm15Data(Long patientId, Long hospitalId, String trim);
	
}
