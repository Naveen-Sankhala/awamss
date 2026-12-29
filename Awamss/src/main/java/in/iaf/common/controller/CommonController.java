package in.iaf.common.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.iaf.common.service.ICommonService;
import in.iaf.jwt.service.IAuthenticationFacade;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * @author Shubham Gupta
 *
 */

@RestController
@RequestMapping("/utility")
@CrossOrigin(origins = "${angular.corss.url}")
@Tag(name = "common-controller", description = "Set of Get endpoint's for Retrieving of Common Task.")
public class CommonController {
	
	@InitBinder
	public void initBinder(WebDataBinder dataBinder) {
		StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
		dataBinder.registerCustomEditor(String.class, stringTrimmerEditor);
	}
	
	@Autowired
	private IAuthenticationFacade iAuthenticationFacade;
	
	@Autowired
	private ICommonService iCommonService;

	@PreAuthorize("hasRole('MA')")
	@GetMapping(value = "/getAllOccation/{type}")
	ResponseEntity<?>getAllOccation(@PathVariable("type") String sType) {
			return ResponseEntity.ok(iCommonService.getAllOccation(sType));
	}

	@GetMapping(value = "/getAllRank")
	ResponseEntity<?> getAllRank() {
		return ResponseEntity.ok(iCommonService.getAllRank());
	}
	
	@GetMapping(value = "/getAllRelation")
	ResponseEntity<?> getAllRelation() {
		return ResponseEntity.ok(iCommonService.getAllRelation());
	}
	
	@PreAuthorize("hasAnyRole('MA','LA')")
	@GetMapping(value = "/getInvestigationList")
	ResponseEntity<?> getInvestigationList() {
		return ResponseEntity.ok(iCommonService.getInvestigationList());
	}
	
	@GetMapping(value = "/getImmunization")
	ResponseEntity<?> getImmunization(
			@RequestParam(required = false) String title,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "100") int size
			) {
		return ResponseEntity.ok(iCommonService.getImmunization(title,page,size));
	}
	
	@PreAuthorize("hasAnyRole('LA','SA','DLA')")
	@GetMapping(value = "/getRoles")
	ResponseEntity<?> getRoles(
			@RequestParam(required = false) String title,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "100") int size
			) {
		String hospitalType=iAuthenticationFacade.getHospitalType().trim();
		return ResponseEntity.ok(iCommonService.getRoles(hospitalType,title,page,size));
	}
	
	@PreAuthorize("hasRole('SA')")
	@GetMapping(value = "/getParentMenus")
	ResponseEntity<?> getParentMenus(
			@RequestParam(required = false) String title,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "100") int size
			) {
		return ResponseEntity.ok(iCommonService.getParentMenus(title,page,size));
	}
	
	@PreAuthorize("hasRole('SA')")
	@GetMapping(value = "/getAllMenus")
	ResponseEntity<?> getAllMenus() {
		return ResponseEntity.ok(iCommonService.getAllMenus());
	}
	
	@PreAuthorize("hasAnyRole('MA','MOMB1','MOMB2','POMB','CICMB','CMBAA','AFICMB','AFMBAA','HQICMB','HQMBAA')")
	@GetMapping(value = "/getICD")
	ResponseEntity<?> getICD(
			@RequestParam(required = false) String title,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "15000") int size,
			@RequestParam(required = false) List<Long> ids
			) {
		return ResponseEntity.ok(iCommonService.getICD(title,page,size,ids));
	}
	
	@GetMapping(value = "/getCategory")
	ResponseEntity<?> getCategory(
			@RequestParam(required = false) String title,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "100") int size
			) {
		return ResponseEntity.ok(iCommonService.getCategory(title,page,size));
	}
	
	@PreAuthorize("hasAnyRole('MA','MO','SMO','MOMB1','MOMB2','POMB','CICMB','CMBAA','AFICMB','AFMBAA','HQICMB','HQMBAA')")
	@GetMapping(value = "/getFrequency")
	ResponseEntity<?> getFrequency(
			@RequestParam(required = false) String title,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "100") int size
			) {
		return ResponseEntity.ok(iCommonService.getFrequency(title,page,size));
	}
	
	@PreAuthorize("hasAnyRole('MA','MO','SMO','MOMB1','MOMB2','POMB','CICMB','CMBAA','AFICMB','AFMBAA','HQICMB','HQMBAA')")
	@GetMapping(value = "/getMasStoreItems")
	ResponseEntity<?> getMasStoreItems(
			@RequestParam(required = false) String title,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "105715") int size,
			@RequestParam(required = false) List<Long> ids
			) {
		return ResponseEntity.ok(iCommonService.getMasStoreItems(title,page,size,ids));
	}
	
	@PreAuthorize("hasAnyRole('MA','MOMB1','MOMB2','POMB','CICMB','CMBAA','AFICMB','AFMBAA','HQICMB','HQMBAA')")
	@GetMapping(value = "/getMasRestrictions")
	ResponseEntity<?> getMasRestrictions(
			@RequestParam(required = false) String title,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "100") int size
			) {
		return ResponseEntity.ok(iCommonService.getMasRestrictions(title,page,size));
	}
	
	@PreAuthorize("hasAnyRole('MA','MOMB1','MOMB2','POMB')")
	@GetMapping(value = "/getMasDocuments")
	ResponseEntity<?> getMasDocuments(
			@RequestParam(required = false) String title,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "100") int size
			) {
		return ResponseEntity.ok(iCommonService.getMasDocuments(title,page,size));
	}
	
	@PreAuthorize("hasAnyRole('MA','MO','SMO')")
	@GetMapping(value = "/getIdealWeight")
	ResponseEntity<?>getIdealWeight(
			@Valid @RequestParam int Age,
			@Valid @RequestParam int Height,
			@Valid @RequestParam int Weight) {
		return ResponseEntity.ok(iCommonService.getIdealWeight(Age,Height,Weight));
	}
	
	@PreAuthorize("hasAnyRole('MA','LA')")
	@GetMapping(value = "/getInvTemplate")
	ResponseEntity<?> getInvTemplate() {
		return ResponseEntity.ok(iCommonService.getInvestigationTemplate(iAuthenticationFacade.getHospitalId()));
	}
	
	@PreAuthorize("hasAnyRole('MA','LA')")
	@GetMapping(value = "/getInvTemplateDetail/{templateId}")
	ResponseEntity<?> getInvTemplateDetail(@PathVariable("templateId") long headerId) {
		return ResponseEntity.ok(iCommonService.getInvTemplateDetail(headerId));
	}
	
	@GetMapping("/MasFamilyHistory")
	ResponseEntity<?> getMasFamilyHistory() {
		return ResponseEntity.ok(iCommonService.getMasFamilyHistory());
	}
	
	@PreAuthorize("hasAnyRole('MA','SA')")
	@GetMapping("/masHospitals")
	ResponseEntity<?> getmasHospitals(
			@RequestParam(required = false,defaultValue = "All") String type) {
		return ResponseEntity.ok(iCommonService.getMasHospitals(type));
	}
	
	@PreAuthorize("hasAnyRole('MA')")
	@GetMapping("/masUnit")
	ResponseEntity<?> getmasUnits() {
		return ResponseEntity.ok(iCommonService.getmasUnits());
	}
	
	@PreAuthorize("hasAnyRole('MA')")
	@GetMapping("/masServiceType")
	ResponseEntity<?> getmasServiceType() {
		return ResponseEntity.ok(iCommonService.getmasServiceType());
	}
	
	@PreAuthorize("hasAnyRole('MA')")
	@GetMapping("/masService")
	ResponseEntity<?> getmasService() {
		return ResponseEntity.ok(iCommonService.getmasService());
	}
	
	@PreAuthorize("hasAnyRole('MA')")
	@GetMapping("/masBranchTrade")
	ResponseEntity<?> getmasBranchTrade() {
		return ResponseEntity.ok(iCommonService.getmasBranchTrade());
	}
	
	@PreAuthorize("hasAnyRole('MA')")
	@GetMapping("/masBloodGroup")
	ResponseEntity<?> getmasBloodGroup() {
		return ResponseEntity.ok(iCommonService.getmasBloodGroup());
	}
	
	@PreAuthorize("hasAnyRole('MA')")
	@GetMapping("/serviceMasRank/{serviceId}")
	ResponseEntity<?> getServiceMasRank(@Valid @PathVariable("serviceId") Long serviceId) {
		return ResponseEntity.ok(iCommonService.getServiceMasRank(serviceId));
	}
	
	@PreAuthorize("hasAnyRole('MA')")
	@GetMapping("/masUnitOfMeasurment")
	ResponseEntity<?> getMasUnitOfMeasurment() {
		return ResponseEntity.ok(iCommonService.getMasUom());
	}
}
