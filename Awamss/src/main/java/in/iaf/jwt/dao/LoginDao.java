package in.iaf.jwt.dao;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.jpa.QueryHints;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import in.iaf.database.awamss.entity.Menus;
import in.iaf.database.awamss.entity.UserLog;
import in.iaf.database.awamss.entity.UserRoles;
import in.iaf.database.awamss.entity.Users;
import in.iaf.database.awamss.repo.UserLogJpaRepository;
import in.iaf.database.awamss.repo.UserRolesJpaRepository;
import in.iaf.database.awamss.repo.UsersJpaRepository;
import in.iaf.util.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Shubham Gupta
 *
 */

@Slf4j
@Service()
public class LoginDao implements ILoginDao{//implements UserDetailsService  {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	@Autowired
	private UsersJpaRepository usersJpaRepo;
	
	@Autowired
	private UserLogJpaRepository userLogJpaRepo;
	
	@Autowired
	private UserRolesJpaRepository userRolesJpaRepo;
	
	public HashMap<String, Object> loadUserByUsername(String username, long hospitalId) throws UsernameNotFoundException {
		HashMap<String, Object> userDetailsMap = new HashMap<String, Object>();
		List<Users> masUserList=usersJpaRepo.findByUsername(username);

		/*List<Users> masUserList= entityManager.createNamedQuery("FIND_BY_USERNAME_AND_USERROLLS_HOSPITAL",Users.class)
				.setParameter("username", username)
				.setParameter("hospitalId",hospitalId)
				.setHint(QueryHints.HINT_PASS_DISTINCT_THROUGH, false).getResultList();*/

		//List<Users> masUserList=usersJpaRepo.findByUsername(username);

		Optional<Users> findFirst = masUserList.stream()
				.filter(user -> user.getUsername().equals(username)).findFirst();

		if (!findFirst.isPresent()) {
			throw new UsernameNotFoundException(String.format("USER_NOT_FOUND '%s'", username));
		}
		List<UserRoles> userRoles=userRolesJpaRepo.findByUsersUserIdAndHospitalId(findFirst.get().getUserId(),hospitalId);

		userDetailsMap.put("user", findFirst.get());
		userDetailsMap.put("userRoles", userRoles);

		return userDetailsMap;
	}

	@Override
	public List<Menus> getMenus(List<String> roles) {
		log.info("::::::: Get Menus For Roles ::::::: "+roles.toString());
		return entityManager.createNamedQuery("FIND_MENUS",Menus.class)
				.setParameter("roleCode", roles)
				.setHint(QueryHints.HINT_PASS_DISTINCT_THROUGH, false)
				.getResultList();
	}

	@Override
	public LocalDateTime addUserLog(HashMap<String, Object> userLog) {

		UserLog userLogs=null;
		if(userLog.containsKey("type") && ((String)userLog.get("type")).equalsIgnoreCase("refresh")) {
			
			Optional<UserLog> findFirst = userLogJpaRepo.findByUserIdOrderByUserLogIdDesc((Long)userLog.get("userId")).stream()
					.filter(log -> log.getUserId().equals((Long)userLog.get("userId"))).findFirst();
			if (!findFirst.isPresent()) {
				throw new EntityNotFoundException(UserLog.class, "UserId", String.valueOf((Long)userLog.get("userId")));
			}
			userLogs=findFirst.get();
		}
		else {
			userLogs=new UserLog();

			if(userLog.containsKey("userId"))
				userLogs.setUserId((Long) userLog.get("userId"));

			if(userLog.containsKey("ipAddress"))
				userLogs.setIpAddress((String) userLog.get("ipAddress"));

			userLogs.setLoggedIn(true);
		}

		if(userLog.containsKey("refreshToken"))
			userLogs.setRefreshToken((String) userLog.get("refreshToken"));

		userLogJpaRepo.saveAndFlush(userLogs);
		LocalDateTime lastLoggedInTime = userLogJpaRepo.getLastLoggedInTime(userLogs.getUserId());
		lastLoggedInTime=lastLoggedInTime!=null?lastLoggedInTime:LocalDateTime.now();
		return lastLoggedInTime;
	}

	@Override
	public boolean isRefreshTokenExists(String remoteAddr, long userId, String token) {
		
		//Optional<UserLog> findFirst = userLogJpaRepo.findByIpAddressAndUserIdAndRefreshToken(remoteAddr,userId,token).stream()
		//		.filter(log -> log.getRefreshToken().equals(token)).findFirst();
		
		Optional<UserLog> findFirst = userLogJpaRepo.findByUserIdOrderByUserLogIdDesc(userId).stream()
				.filter(log -> log.getUserId().equals(userId)).findFirst();
		
		if(findFirst.get().getIpAddress().equals(remoteAddr) && findFirst.get().getRefreshToken().equals(token))
			return true;

		return false;
	}

	@Override
	public boolean logout(String refreshToken) {
		UserLog userLogs = userLogJpaRepo.findByRefreshToken(refreshToken);
		userLogs.setRefreshToken(null);
		userLogs.setLoggedIn(false);
		userLogs.setLoggedOutTime(LocalDateTime.now());
		return userLogJpaRepo.save(userLogs) != null;
	}

	@Override
	public Users loadUserByUsername(String username) {
		Optional<Users> findFirst = usersJpaRepo.findByUsername(username).stream()
				.filter(user -> user.getUsername().equals(username)).findFirst();

		if (!findFirst.isPresent()) {
			throw new UsernameNotFoundException(String.format("USER_NOT_FOUND '%s'.", username));
		}
		return findFirst.get();
	}
	
	@Override
	public HashMap<String, Object> getAuthority(long userId, long hospitalId) {
		
		HashMap<String, Object> authorities = new HashMap<String, Object>();
		
		List<String> userRoles= userRolesJpaRepo.findByUsersUserIdAndHospitalId(userId,hospitalId)
				.stream().map(map -> map.getMasRole().getRoleCode()).collect(Collectors.toList());
		
		Optional<UserLog> findFirst = userLogJpaRepo.findByUserIdOrderByUserLogIdDesc(userId).stream()
				.filter(log -> log.getUserId().equals(userId)).findFirst();
		
		if (!findFirst.isPresent()) {
			throw new EntityNotFoundException(UserLog.class, "UserId", String.valueOf(userId));
		}
		
		authorities.put("userRoles", userRoles);
		authorities.put("refToken", findFirst.get().getRefreshToken());
		return authorities;
	}
	
}
