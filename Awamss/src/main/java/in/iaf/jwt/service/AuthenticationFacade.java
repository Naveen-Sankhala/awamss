/**
 * 
 */
package in.iaf.jwt.service;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import in.iaf.jwt.resource.ClaimsData;

/**
 * @author Shubham Gupta
 *
 */

@Service
public class AuthenticationFacade implements IAuthenticationFacade{

	@Override
    public Authentication getAuthentication() {
        return SecurityContextHolder.getContext().getAuthentication();
    }

	@Override
	public Long getUserId() {
		ClaimsData claimsData=(ClaimsData) getAuthentication().getPrincipal();
		return claimsData.getUserId();
	}
	
	@Override
	public String getUserName() {
		ClaimsData claimsData=(ClaimsData) getAuthentication().getPrincipal();
		return claimsData.getUserName();
	}

	@Override
	public String getLoginName() {
		ClaimsData claimsData=(ClaimsData) getAuthentication().getPrincipal();
		return claimsData.getLoginName();
	}

	@Override
	public Long getHospitalId() {
		ClaimsData claimsData=(ClaimsData) getAuthentication().getPrincipal();
		return claimsData.getHospitalId();
	}
	
	@Override
	public String getHospitalName() {
		ClaimsData claimsData=(ClaimsData) getAuthentication().getPrincipal();
		return claimsData.getHospitalName();
	}

	@Override
	public List<String> getUserRoles() {
		ClaimsData claimsData=(ClaimsData) getAuthentication().getPrincipal();
		return claimsData.getRoles();
	}
	
	@Override
	public String getHospitalType() {
		ClaimsData claimsData=(ClaimsData) getAuthentication().getPrincipal();
		return claimsData.getHospitalType();
	}

}
