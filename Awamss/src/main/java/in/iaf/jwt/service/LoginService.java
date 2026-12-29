package in.iaf.jwt.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.iaf.database.awamss.entity.Menus;
import in.iaf.database.awamss.entity.Users;
import in.iaf.jwt.dao.ILoginDao;
import in.iaf.jwt.resource.AuthenticationException;
import in.iaf.util.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Shubham Gupta
 *
 */

@Slf4j
@Service
public class LoginService implements ILoginService {
	
	@Autowired
	private ILoginDao iLoginDao;

	@Override
	public HashMap<String, Object> loadUserByUsername(String username, long hospitalId){
		HashMap<String, Object> userDetailsMap = null;
		try {
			userDetailsMap= iLoginDao.loadUserByUsername(username, hospitalId);
		}catch (Exception e) {
			throw new AuthenticationException(String.format("USER_NOT_FOUND '%s'", username),e);
		}
		return userDetailsMap;
	}

	@Override
	public List<Menus> getMenus(List<String> roles) {
		List<Menus> menuList= iLoginDao.getMenus(roles);
		if(menuList==null || menuList.isEmpty())
			throw new EntityNotFoundException(Menus.class, "Menus", roles.toString());

		return menuList;
	}

	@Override
	@Transactional
	public LocalDateTime addUserLog(HashMap<String, Object> userLog) {
		return iLoginDao.addUserLog(userLog);
	}

	@Override
	public boolean isRefreshTokenExists(String remoteAddr, long userId, String token) {
		boolean result=false;
		try {
			result=iLoginDao.isRefreshTokenExists(remoteAddr,userId,token);
		}catch (Exception e) {
			log.error("Error Occured : ", e);
		}
		return result;
	}

	@Override
	public boolean logout(String refreshToken) {
		return iLoginDao.logout(refreshToken);
	}

	@Override
	public Users loadUserByUsername(String username) {
		Users users=null;
		try {
			users= iLoginDao.loadUserByUsername(username);
		}catch (Exception e) {
			log.error("Error Occured : ", e);
		}
		return users;
	}

	@Override
	public HashMap<String, Object> getAuthority(long userId, long hospitalId) {
		return iLoginDao.getAuthority(userId, hospitalId);
	}

   
}
