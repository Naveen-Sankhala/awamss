package in.iaf.mednet.controller;

import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * @author Shubham Gupta
 *
 */

@RestController
@RequestMapping("/mednet")
@Tag(name = "mednet-controller", description = "Set of endpoints for Creating, Retrieving, Updating and Deleting of Mednet.")
@CrossOrigin(origins = "${angular.corss.url}")
public class MednetController {
	
	@InitBinder
	public void initBinder(WebDataBinder dataBinder) {
		StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
		dataBinder.registerCustomEditor(String.class, stringTrimmerEditor);
	}
	
	/*@Autowired
	private MessageSource messageSource; 
	
	@Autowired
	private IMednetService iMednetService;
	
	@ApiOperation("Save IAFAC DATA")
	@PutMapping( "/iafacData")
	ResponseEntity<?> saveIafacData(@Valid @RequestBody()List<IafacCovidDataBo> iafacCovidDataBo) {
		boolean result = iMednetService.saveIafacData(iafacCovidDataBo);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
					messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}*/
	
	

}
