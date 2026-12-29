package in.iaf.jwt.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Service;

import in.iaf.database.awamss.entity.Menus;
import in.iaf.database.awamss.entity.Users;

/**
 * @author Shubham Gupta
 *
 */

@Service
public interface ILoginService {
	HashMap<String, Object> loadUserByUsername(String username, long hospitalId);
	List<Menus> getMenus(List<String> roles);
	LocalDateTime addUserLog(HashMap<String, Object> userLog);
	boolean isRefreshTokenExists(String remoteAddr, long userId, String token);
	boolean logout(String refreshToken);
	Users loadUserByUsername(String username);
	HashMap<String, Object> getAuthority(long userId, long hospitalId);

}
