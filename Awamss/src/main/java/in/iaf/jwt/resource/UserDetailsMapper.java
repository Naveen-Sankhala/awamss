package in.iaf.jwt.resource;

import java.util.Collection;
import java.util.HashSet;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ldap.core.DirContextAdapter;
import org.springframework.ldap.core.DirContextOperations;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.ldap.userdetails.UserDetailsContextMapper;
import org.springframework.stereotype.Component;

import in.iaf.database.awamss.entity.Users;
import in.iaf.jwt.service.ILoginService;

/**
 * @author Shubham Gupta
 *
 */

@Component
public class UserDetailsMapper implements UserDetailsContextMapper{
	
	private final Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private ILoginService iLoginService;

	@Override
	public UserDetails mapUserFromContext(DirContextOperations ctx, String username,
			Collection<? extends GrantedAuthority> authorities) {

		Collection<GrantedAuthority> ga = new HashSet<>();
		Users userDetails = iLoginService.loadUserByUsername(username);
		logger.info("LDAP Login Success From DB...");
		
		if(userDetails == null) {
			throw new UsernameNotFoundException("Unauthorized access. Please contact web admin !");
		}
		/*try {
			ga.add(new SimpleGrantedAuthority(userDetails.getUserRoleList().iterator().next().getMasRole().getRoleCode()));
		}catch (Exception e) {
			logger.error("Error Occured..",e);
		}*/
		return new User(username,"",ga);
	}

	@Override
	public void mapUserToContext(UserDetails user, DirContextAdapter ctx) {
		
	}

}
