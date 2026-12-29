package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.UserRoles;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface UserRolesJpaRepository extends JpaRepository<UserRoles, Long>{

	List<UserRoles> findByUsersUserIdAndHospitalId(long userId, long hospitalId);
	
	List<UserRoles> findByHospitalIdAndStatusAndMasRoleRoleCode(long hospitalId,String status,String roleCode);

	//UserRoles findByUserIdAndStatusAndMasRoleRoleCode(Integer medicalOfficerId, String status, String roleCode);

	List<UserRoles> findByHospitalIdAndStatusAndMasRoleRoleCodeIn(long hospitalId, String string, String[] sType);

	@Modifying
	@Query("delete from UserRoles u where u.users.userId =:userId")
	void deleteByUsersUserId(Long userId);
	
	
}
