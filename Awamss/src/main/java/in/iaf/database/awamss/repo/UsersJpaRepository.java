package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.Users;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface UsersJpaRepository extends JpaRepository<Users, Long>{

	List<Users> findByUsername(String username);

	Users findByUserId(Long userId);

	@Query("select p from Users p JOIN p.userRoleList pc where p.username=:username and pc.hospitalId=:hospitalId")
	List<Users> loadUserByUsername(String username, long hospitalId);
	
	/*
	 * @Query("select p.userId,p.loginName from Users p " +
	 * "JOIN fetch p.userRoleList pc " +
	 * " JOIN fetch MasRole m where m.RoleCode=:code and pc.hospitalId=:hospitalId")
	 * List<Users> getDentalOfficeDetail(int hospitalId,char code);
	 */

}
