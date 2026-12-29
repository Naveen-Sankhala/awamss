package in.iaf.sharedAPI.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.iaf.sharedAPI.service.ISharedService;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * @author Shubham Gupta
 *
 */

@RestController
@RequestMapping("/share")
@CrossOrigin(origins = "${angular.corss.url}")
@Tag(name = "shared-controller", description = "Open Get endpoint's that is working without tokens.")
public class SharedController {
	
	@InitBinder
	public void initBinder(WebDataBinder dataBinder) {
		StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
		dataBinder.registerCustomEditor(String.class, stringTrimmerEditor);
	}
	
	@Autowired
	private ISharedService iSharedService;

	@GetMapping("/getUserHospitals/{username}")
	ResponseEntity<?> getUserHospitals(@PathVariable("username") String username){
		return ResponseEntity.ok(iSharedService.getUserHospitals(username));
	}
	
	@GetMapping(value = "/isLoggedIn/{username}")
	@ApiOperation(value = "return true or false", notes = " Give user logged in value true and false.")
	ResponseEntity<?> isLoggedIn(@PathVariable("username") String username){
		return ResponseEntity.ok(iSharedService.isLoggedIn(username));
	}
	
	@GetMapping(value = "/personal/{serviveNo}")
	@ApiOperation(value = "return true or false", notes = " Give user logged in value true and false.")
	ResponseEntity<?> personal(@PathVariable("serviveNo") Long serviveNo){
		return ResponseEntity.ok(iSharedService.personal(serviveNo));
	}
}
