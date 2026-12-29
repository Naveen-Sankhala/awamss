package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.UserHospitals;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface UserHospitalsJpaRepository extends JpaRepository<UserHospitals, Long>{

	List<UserHospitals> findByUsersUserId(Long userId);

	List<UserHospitals> findByHospitalId(Long hospitalId);
	
	@Modifying
	@Query("delete from UserHospitals u where u.users.userId =:userId")
	void deleteByUsersUserId(Long userId);

}
