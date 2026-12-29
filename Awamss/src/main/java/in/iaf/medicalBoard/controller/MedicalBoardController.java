package in.iaf.medicalBoard.controller;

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
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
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
import org.springframework.web.multipart.MultipartFile;

import in.iaf.common.bo.ObservationBO;
import in.iaf.database.awamss.entity.AppointmentRegister;
import in.iaf.database.awamss.entity.MedicalBoardDocumentDetail;
import in.iaf.database.awamss.entity.PatientDisability;
import in.iaf.jwt.service.IAuthenticationFacade;
import in.iaf.medicalBoard.bo.CaseSheetBO;
import in.iaf.medicalBoard.bo.InvestigationDetailsBO;
import in.iaf.medicalBoard.bo.MBFileMetaData;
import in.iaf.medicalBoard.bo.MedicalBoardBO;
import in.iaf.medicalBoard.service.IMedicalBoardService;
import in.iaf.medicalExam.bo.ApproverUserBO;
import in.iaf.medicalExam.bo.BulkApproveBo;
import in.iaf.util.ApiSuccess;
import in.iaf.util.AwamssUtil;
import in.iaf.util.ReportUtil;
import in.iaf.util.imageValidation.FileValidationException;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Shubham Gupta
 *
 */

@RestController
@RequestMapping("/medicalBoard")
@CrossOrigin(origins = "${angular.corss.url}")
@Slf4j
@Tag(name = "medical-board-controller", description = "Set of endpoints for Creating, Retrieving, Updating and Deleting of Medical Board.")
public class MedicalBoardController {
	
	@InitBinder
	public void initBinder(WebDataBinder dataBinder) {
		StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
		dataBinder.registerCustomEditor(String.class, stringTrimmerEditor);
	}

	@Autowired
	private MessageSource messageSource; 
	
	@Autowired
	private ResourceLoader resourceLoader;

	@Autowired
	private IAuthenticationFacade iAuthenticationFacade;

	@Autowired
	private IMedicalBoardService iMedicalBoardService;
	
	@PreAuthorize("hasRole('MA')")
	@GetMapping("/getMBWaitingList")
	ResponseEntity<?> getMBWaitingList(@RequestParam(required = false) String serviceNo) {
		String sType  = "all";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		return ResponseEntity.ok(iMedicalBoardService.getMBWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('MA')")
	@GetMapping("/getInvestigationDetails/{appointmentId}/{patientId}")
	ResponseEntity<?> getInvestigationDetails(@PathVariable("appointmentId") long appointmentId,@PathVariable("patientId") long patientId) {
		return ResponseEntity.ok(iMedicalBoardService.getInvestigationDetails(patientId));
	}
	
	@PreAuthorize("hasRole('MA')")
	@PostMapping("/saveInvestigationDetails")
	ResponseEntity<ApiSuccess> saveInvestigationDetails(@Valid @RequestBody() InvestigationDetailsBO investigationDetailsBO) {
		long userId=iAuthenticationFacade.getUserId();
		boolean result= iMedicalBoardService.saveInvestigationDetails(investigationDetailsBO,userId);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('MA')")
	@GetMapping("/getCaseSheetData/{appointmentId}")
	ResponseEntity<?> getCaseSheetData(@Valid @PathVariable("appointmentId") long appointmentId) {
		return ResponseEntity.ok(iMedicalBoardService.getCaseSheetData(appointmentId));
	}
	
	@GetMapping("/disabilityData/{disabilityId}")
	ResponseEntity<?> getDisabilityData(@Valid @PathVariable("disabilityId") long disabilityId) {
		return ResponseEntity.ok(iMedicalBoardService.getDisabilityData(disabilityId));
	}
	
	@PostMapping("/disabilityData")
	ResponseEntity<ApiSuccess> disabilityData(@Valid @RequestBody() PatientDisability patientDisability) {
		long userId=iAuthenticationFacade.getUserId();
		boolean result= iMedicalBoardService.saveDisabilityData(patientDisability,userId);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('MA')")
	@PostMapping("/saveCaseSheetData")
	ResponseEntity<ApiSuccess> saveCaseSheetData(@Valid @RequestBody() CaseSheetBO caseSheetBo) {
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		boolean result= iMedicalBoardService.saveCaseSheetData(caseSheetBo,userId,hospitalId);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasAnyRole('MA','MOMB1','MOMB2','POMB','CICMB','CMBAA','AFICMB','AFMBAA','HQICMB','HQMBAA')")
	@GetMapping("/getMedicalBoardDetails/{appointmentId}")
	ResponseEntity<?> getMedicalBoardDetails(@PathVariable("appointmentId") long appointmentId) {
		List<String> roles = iAuthenticationFacade.getUserRoles();
		return ResponseEntity.ok(iMedicalBoardService.getMedicalBoardDetails(appointmentId, roles));
	}
	
	@PreAuthorize("hasRole('MA')")
	@PostMapping("/uploadMBDocument")
	public ResponseEntity<ApiSuccess> uploadMBDocument(
			@Valid @RequestParam("file") MultipartFile file,
			@Valid @RequestParam(required = true) long docId,
			@Valid @RequestParam(required = true) long appointmentId) {

		long userId=iAuthenticationFacade.getUserId();
		boolean result=false,isSafe=false;
		try {
			isSafe=new AwamssUtil().validateFile(file);
		}catch (Exception e) {
			isSafe=false;
			throw new FileValidationException(e.getMessage());
		}
		if(isSafe) {
			result=iMedicalBoardService.uploadMBDocument(file,docId,appointmentId,userId);
			if(result)
				return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("3", null, 
						LocaleContextHolder.getLocale())));
			else
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(result,
						messageSource.getMessage("2", null, 
								LocaleContextHolder.getLocale())));
		}else {
			throw new FileValidationException(messageSource.getMessage("27", null, LocaleContextHolder.getLocale()));
		}
		/*URI uri=ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/getAllMBDocuments/{appointmentId}").buildAndExpand(appointmentId).toUri();
		//return ResponseEntity.created(uri).build();

		data.setUrl((uri.toString()).replaceAll("/uploadMBDocument", ""));
		return ResponseEntity.status(HttpStatus.OK).body(data);*/
	}
	
	@PreAuthorize("hasAnyRole('MA','MOMB1','MOMB2','POMB','CICMB','CMBAA','AFICMB','AFMBAA','HQICMB','HQMBAA')")
	@GetMapping("/downloadMBDocument/{fileName:.+}")
	public ResponseEntity < Resource > downloadMBDocument(@PathVariable String fileName) throws Exception {
		MBFileMetaData fileData = iMedicalBoardService.downloadMBDocument(fileName);
		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION,
						"attachment; filename=\"" + fileName + "\"")
				.contentType(MediaType.parseMediaType(fileData.getMime()))
				.body(fileData.getResource());
	}
	
	@PreAuthorize("hasAnyRole('MA','MO','MOMB1','MOMB2','POMB','CICMB','CMBAA','AFICMB','AFMBAA','HQICMB','HQMBAA')")
	@GetMapping("/getAllMBDocuments/{appointmentId}")
	public ResponseEntity<?> getAllMBDocuments(@Valid @PathVariable long appointmentId) throws Exception {
		List<MedicalBoardDocumentDetail> mBDocDetail = iMedicalBoardService.getAllMBDocuments(appointmentId);
		if(mBDocDetail!=null) {
			return ResponseEntity.ok(mBDocDetail);
		}else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiSuccess(false,messageSource.getMessage("7", null, LocaleContextHolder.getLocale())));
		}
	}

	@PreAuthorize("hasRole('MA')")
	@PostMapping("/saveMedicalBoardData")	
	ResponseEntity<ApiSuccess> saveMedicalBoardData(@Valid @RequestBody() MedicalBoardBO medicalBoardBO){
    String actionStr="MA";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		String[] sData=medicalBoardBO.getMedicalOfficerId().split("#");
		boolean result= iMedicalBoardService.saveMedicalBoardData(medicalBoardBO,userId,hospitalId, actionStr);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,String.format(messageSource.getMessage("31", null, LocaleContextHolder.getLocale()), sData[1])));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('MOMB1')")
	@PostMapping("/saveMedicalBoardDataMO1")	
	ResponseEntity<ApiSuccess> saveMedicalBoardDataMO1(@Valid @RequestBody() MedicalBoardBO medicalBoardBO){
    String actionStr="MO1";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		String[] sData=medicalBoardBO.getMedicalOfficerId().split("#");
		boolean result= iMedicalBoardService.saveMedicalBoardData(medicalBoardBO,userId,hospitalId, actionStr);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,String.format(messageSource.getMessage("31", null, LocaleContextHolder.getLocale()), sData[1])));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('MOMB2')")
	@PostMapping("/saveMedicalBoardDataMO2")	
	ResponseEntity<ApiSuccess> saveMedicalBoardDataMO2(@Valid @RequestBody() MedicalBoardBO medicalBoardBO){
    String actionStr="MO2";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		String[] sData=medicalBoardBO.getMedicalOfficerId().split("#");
		boolean result= iMedicalBoardService.saveMedicalBoardData(medicalBoardBO,userId,hospitalId, actionStr);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,String.format(messageSource.getMessage("31", null, LocaleContextHolder.getLocale()), sData[1])));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('MA')")
	@GetMapping("/getForm15Officer")
	ResponseEntity<?> getForm15Officer() {
		String[] sType= {"MOMB1","MOMB2","POMB"};
		long hospitalId=iAuthenticationFacade.getHospitalId();
		List<ApproverUserBO> approverUserBO= iMedicalBoardService.getForm15Officer(hospitalId,sType);
		if(approverUserBO!=null) {
			return ResponseEntity.ok(approverUserBO);
		}else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiSuccess(false,messageSource.getMessage("7", null, LocaleContextHolder.getLocale())));
		}
	}
	
	@PreAuthorize("hasRole('MOMB1')")
	@GetMapping("/getMedicalBoardOfficer2")
	ResponseEntity<?> getMedicalBoardOfficer2() {
		String[] sType= {"MOMB2","POMB"};
		long hospitalId=iAuthenticationFacade.getHospitalId();
		List<ApproverUserBO> approverUserBO= iMedicalBoardService.getForm15Officer(hospitalId,sType);
		if(approverUserBO!=null) {
			return ResponseEntity.ok(approverUserBO);
		}else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiSuccess(false,messageSource.getMessage("7", null, LocaleContextHolder.getLocale())));
		}
	}
	
	@PreAuthorize("hasRole('MOMB2')")
	@GetMapping("/getPresidingOfficer")
	ResponseEntity<?> getPresidingOfficer() {
		String[] sType= {"POMB"};
		long hospitalId=iAuthenticationFacade.getHospitalId();
		List<ApproverUserBO> approverUserBO= iMedicalBoardService.getForm15Officer(hospitalId,sType);
		if(approverUserBO!=null) {
			return ResponseEntity.ok(approverUserBO);
		}else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiSuccess(false,messageSource.getMessage("7", null, LocaleContextHolder.getLocale())));
		}
	}
	
	@PreAuthorize("hasRole('MOMB1')")
	@GetMapping("/getMOMB1WaitingList")
	ResponseEntity<?> getMOMB1WaitingList(@RequestParam(required = false) String serviceNo) {
		String sType  = "MOMB1";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalBoardService.getMBWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('MOMB2')")
	@GetMapping("/getMOMB2WaitingList")
	ResponseEntity<?> getMOMB2WaitingList(@RequestParam(required = false) String serviceNo) {
		String sType  = "MOMB2";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalBoardService.getMBWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('POMB')")
	@GetMapping("/getPOMBWaitingList")
	ResponseEntity<?> getPOMBWaitingList(@RequestParam(required = false) String serviceNo) {
		String sType  = "POMB";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalBoardService.getMBWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('POMB')")
	@PostMapping("/savePOMBForm15")
	ResponseEntity<ApiSuccess> savePOMBForm15(@Valid @RequestBody() MedicalBoardBO medicalBoardBO) {
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		String actionStr="POMB";
		boolean result= iMedicalBoardService.saveMedicalBoardData(medicalBoardBO, userId, hospitalId,actionStr);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('CICMB')")
	@GetMapping("/getCICMBWaitingList")
	ResponseEntity<?> getCICMBWaitingList(@RequestParam(required = false) String serviceNo) {
		if(serviceNo==null)
			serviceNo="all";
		String sType  = "ICMB";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalBoardService.getMBWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('CICMB')")
	@GetMapping("/getMBCommondApprover")
	ResponseEntity<?> getMBCommondApprover() {
		String sType="CA";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		List<ApproverUserBO> approverUserBO= iMedicalBoardService.getMBApprover(hospitalId,sType);
		if(approverUserBO!=null) {
			return ResponseEntity.ok(approverUserBO);
		}else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiSuccess(false,messageSource.getMessage("7", null, LocaleContextHolder.getLocale())));
		}
	}
	
	@PreAuthorize("hasRole('CICMB')")
	@PutMapping("/saveCommondIcForm15")
	ResponseEntity<ApiSuccess> saveCommondIcForm15(@Valid @RequestBody ObservationBO observationBO) {
		String sType="CICMB";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		boolean result= iMedicalBoardService.saveApproverAuth(observationBO,userId,hospitalId,sType);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('CICMB')")
	@PostMapping("/saveBulkCIcForm15")
	ResponseEntity<ApiSuccess> bulkUpdateForm15(@Valid @RequestBody BulkApproveBo  bulkApproveBo) {
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		//List<Integer> appointmentId =appoinmetIdList.stream().map(Integer::parseInt).collect(Collectors.toList());
		String actionStr="CICMB";
		boolean result= iMedicalBoardService.bulkUpdateForm15(userId, hospitalId,actionStr,bulkApproveBo);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('CMBAA')")
	@GetMapping("/getComApproveWaitingList")
	ResponseEntity<?> getComApproveWaitingList(@RequestParam(required = false) String serviceNo) {
		if(serviceNo==null)
			serviceNo="all";
		String sType  = "ICMBA";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalBoardService.getMBWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('CMBAA')")
	@PutMapping("/saveCommandApproveForm15")
	ResponseEntity<ApiSuccess> saveCommandApproveForm15(@Valid @RequestBody ObservationBO observationBO) {
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		String actionStr="CMBAA";
		boolean result=iMedicalBoardService.saveApproverAuth(observationBO, userId, hospitalId, actionStr);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("32", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('AFICMB')")
	@GetMapping("/getAFROICWaitingList")
	ResponseEntity<?> getAFROICWaitingList(@RequestParam(required = false) String serviceNo) {
		if(serviceNo==null)
			serviceNo="all";
		String sType  = "AFICMB";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalBoardService.getMBWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('AFICMB')")
	@GetMapping("/getMBAFROApprover")
	ResponseEntity<?> getMBAFROApprover() {
		String sType="AFRO";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		List<ApproverUserBO> approverUserBO= iMedicalBoardService.getMBApprover(hospitalId,sType);
		if(approverUserBO!=null) {
			return ResponseEntity.ok(approverUserBO);
		}else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiSuccess(false,messageSource.getMessage("7", null, LocaleContextHolder.getLocale())));
		}
	}
	
	@PreAuthorize("hasRole('AFICMB')")
	@PutMapping("/saveAFROICForm15}")
	ResponseEntity<ApiSuccess> saveAFROICForm15(@Valid @RequestBody ObservationBO observationBO) {
		String sType="AFICMB";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		boolean result= iMedicalBoardService.saveApproverAuth(observationBO,userId,hospitalId,sType);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('AFICMB')")
	@PostMapping("/saveBulkAFROICForm15")
	ResponseEntity<ApiSuccess> saveBulkAFROICForm15(@Valid @RequestBody BulkApproveBo  bulkApproveBo) {
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		String actionStr="AFICMB";
		boolean result= iMedicalBoardService.bulkUpdateForm15(userId, hospitalId,actionStr,bulkApproveBo);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('AFMBAA')")
	@GetMapping("/getAFROApproveWaitingList")
	ResponseEntity<?> getAFROApproveWaitingList(@RequestParam(required = false) String serviceNo) {
		String sType  = "AFMBAA";
		if(serviceNo==null)
			serviceNo="all";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalBoardService.getMBWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('HQICMB')")
	@GetMapping("/getAHQICWaitingList")
	ResponseEntity<?> getAHQICWaitingList(@RequestParam(required = false) String serviceNo) {
		String sType  = "HQMBI";
		if(serviceNo==null)
			serviceNo="all";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalBoardService.getMBWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('HQICMB')")
	@GetMapping("/getMBAHQApprover")
	ResponseEntity<?> getMBAHQApprover() {
		String sType="AHQ";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		List<ApproverUserBO> approverUserBO= iMedicalBoardService.getMBApprover(hospitalId,sType);
		if(approverUserBO!=null) {
			return ResponseEntity.ok(approverUserBO);
		}else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiSuccess(false,messageSource.getMessage("7", null, LocaleContextHolder.getLocale())));
		}
	}
	
	@PreAuthorize("hasRole('HQICMB')")
	@PutMapping("/saveAHQICForm15")
	ResponseEntity<ApiSuccess> saveAHQICForm15(@Valid @RequestBody ObservationBO observationBO) {
		String sType="HQICMB";
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		boolean result= iMedicalBoardService.saveApproverAuth(observationBO,userId,hospitalId,sType);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('HQICMB')")
	@PostMapping("/saveBulkAHQICForm15")
	ResponseEntity<ApiSuccess> saveBulkAHQICForm15(@Valid @RequestBody BulkApproveBo  bulkApproveBo) {
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		String actionStr="HQICMB";
		boolean result= iMedicalBoardService.bulkUpdateForm15(userId, hospitalId,actionStr,bulkApproveBo);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('HQMBAA')")
	@GetMapping("/getAHQApproveWaitingList")
	ResponseEntity<?> getAHQApproveWaitingList(@RequestParam(required = false) String serviceNo) {
		String sType  = "HQMBA";
		if(serviceNo==null)
			serviceNo="all";
		long hospitalId=iAuthenticationFacade.getHospitalId();
		long userId=iAuthenticationFacade.getUserId();
		return ResponseEntity.ok(iMedicalBoardService.getMBWaitingList(serviceNo,hospitalId,sType,userId));
	}
	
	@PreAuthorize("hasRole('HQMBAA')")
	@PutMapping("/peruseForm15AHQ")
	ResponseEntity<ApiSuccess> peruseForm15AHQ(@Valid @RequestParam long appointmentId) {
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		String actionStr="AHQ";
		boolean result= iMedicalBoardService.peruseForm15(appointmentId, userId, hospitalId,actionStr);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('AFMBAA')")
	@PutMapping("/peruseForm15AFRO")
	ResponseEntity<ApiSuccess> peruseForm15AFRO(@Valid @RequestParam long appointmentId) {
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		String actionStr="AFRO";
		boolean result= iMedicalBoardService.peruseForm15(appointmentId, userId, hospitalId,actionStr);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('MA')")
	@PostMapping("/saveAppointment")
	ResponseEntity<ApiSuccess> saveAppointment(@Valid @RequestBody AppointmentRegister appointmetRegister) {
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		boolean result=iMedicalBoardService.saveAppointment(appointmetRegister,userId,hospitalId);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasAnyRole('MA','MOMB1','MOMB2','POMB','CICMB','CMBAA','AFICMB','AFMBAA','HQICMB','HQMBAA')")
	@GetMapping("/overDueList/{asOnDate}")
	ResponseEntity<?> OverDueList(@Valid  @PathVariable("asOnDate") Date asOnDate) {
		return ResponseEntity.ok(iMedicalBoardService.getOverDueList(asOnDate, iAuthenticationFacade.getHospitalId(), iAuthenticationFacade.getHospitalType().trim()));
	}
	
	@PreAuthorize("hasAnyRole('MA','MOMB1','MOMB2','POMB','CICMB','CMBAA','AFICMB','AFMBAA','HQICMB','HQMBAA')")
	@GetMapping("/siezeForm15Data/{patientId}")
	public ResponseEntity<?> getSiezeForm15Data(@PathVariable("patientId") Long patientId) {
		return ResponseEntity.ok(iMedicalBoardService.getSiezeForm15Data(
				patientId,
				iAuthenticationFacade.getHospitalId(),
				iAuthenticationFacade.getHospitalType().trim()
				));
	}
	
	
	
	
	
	
/********************************************************************************************************************
											Reporting Code Start
											--------------------
********************************************************************************************************************/
	
	
	@PreAuthorize("hasRole('MA')")
	@GetMapping("/getCaseSheet/{appointmentId}")
	public void getCaseSheet(HttpServletResponse response,@PathVariable Long appointmentId) {

		Map<String, Object> parameters = new HashMap<String, Object>();
		Map<String, Object> connMap = iMedicalBoardService.getConnection();
		parameters.put("HospitalName", iAuthenticationFacade.getHospitalName());
		parameters.put("AppointmentId", appointmentId);

		log.info("Going To Generate Case Sheet Report...");
		Resource resource =resourceLoader.getResource(ResourceLoader.CLASSPATH_URL_PREFIX+"/Images/Indian_Air_Force.png");
		try {
			File file = resource.getFile();
			parameters.put("ImagePath", file.getPath());

			ReportUtil.generateReportInPDF("Medical_CaseSheet", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInXlsX("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInXls("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInWord("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInXml("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
			//ReportUtil.generateReportInHtml("InvestigationSlip", parameters, (Connection) connMap.get("conn"), response);
		}catch (Exception e) {
			log.error("Some Error Occured"+e.getMessage());
		}
	}
	
	@PreAuthorize("hasAnyRole('AFICMB','CMBAA','CICMB','MA','AFMBAA','MOMB1','POMB','MOMB2','HQICMB','HQMBAA')")
	@GetMapping("/print15/{siezeId}")
	public void print15(HttpServletResponse response,@PathVariable Long siezeId) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		Map<String, Object> connMap = iMedicalBoardService.getConnection();
		parameters.put("SiezeId", siezeId);
		try {
			Resource resource =resourceLoader.getResource(ResourceLoader.CLASSPATH_URL_PREFIX+"/reports");
			File file = resource.getFile();
			parameters.put("SUBREPORT_DIR", file.getPath());
			
			Resource imgResource =resourceLoader.getResource(ResourceLoader.CLASSPATH_URL_PREFIX+"/Images/Indian_Air_Force.png");
			File imgFile = imgResource.getFile();
			parameters.put("ImagePath", imgFile.getPath());

			ReportUtil.generateReportInPDF("MedicalBoard1", parameters, (Connection) connMap.get("conn"), response);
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
