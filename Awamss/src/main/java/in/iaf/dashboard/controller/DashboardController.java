package in.iaf.dashboard.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.iaf.dashboard.service.IDashboardService;
import in.iaf.database.awamss.entity.UserTodo;
import in.iaf.jwt.service.IAuthenticationFacade;
import in.iaf.util.ApiSuccess;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * @author Shubham Gupta
 *
 */

@RestController
@RequestMapping("/dashboard")
@CrossOrigin(origins = "${angular.corss.url}")
@Tag(name = "dashboard-controller", description = "Set of Get endpoint's for Retrieving of Dashboard Task.")
public class DashboardController {
	
	@InitBinder
	public void initBinder(WebDataBinder dataBinder) {
		StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
		dataBinder.registerCustomEditor(String.class, stringTrimmerEditor);
	}
	
	@Autowired
	private MessageSource messageSource; 
	
	@Autowired
	private IAuthenticationFacade iAuthenticationFacade;
	
	@Autowired
	private IDashboardService iDashboardService;
	
	@GetMapping( "/todo")
	ResponseEntity<?> getTodo() {
		return ResponseEntity.ok(iDashboardService.getTodo(iAuthenticationFacade.getUserId()));
	}
	
	@PostMapping( "/todo")
	ResponseEntity<?> saveTodo(@Valid @RequestBody() UserTodo userTodo) {
		userTodo.setUserId(iAuthenticationFacade.getUserId());
		boolean result = iDashboardService.saveTodo(userTodo);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("5", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
					messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
	@DeleteMapping( "/todo/{id}")
	ResponseEntity<?> deleteTodo(@PathVariable("id") long id) {
		boolean result = iDashboardService.deleteTodo(id);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("4", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
					messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
}
