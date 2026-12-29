package in.iaf.medicalExam.controller;

import java.io.File;
import java.sql.Connection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.iaf.common.bo.ObservationBO;
import in.iaf.database.awamss.entity.AppointmentRegister;
import in.iaf.database.awamss.entity.InvestigationRaiseDetail;
import in.iaf.jwt.service.IAuthenticationFacade;
import in.iaf.medicalExam.bo.ApproverUserBO;
import in.iaf.medicalExam.bo.BulkApproveBo;
import in.iaf.medicalExam.bo.DentalDetailsBo;
import in.iaf.medicalExam.bo.Form3BBo;
import in.iaf.medicalExam.bo.InvestigationSettingBO;
import in.iaf.medicalExam.service.IMedicalExamService;
import in.iaf.util.ApiSuccess;
import in.iaf.util.ReportUtil;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Shubham Gupta
 *
 */

@Slf4j
@RestController
@RequestMapping("/medicalExam")
@Tag(name = "medical-exam-controller", description = "Set of endpoints for Creating, Retrieving, Updating and Deleting of Medical Exam.")
@CrossOrigin(origins = "${angular.corss.url}")
public class MedicalExamController {
	
	// add initbinder ... to convert trim input strings
	// remove leading and trailing whitespace
	@InitBinder
	public void initBinder(WebDataBinder dataBinder) {
		StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
		dataBinder.registerCustomEditor(String.class, stringTrimmerEditor);
	}
	
	@Autowired
	private ResourceLoader resourceLoader;

	@Autowired
	private MessageSource messageSource; 
	
	@Autowired
	private IAuthenticationFacade iAuthenticationFacade;
	
	@Autowired
	private IMedicalExamService iMedicalExamService;
	
	@PreAuthorize("hasAnyRole('MA','MO','SMO','AMEA','HMEA','CMEA','AICME','HICME','CICME')")
	@ApiOperation("Returns Hin No Details By Service No of Person in the system.")
	@GetMapping( "/getHinDetailsByServiceNo/{serviceNo}")
	ResponseEntity<?> getHinDetailsByServiceNo(
			@ApiParam("Service No of the person to be obtained. Cannot be empty.")
			@PathVariable("serviceNo") String serviceNo) {
		return ResponseEntity.status(HttpStatus.OK).body(iMedicalExamService.getHinDetailsByServiceNo(serviceNo));
	}
	
	@PreAuthorize("hasRole('MA')")
	@GetMapping( "/getPatientDetails/{patientId}")
	ResponseEntity<?> getPatientDetails(@PathVariable("patientId") long patientId) {
		return ResponseEntity.ok(iMedicalExamService.getPatientDetails(patientId,0));
	}
	
	@PreAuthorize("hasRole('MA')")
	@GetMapping( "/isPendingAppointmentRequest/{patientId}/{appointmentType}/{occationId}")
	ResponseEntity<?> isPendingAppointmentRequest(@PathVariable("patientId") long patientId,
			@PathVariable("appointmentType") String appointmentType,
			@PathVariable("occationId") long occationId) {
		Boolean result=iMedicalExamService.isPendingAppointmentRequest(patientId, appointmentType,occationId);
		return ResponseEntity.ok(result);
	}
	
	@PreAuthorize("hasRole('MA')")
	@PostMapping( "/saveAppointment")
	ResponseEntity<ApiSuccess> saveAppointment(@Valid @RequestBody AppointmentRegister appointmetRegister) {
		boolean result=iMedicalExamService.saveAppointment(appointmetRegister,
				iAuthenticationFacade.getUserId(),iAuthenticationFacade.getHospitalId());
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("18", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
					messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}

	@PreAuthorize("hasRole('MA')")
	@GetMapping( "/getMEWaitingList/{serviceNo}")
	ResponseEntity<?> getMEWaitingList(@PathVariable("serviceNo") String serviceNo) {
		String sType  = "all";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		return ResponseEntity.ok(iMedicalExamService.getMEWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('MA')")
	@GetMapping( "/getPatientDetailsOnAppointment/{appointmentId}")
	ResponseEntity<?> getPatientDetailsOnAppointment(@PathVariable("appointmentId") long appointmentId) {
		return ResponseEntity.ok(iMedicalExamService.getPatientDetails(0,appointmentId));
	}
	
	@PreAuthorize("hasRole('MA')")
	@PostMapping( "/saveRaiseInvestigation")
	ResponseEntity<ApiSuccess> saveRaiseInvestigation(@Valid @RequestBody InvestigationRaiseDetail investigationDetail) {
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		boolean result=  iMedicalExamService.saveInvestigationDetail(investigationDetail,userId,hospitalId);

		if(result)
			return ResponseEntity.ok(new ApiSuccess(true,messageSource.getMessage("19", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
					messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('DA')")
	@GetMapping( "/getDentalWaitingList/{serviceNo}")
	ResponseEntity<?> getDentalWaitingList(@PathVariable("serviceNo") String serviceNo) {
		String sType  = "DA";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		return ResponseEntity.ok(iMedicalExamService.getMEWaitingList(serviceNo,hospitalId,sType,userId));
	}

	@PreAuthorize("hasAnyRole('DA','DO')")
	@GetMapping( "/getDentalDetails/{dentalId}")
	ResponseEntity<?> getDentalDetails(@PathVariable("dentalId") long dentalId) {
		return ResponseEntity.ok(iMedicalExamService.getDentalDetails(dentalId,0,"DO"));
	}
	
	@PreAuthorize("hasRole('DA')")
	@GetMapping( "/getPreviousDentalDetails/{dentalId}/{patientId}")
	ResponseEntity<?> getPreviousDentalDetails(@PathVariable("dentalId") long dentalId,
			@PathVariable("patientId") long patientId) {
		return ResponseEntity.ok(iMedicalExamService.getDentalDetails(dentalId,patientId,"DA"));
	}
	
	@PreAuthorize("hasAnyRole('DA','MA','MO')")
	@GetMapping("/getDentalApprovers")
	ResponseEntity<?> getDentalApprovers() {
		return ResponseEntity.ok(iMedicalExamService.get3BMEApprovers(iAuthenticationFacade.getHospitalId(),"DO"));
	}

	@PreAuthorize("hasRole('DA')")
	@PostMapping( "/saveDentalDetails")
	ResponseEntity<ApiSuccess> saveDentalDetails(@Valid @RequestBody DentalDetailsBo dentalDetailsBo) {
		long userId=iAuthenticationFacade.getUserId();
		Boolean result= iMedicalExamService.saveDentalDetails(dentalDetailsBo,userId);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("22", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('DO')")
	@GetMapping( "/getDentalOfficerWaitingList/{serviceNo}")
	ResponseEntity<?> getDentalOfficerWaitingList(@PathVariable("serviceNo") String serviceNo) {
		String sType  = "DO";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		return ResponseEntity.ok(iMedicalExamService.getMEWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('DO')")
	@PutMapping( "/approveDentalDetails")
	ResponseEntity<ApiSuccess> approveDentalDetails(@Valid @RequestBody DentalDetailsBo dentalDetailsBo) {
		long userId=iAuthenticationFacade.getUserId();
		Boolean result= iMedicalExamService.approveDentalDetails(dentalDetailsBo,userId);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("23", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasAnyRole('MA','MO','SMO','AMEA','HMEA','CMEA','AICME','HICME','CICME')")
	@GetMapping("/get3BFormData/{appointMentId}")
	ResponseEntity<?> get3BFormData(@PathVariable long appointMentId) {
		return ResponseEntity.ok(iMedicalExamService.get3BFormData(appointMentId,iAuthenticationFacade.getHospitalId()));
	}
	
	@PreAuthorize("hasRole('MA')")
	@PostMapping("/save3BFormData")
	ResponseEntity<ApiSuccess> save3BFormData(@Valid @RequestBody Form3BBo Form3BBo) {
		String sType="MA";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		boolean result= iMedicalExamService.save3BFormData(Form3BBo,userId,hospitalId,sType);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('MA')")
	@PostMapping( "/saveInvestigatedBy")
	ResponseEntity<ApiSuccess> saveInvestigatedBy(@Valid @RequestBody InvestigationSettingBO investigationSetting) {
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		Boolean result= iMedicalExamService.saveInvestigatedBy(investigationSetting,userId,hospitalId);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('LA')")
	@GetMapping( "/is3BApprover")
	ResponseEntity<?> is3BApprover() {
		long hospitalId=iAuthenticationFacade.getHospitalId();
		boolean is3BApprover=  iMedicalExamService.is3BApprover(hospitalId);
		return ResponseEntity.ok(is3BApprover);
	}
	
	@PreAuthorize("hasRole('LA')")
	@PutMapping( "/is3BApprover/{is3BApprover}")
	ResponseEntity<ApiSuccess> is3BApprover(@Valid @PathVariable boolean is3BApprover) {
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		boolean result= iMedicalExamService.save3BApprover(is3BApprover,userId,hospitalId);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('MO')")
	@GetMapping("/getMOWaitingList/{serviceNo}")
	ResponseEntity<?> getMOWaitingList(@PathVariable String serviceNo) {
		String sType  = "MO";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalExamService.getMEWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('MO')")
	@PutMapping("/save3BMOFormData")
	ResponseEntity<ApiSuccess> save3BMOFormData(@Valid @RequestBody Form3BBo Form3BBo) {
		String sType="MO";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		boolean result= iMedicalExamService.save3BFormData(Form3BBo,userId,hospitalId,sType);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('SMO')")
	@GetMapping("/getSMOWaitingList/{serviceNo}")
	ResponseEntity<?> getSMOWaitingList(@PathVariable String serviceNo) {
		String sType  = "SMO";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalExamService.getMEWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('SMO')")
	@PutMapping("/save3BSMOFormData")
	ResponseEntity<ApiSuccess> save3BSMOFormData(@Valid @RequestBody Form3BBo Form3BBo) {
		String sType="SMO";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		boolean result= iMedicalExamService.save3BFormData(Form3BBo,userId,hospitalId,sType);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('CICME')")
	@GetMapping("/getCIWaitingList/{serviceNo}")
	ResponseEntity<?> getCIWaitingList(@PathVariable String serviceNo) {
		String sType  = "CIME";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalExamService.getMEWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('CICME')")
	@GetMapping("/getCommandMEApprovers")
	ResponseEntity<?> getCommandMEApprovers() {
		String sType="CA";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		List<ApproverUserBO> approverUserBO= iMedicalExamService.get3BMEApprovers(hospitalId,sType);
		if(approverUserBO!=null) {
			return ResponseEntity.ok(approverUserBO);
		}else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiSuccess(false,messageSource.getMessage("7", null, LocaleContextHolder.getLocale())));
		}
	}
	
	@PreAuthorize("hasRole('CICME')")
	@PutMapping("/save3BCIFormData")
	ResponseEntity<ApiSuccess> save3BCIFormData(@Valid @RequestBody ObservationBO observationBO) {
		String sType="CI";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		boolean result= iMedicalExamService.saveApproverAuth(observationBO,userId,hospitalId,sType);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('CICME')")
	@PutMapping("/save3BBulkICME")
	ResponseEntity<ApiSuccess> save3BBulkICME(@Valid @RequestBody BulkApproveBo bulkApproveBo) {
		String sType="CIBULK";
		long userId=iAuthenticationFacade.getUserId();
		boolean result= iMedicalExamService.saveBulkApproverAuth(bulkApproveBo,userId,sType);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("24", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('CMEA')")
	@GetMapping("/getCommandApproverWaitingList/{serviceNo}")
	ResponseEntity<?> getCommandApproverWaitingList(@PathVariable String serviceNo) {
		String sType  = "CIMEA";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalExamService.getMEWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('CMEA')")
	@PutMapping("/save3BCAFormData")
	ResponseEntity<ApiSuccess> save3BCAFormData(@Valid @RequestBody ObservationBO observationBO) {
		String sType="CA";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		boolean result= iMedicalExamService.saveApproverAuth(observationBO,userId,hospitalId,sType);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('AICME')")
	@GetMapping("/getAFROICWaitingList/{serviceNo}")
	ResponseEntity<?> getAFROICWaitingList(@PathVariable String serviceNo) {
		String sType  = "AFMEI";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalExamService.getMEWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('AICME')")
	@GetMapping("/getAfroMEApprovers")
	ResponseEntity<?> getAfroMEApprovers() {
		String sType="AFRO";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		List<ApproverUserBO> approverUserBO= iMedicalExamService.get3BMEApprovers(hospitalId,sType);
		if(approverUserBO!=null) {
			return ResponseEntity.ok(approverUserBO);
		}else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiSuccess(false,messageSource.getMessage("7", null, LocaleContextHolder.getLocale())));
		}
	}
	
	@PreAuthorize("hasRole('AICME')")
	@PutMapping("/save3BAFROICFormData/{approverId}/{appointmentId}")
	ResponseEntity<ApiSuccess> save3BAFROICFormData(@PathVariable long approverId,@PathVariable long appointmentId) {
		String sType="AFROIC";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		ObservationBO observationBO=new ObservationBO();
		observationBO.setAppointmentId(appointmentId);
		observationBO.setApproverId(approverId);
		boolean result= iMedicalExamService.saveApproverAuth(observationBO,userId,hospitalId,sType);
		//boolean result= iMedicalExamService.saveApproverAuth(approverId,appointmentId,userId,hospitalId,sType);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('AMEA')")
	@GetMapping("/getAFROAPWaitingList/{serviceNo}")
	ResponseEntity<?> getAFROAPWaitingList(@PathVariable String serviceNo) {
		String sType  = "AFMEA";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalExamService.getMEWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('AMEA')")
	@PutMapping("/save3BAFROApproverData/{appointmentId}")
	ResponseEntity<ApiSuccess> save3BAFROApproverData(@PathVariable long appointmentId) {
		String sType="AFROAPP";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		//boolean result= iMedicalExamService.saveApproverAuth(0,appointmentId,userId,hospitalId,sType);
		ObservationBO observationBO=new ObservationBO();
		observationBO.setAppointmentId(appointmentId);
		boolean result= iMedicalExamService.saveApproverAuth(observationBO,userId,hospitalId,sType);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('HICME')")
	@GetMapping("/getAHQICWaitingList/{serviceNo}")
	ResponseEntity<?> getAHQICWaitingList(@PathVariable String serviceNo) {
		String sType  = "HQMEI";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalExamService.getMEWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('HICME')")
	@GetMapping("/getAhqMEApprovers")
	ResponseEntity<?> getAhqMEApprovers() {
		String sType="HQMEA";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		List<ApproverUserBO> approverUserBO= iMedicalExamService.get3BMEApprovers(hospitalId,sType);
		if(approverUserBO!=null) {
			return ResponseEntity.ok(approverUserBO);
		}else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiSuccess(false,messageSource.getMessage("7", null, LocaleContextHolder.getLocale())));
		}
	}
	
	@PreAuthorize("hasRole('HICME')")
	@PutMapping("/save3BAHQICData/{approverId}/{appointmentId}")
	ResponseEntity<ApiSuccess> save3BAHQICData(@PathVariable long approverId,@PathVariable long appointmentId) {
		String sType="AHQIC";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		ObservationBO observationBO=new ObservationBO();
		observationBO.setAppointmentId(appointmentId);
		observationBO.setApproverId(approverId);
		boolean result= iMedicalExamService.saveApproverAuth(observationBO,userId,hospitalId,sType);
		//boolean result= iMedicalExamService.saveApproverAuth(approverId,appointmentId,userId,hospitalId,sType);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('HMEA')")
	@GetMapping("/getAHQAPWaitingList/{serviceNo}")
	ResponseEntity<?> getAHQAPWaitingList(@PathVariable String serviceNo) {
		String sType  = "HQMEA";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalExamService.getMEWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('HMEA')")
	@PutMapping("/save3BAHQApproverData/{appointmentId}")
	ResponseEntity<ApiSuccess> save3BAHQApproverData(@PathVariable long appointmentId) {
		String sType="AHQAPP";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		ObservationBO observationBO=new ObservationBO();
		observationBO.setAppointmentId(appointmentId);
		boolean result= iMedicalExamService.saveApproverAuth(observationBO,userId,hospitalId,sType);
		//boolean result= iMedicalExamService.saveApproverAuth(0,appointmentId,userId,hospitalId,sType);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasAnyRole('HMEA','HICME')")
	@GetMapping( "/getAhqCompletedME")
	ResponseEntity<?> getAhqCompletedME(@RequestParam(required = false) String serviceNo) {
		String sType  = "AHQC";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		return ResponseEntity.ok(iMedicalExamService.getMEWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasAnyRole('AICME','AMEA')")
	@GetMapping( "/getAfroCompletedME")
	ResponseEntity<?> getAfroCompletedME(@RequestParam(required = false) String serviceNo) {
		String sType  = "AFROC";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		return ResponseEntity.ok(iMedicalExamService.getMEWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasAnyRole('MA','MO','SMO','AMEA','HMEA','CMEA','AICME','HICME','CICME')")
	@GetMapping("/sieze3bdataByPatientId/{patientId}")
	public ResponseEntity<?> getSieze3bdataByPatientId(@PathVariable("patientId") Long patientId) {
		return ResponseEntity.ok(iMedicalExamService.getSieze3bdataByPatientId(
				patientId,
				iAuthenticationFacade.getHospitalId(),
				iAuthenticationFacade.getHospitalType().trim()
				));
	}

	@GetMapping( "/ObservationDetails")
	ResponseEntity<?> getObservationDetails(@RequestParam Long observationId) {
		return ResponseEntity.ok(iMedicalExamService.getObservationDetails(observationId));
	}
	
	@PreAuthorize("hasAnyRole('MA','MO','SMO','AMEA','HMEA','CMEA','AICME','HICME','CICME')")
	@GetMapping("/overDueList/{asOnDate}")
	ResponseEntity<?> OverDueList(@Valid  @PathVariable("asOnDate") Date asOnDate) {
		return ResponseEntity.ok(iMedicalExamService.getOverDueList(asOnDate, iAuthenticationFacade.getHospitalId(), iAuthenticationFacade.getHospitalType().trim()));
	}



	/********************************************************************************************************************
													Reporting Code Start
													--------------------
	 ********************************************************************************************************************/

	@PreAuthorize("hasRole('MA')")
	@GetMapping("/getInvestigationSlip/{appointmentId}")
	public void getInvestigationSlip(HttpServletResponse response,@PathVariable long appointmentId) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		Map<String, Object> connMap = iMedicalExamService.getConnection();
		parameters.put("HospitalName", iAuthenticationFacade.getHospitalName());
		parameters.put("AppointmentId", appointmentId);
		Resource resource =resourceLoader.getResource(ResourceLoader.CLASSPATH_URL_PREFIX+"/Images/Indian_Air_Force.png");
		try {
			File file = resource.getFile();
			parameters.put("ImagePath", file.getPath());
			ReportUtil.generateReportInPDF("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInXlsX("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInXls("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInWord("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInXml("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInHtml("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
		}catch (Exception e) {
			log.error("Some Error Occured"+e.getMessage());
		}
	}
	
	@PreAuthorize("hasAnyRole('MA','MO','SMO','AMEA','HMEA','CMEA','AICME','HICME','CICME')")
	@GetMapping("/medicalExam3BRpt/{siezeId}")
	public void medicalExam3BRpt(HttpServletResponse response,@PathVariable Long siezeId) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		Map<String, Object> connMap = iMedicalExamService.getConnection();
		parameters.put("SiezeId", siezeId);
		try {
			Resource resource =resourceLoader.getResource(ResourceLoader.CLASSPATH_URL_PREFIX+"/reports");
			File file = resource.getFile();
			parameters.put("SUBREPORT_DIR", file.getPath());
			
			Resource imgResource =resourceLoader.getResource(ResourceLoader.CLASSPATH_URL_PREFIX+"/Images/Indian_Air_Force.png");
			File imgFile = imgResource.getFile();
			parameters.put("ImagePath", imgFile.getPath());

			ReportUtil.generateReportInPDF("MedicalExam1", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInXlsX("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInXls("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInWord("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInXml("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInHtml("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
		}catch (Exception e) {
			log.error("Some Error Occured"+e.getMessage());
		}
	}
	
	@PreAuthorize("hasAnyRole('MA','MO','SMO','AMEA','HMEA','CMEA','AICME','HICME','CICME')")
	@GetMapping("/medicalExam3BRptOnAppId/{appointmentId}")
	public void medicalExam3BRptOnAppId(HttpServletResponse response,@PathVariable Long appointmentId) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		Map<String, Object> connMap = iMedicalExamService.getConnection();
		long siezeId=iMedicalExamService.getSiezeId(appointmentId);
		parameters.put("SiezeId", siezeId);
		try {
			Resource resource =resourceLoader.getResource(ResourceLoader.CLASSPATH_URL_PREFIX+"/reports");
			File file = resource.getFile();
			parameters.put("SUBREPORT_DIR", file.getPath());
			
			Resource imgResource =resourceLoader.getResource(ResourceLoader.CLASSPATH_URL_PREFIX+"/Images/Indian_Air_Force.png");
			File imgFile = imgResource.getFile();
			parameters.put("ImagePath", imgFile.getPath());

			ReportUtil.generateReportInPDF("MedicalExam1", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInXlsX("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInXls("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInWord("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInXml("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInHtml("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
		}catch (Exception e) {
			log.error("Some Error Occured"+e.getMessage());
		}
	}

}
