package in.iaf.jwt.controller;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.iaf.database.awamss.entity.UserRoles;
import in.iaf.database.awamss.entity.Users;
import in.iaf.jwt.resource.AuthenticationException;
import in.iaf.jwt.resource.ClaimsData;
import in.iaf.jwt.resource.JwtTokenRequest;
import in.iaf.jwt.resource.JwtTokenResponse;
import in.iaf.jwt.resource.JwtTokenUtil;
import in.iaf.jwt.service.IAuthenticationFacade;
import in.iaf.jwt.service.ILoginService;
import in.iaf.util.ApiSuccess;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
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
@CrossOrigin(origins = "${angular.corss.url}")
@Tag(name = "login-controller", description = "Set of endpoints for Login in Application.")
public class LoginController {
	
	@InitBinder
	public void initBinder(WebDataBinder dataBinder) {
		StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
		dataBinder.registerCustomEditor(String.class, stringTrimmerEditor);
	}

	@Autowired
	private MessageSource messageSource; 
	
	@Value("${jwt.http.request.header}")
	private String tokenHeader;
	
	@Value("${ldap.auth}")
	private boolean ldapAuth;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;
	
	@Autowired
	private IAuthenticationFacade iAuthenticationFacade;
	
	@Autowired
	private ILoginService iLoginService;
	
	@SuppressWarnings("unchecked")
	@PostMapping(value = "${jwt.get.token.uri}")
	@ApiOperation(value = "Generate JWT Tokens For Login.", notes = "Also returns a refresh token for retrieve new tokens")
	public ResponseEntity<?> createAuthenticationToken(HttpServletRequest request,
			@ApiParam("All Fields to be obtained. Cannot be empty.") 
			@Valid @RequestBody JwtTokenRequest authenticationRequest)
					throws Exception {

		String remoteAddr = "";
		if (request != null) {
			remoteAddr = request.getHeader("X-FORWARDED-FOR");
			if (remoteAddr == null || "".equals(remoteAddr)) {
				remoteAddr = request.getRemoteAddr();
			}
		}
		log.info("=====>> Login Request Comming From :: "+remoteAddr);
		if(ldapAuth) {
			try {
				authenticate(authenticationRequest.getUsername(), new String(Base64.getDecoder().decode(authenticationRequest.getPassword()),StandardCharsets.UTF_8));
			}catch(Exception e) {
				throw new AuthenticationException(messageSource.getMessage("13", null, LocaleContextHolder.getLocale()), e);
			}
		}

		final HashMap<String, Object> userDetailsMap = iLoginService.loadUserByUsername(authenticationRequest.getUsername(),
				authenticationRequest.getHospitalId());

		if(userDetailsMap!=null && userDetailsMap.containsKey("user") && userDetailsMap.containsKey("userRoles")) {
			List<String> userRoles=((List<UserRoles>)userDetailsMap.get("userRoles"))
					.stream().map(map -> map.getMasRole().getRoleCode()).collect(Collectors.toList());

			final String sHospitalName = ((List<UserRoles>)userDetailsMap.get("userRoles")).iterator().next().getMasHospital().getHospitalName();
			final String sHospitalType = ((List<UserRoles>)userDetailsMap.get("userRoles")).iterator().next().getMasHospital().getHospitalType();

			final String token = jwtTokenUtil.generateToken((Users)userDetailsMap.get("user"),userRoles,authenticationRequest.getHospitalId(),sHospitalName,sHospitalType,"access");
			final String refreshToken = jwtTokenUtil.generateToken((Users)userDetailsMap.get("user"),userRoles,authenticationRequest.getHospitalId(),sHospitalName,sHospitalType,"refresh");

			HashMap<String, Object> userLog = new HashMap<String, Object>();
			userLog.put("userId", ((Users)userDetailsMap.get("user")).getUserId());
			userLog.put("ipAddress", remoteAddr);
			userLog.put("refreshToken", refreshToken);
			userLog.put("type", "access");
			LocalDateTime lastLoggedInTime=iLoginService.addUserLog(userLog);

			return ResponseEntity.ok(new JwtTokenResponse(token, refreshToken, ((Users)userDetailsMap.get("user")).getUsername(),sHospitalName, ((Users)userDetailsMap.get("user")).getLoginName(),lastLoggedInTime));
		}else {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiSuccess(false,messageSource.getMessage("6", null, LocaleContextHolder.getLocale())));
		}
	}

	@PostMapping(value = "${jwt.refresh.token.uri}")
	@ApiOperation(value = "Generate Refresh Tokens For Login.", notes = " Returns Access and Refresh token..")
	public ResponseEntity<?> refreshAndGetAuthenticationToken(HttpServletRequest request,
			@ApiParam("refreshToken Field to be obtained. Cannot be empty.") 
			@Valid @RequestParam("refreshToken") String refToken)
					throws AuthenticationException {

		String remoteAddr = "";
		if (request != null) {
			remoteAddr = request.getHeader("X-FORWARDED-FOR");
			if (remoteAddr == null || "".equals(remoteAddr)) {
				remoteAddr = request.getRemoteAddr();
			}
		}
		//String authToken = request.getHeader(tokenHeader);
		if(refToken!=null && !refToken.equals("")) {
			final String token = refToken;
			boolean isTokenExpired = false;

			try {
				jwtTokenUtil.getUsernameFromToken(token);
			} catch (IllegalArgumentException | ExpiredJwtException | MalformedJwtException e) {
				isTokenExpired=true;
				throw new AuthenticationException(messageSource.getMessage("10", null, LocaleContextHolder.getLocale()), e);
			} 

			if(!isTokenExpired) {

				ClaimsData claimsData = jwtTokenUtil.parseToken(token);

				boolean isRefreshTokenExists = iLoginService.isRefreshTokenExists(remoteAddr,claimsData.getUserId(),token);

				if(isRefreshTokenExists) {
					final String accessToken = jwtTokenUtil.refreshToken(token,"access");
					final String refreshToken = jwtTokenUtil.refreshToken(token,"refresh");


					HashMap<String, Object> userLog = new HashMap<String, Object>();
					userLog.put("userId", claimsData.getUserId());
					userLog.put("refreshToken", refreshToken);
					userLog.put("type", "refresh");
					LocalDateTime lastLoggedInTime=iLoginService.addUserLog(userLog);

					return ResponseEntity.ok(new JwtTokenResponse(accessToken,refreshToken,claimsData.getUserName(),claimsData.getHospitalName(),
							claimsData.getLoginName(),lastLoggedInTime));
				}
			}
		}
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiSuccess(false,messageSource.getMessage("10", null, LocaleContextHolder.getLocale())));
	}

	private void authenticate(String username, String password) {
		Objects.requireNonNull(username);
		Objects.requireNonNull(password);

		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
		} catch (DisabledException e) {
			throw new AuthenticationException("USER_DISABLED", e);
		} catch (BadCredentialsException e) {
			throw new AuthenticationException(messageSource.getMessage("9", null, LocaleContextHolder.getLocale()), e);
		}
	}
	
	@GetMapping(value = "/getMenus")
	@ApiOperation(value = "Get Menu List", notes = " Get Menu List According to Login User.")
	ResponseEntity<?> getMenus(){
		List<String> roles=iAuthenticationFacade.getUserRoles();
		return ResponseEntity.ok(iLoginService.getMenus(roles));
	}
	
	@PostMapping(value = "${jwt.logout.token.uri}")
	@ApiOperation(value = "LogOut Request.", notes = " Also Destroyed the refresh token..")
	ResponseEntity<?> logout(
			@ApiParam("refreshToken Field to be obtained. Cannot be empty.") 
			@Valid @RequestParam("refreshToken") String refreshToken){
		boolean result= iLoginService.logout(refreshToken);
		if(result)
			return ResponseEntity.ok(new ApiSuccess(result,messageSource.getMessage("8", null, LocaleContextHolder.getLocale())));
		else
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiSuccess(false,
				messageSource.getMessage("2", null, LocaleContextHolder.getLocale())));
	}
	
}
