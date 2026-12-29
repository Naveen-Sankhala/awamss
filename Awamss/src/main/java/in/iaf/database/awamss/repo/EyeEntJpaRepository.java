package in.iaf.database.awamss.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.EyeEnt;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface EyeEntJpaRepository extends JpaRepository<EyeEnt, Long>{
	EyeEnt findByAppointmentId(Long appointmentId);
}
