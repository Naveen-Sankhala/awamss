/**
 * 
 */
package in.iaf.jwt.service;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

/**
 * @author Shubham Gupta
 *
 */
@Service
public interface IAuthenticationFacade {
	public Authentication getAuthentication();
	public Long getUserId();
	public String getUserName();
	public String getLoginName();
	public Long getHospitalId();
	public String getHospitalName();
	public List<String> getUserRoles();
	public String getHospitalType();
	
}
