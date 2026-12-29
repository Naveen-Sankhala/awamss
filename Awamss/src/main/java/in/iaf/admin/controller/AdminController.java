package in.iaf.admin.controller;

import java.util.ArrayList;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.iaf.admin.bo.IafAcPatientRegisterBo;
import in.iaf.admin.bo.InvTempBo;
import in.iaf.admin.bo.PatientRegistrationBo;
import in.iaf.admin.bo.UserBO;
import in.iaf.admin.service.IAdminService;
import in.iaf.jwt.resource.MenuBo;
import in.iaf.jwt.service.IAuthenticationFacade;
import in.iaf.util.ApiSuccess;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * @author Shubham Gupta
 *
 */

@RestController
@RequestMapping("/Admin")
@CrossOrigin(origins = "${angular.corss.url}")
@Tag(name = "admin-controller", description = "Set of endpoints for Creating, Retrieving, Updating and Deleting of Admin Related Task.")
public class AdminController {
	
	@InitBinder
	public void initBinder(WebDataBinder dataBinder) {
		StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
		dataBinder.registerCustomEditor(String.class, stringTrimmerEditor);
	}
	
	@Autowired
	private MessageSource messageSource; 
	
	@Autowired
	private IAdminService iAdminService;
	
	@Autowired
	private IAuthenticationFacade iAuthenticationFacade;

	@PreAuthorize("hasRole('SA')")
	@PostMapping( "/createMenu")
	ResponseEntity<ApiSuccess> createMenu(@Valid @RequestBody MenuBo menuBo) {
		long userId=iAuthenticationFacade.getUserId();
		
		boolean result= iAdminService.createMenu(menuBo,userId);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('SA')")
	@DeleteMapping( "/deleteMenu/{menuId}")
	ResponseEntity<ApiSuccess> deleteMenu(@Valid @PathVariable("menuId") Long menuId) {
		boolean result= iAdminService.deleteMenu(menuId);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("4", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('LA')")
	@PostMapping( "/createInvTemplate")
	@ApiOperation(value = "Create New Investigation Template", notes = "Create New Investigate Template")
	ResponseEntity<ApiSuccess> createInvTemplate(@Valid @RequestBody InvTempBo invTempBo) {
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		
		boolean result= iAdminService.createInvTemplate(invTempBo,userId,hospitalId);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('LA')")
	@PutMapping( "/updateInvTemplate")
	@ApiOperation(value = "Update Investigation Template", notes = "Update Investigation Template")
	ResponseEntity<ApiSuccess> updateInvTemplate(
			@Valid @RequestParam Long headerId,
			@Valid @RequestParam ArrayList<Long> investigationIds) {
		long userId=iAuthenticationFacade.getUserId();
		
		boolean result= iAdminService.updateInvTemplate(headerId,investigationIds,userId);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("15", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('LA')")
	@DeleteMapping( "/deleteInvTemplate/{headerId}")
	@ApiOperation(value = "Delete Investigation Template", notes = "Delete Investigation Template")
	ResponseEntity<ApiSuccess> deleteInvTemplate(@Valid @PathVariable("headerId") Long headerId) {
		boolean result= iAdminService.deleteInvTemplate(headerId);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("4", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasAnyRole('LA','SA','DLA')")
	@GetMapping("isUserCurrentlyWorking/{loginName}")
	ResponseEntity<?> isUserCurrentlyWorking(@Valid@PathVariable("loginName") String loginName) {
		return ResponseEntity.ok(iAdminService.isUserCurrentlyWorking(loginName));
	}
	
	@PreAuthorize("hasAnyRole('LA','SA','DLA')")
	@GetMapping("/getUsersDetail/{loginName}")
	ResponseEntity<?> getUsersDetail(@Valid@PathVariable("loginName") String loginName) {
		return ResponseEntity.ok(iAdminService.getUsersDetail(loginName,iAuthenticationFacade.getHospitalId(),
				iAuthenticationFacade.getHospitalType().trim()));
	}
	
	@PreAuthorize("hasAnyRole('LA','SA','DLA')")
	@PostMapping("/createUser")
	ResponseEntity<ApiSuccess> createUser(@Valid @RequestBody UserBO userBO) {
		boolean result= iAdminService.createNewUser(userBO,iAuthenticationFacade.getUserId(),iAuthenticationFacade.getHospitalId(),
				iAuthenticationFacade.getHospitalType().trim());
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
					messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasAnyRole('LA','SA','DLA')")
	@PutMapping("/User")
	ResponseEntity<ApiSuccess> updateUser(@Valid @RequestBody UserBO userBO) {
		boolean result= iAdminService.updateUser(userBO,iAuthenticationFacade.getUserId(),iAuthenticationFacade.getHospitalId(),
				iAuthenticationFacade.getHospitalType().trim());
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
					messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('LA')")
	@GetMapping("/mappedUnits")
	ResponseEntity<?> getMappedUnits() {
		return ResponseEntity.ok(iAdminService.getMappedUnits(iAuthenticationFacade.getHospitalId()));
	}
	
	@PreAuthorize("hasRole('LA')")
	@PutMapping("/unitsMapping")
	ResponseEntity<ApiSuccess> unitsMapping(@Valid @RequestBody ArrayList<Long> unitIds) {
		long hospitalId=iAuthenticationFacade.getHospitalId();
		boolean result= iAdminService.unitsMapping(unitIds,hospitalId);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("16", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('LA')")
	@PutMapping("/dentalHospitalMapping/{dentalHospitalId}")
	ResponseEntity<ApiSuccess> dentalHospitalMapping(@Valid @PathVariable Long dentalHospitalId) {
		long userId=iAuthenticationFacade.getUserId();
		long hospitalId=iAuthenticationFacade.getHospitalId();
		boolean result= iAdminService.dentalHospitalMapping(dentalHospitalId,hospitalId,userId);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("17", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('LA')")
	@GetMapping("/mappedDentalHospital")
	ResponseEntity<?> getMappedDentalHospital() {
		return ResponseEntity.ok(iAdminService.getMappedDentalHospital(iAuthenticationFacade.getHospitalId()));
	}
	
	@PreAuthorize("hasRole('MA')")
	@GetMapping("/getPatientHinNo/{serviceStatusId}/{serviceId}/{serviceNo}")
	ResponseEntity<?> getPatientHinNoDetails(@Valid @PathVariable("serviceStatusId") Long serviceStatusId,
			@PathVariable("serviceId") Long serviceId,@PathVariable("serviceNo") String serviceNo) {
		return ResponseEntity.ok(iAdminService.getPatientHinNoDetails(serviceStatusId,serviceId,serviceNo));
	}
	
	@PreAuthorize("hasRole('MA')")
	@PutMapping("patientIAFACInfo")
	ResponseEntity<?> updatePatientIAFACInfo(@RequestBody IafAcPatientRegisterBo iafAcPatientRegisterBo) {
		return ResponseEntity.ok(iAdminService.updatePatientIAFACInfo(iafAcPatientRegisterBo));
	}
	
	@PreAuthorize("hasRole('MA')")
	@GetMapping("/getPatientDeatilByPtId/{patientId}")
	ResponseEntity<?> getPatientDeatilByPatientId(@Valid @PathVariable("patientId") Long patientId) {
		return ResponseEntity.ok(iAdminService.getPatientDeatilByPatientId(patientId));
	}
	
	@PreAuthorize("hasRole('MA')")
	@PostMapping("/patientRegistration")
	ResponseEntity<ApiSuccess> patientRegistration(@Valid @RequestBody PatientRegistrationBo patientRegBo) {
		boolean result= iAdminService.patientRegistration(patientRegBo,iAuthenticationFacade.getUserId(),iAuthenticationFacade.getHospitalId());
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
					messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@PreAuthorize("hasRole('SA')")
	@GetMapping("/loginDetails/{serviceNo}")
	ResponseEntity<?> getLoginDetails(@Valid @PathVariable("serviceNo") String serviceNo) {
		return ResponseEntity.ok(iAdminService.getLoginDetails(serviceNo));
	}

	
}
