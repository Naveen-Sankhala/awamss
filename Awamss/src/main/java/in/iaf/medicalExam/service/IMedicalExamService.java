package in.iaf.medicalExam.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import in.iaf.common.bo.ObservationBO;
import in.iaf.common.bo.OverdueListBO;
import in.iaf.common.bo.PatientBo;
import in.iaf.common.bo.SiezeDataBO;
import in.iaf.database.awamss.entity.AppointmentRegister;
import in.iaf.database.awamss.entity.ArObservationTrail;
import in.iaf.database.awamss.entity.InvestigationRaiseDetail;
import in.iaf.medicalExam.bo.AppointmentWaitingListBO;
import in.iaf.medicalExam.bo.ApproverUserBO;
import in.iaf.medicalExam.bo.BulkApproveBo;
import in.iaf.medicalExam.bo.DentalDetailsBo;
import in.iaf.medicalExam.bo.Form3BBo;
import in.iaf.medicalExam.bo.HinNoDetailsBo;
import in.iaf.medicalExam.bo.InvestigationSettingBO;

/**
 * @author Shubham Gupta
 *
 */

@Service
public interface IMedicalExamService {

	List<HinNoDetailsBo> getHinDetailsByServiceNo(String serviceNo);
	PatientBo getPatientDetails(long patientId,long appointmentId);
	Boolean isPendingAppointmentRequest(long patientId,String appointmentType,long occationId);
	Boolean saveAppointment(AppointmentRegister appointmetRegister, long userId, long hospitalId);
	
	List<AppointmentWaitingListBO> getMEWaitingList(String serviceNo,long hospitalId,String sType, long userId);
	
	boolean saveInvestigationDetail(InvestigationRaiseDetail investigationDetail, long userId,long hospitalId);
	
	DentalDetailsBo getDentalDetails(long dentalId,long patientId,String sType);
	Boolean saveDentalDetails(DentalDetailsBo dentalBo,long userId);
	
	Boolean approveDentalDetails(DentalDetailsBo dentalDetailsBo,long userId);
	
	Form3BBo get3BFormData(long appointMentId,long hospitalId);
	boolean save3BFormData(Form3BBo form3bBo, long userId, long hospitalId, String sType);
	
	Boolean saveInvestigatedBy(InvestigationSettingBO investigationSetting, long userId, long hospitalId);
	
	boolean is3BApprover(long hospitalId);
	boolean save3BApprover(boolean is3BApprover, long userId, long hospitalId);
	Map<String, Object> getConnection();
	List<ApproverUserBO> get3BMEApprovers(long hospitalId, String sType);
	boolean saveApproverAuth(ObservationBO observationBO, long userId, long hospitalId, String sType);
	boolean saveBulkApproverAuth(BulkApproveBo bulkApproveBo, long userId, String sType);
	List<SiezeDataBO> getSieze3bdataByPatientId(Long patientId, Long hospitalId,String HospitalType);
	List<ArObservationTrail> getObservationDetails(Long observationId);
	List<OverdueListBO> getOverDueList(Date asOnDate, long hospitalId,String HospitalType);
	long getSiezeId(Long appointmentId);
	
}
