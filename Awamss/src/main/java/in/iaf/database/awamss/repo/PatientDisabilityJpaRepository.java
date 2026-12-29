package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.PatientDisability;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface PatientDisabilityJpaRepository extends JpaRepository<PatientDisability, Long> {

	List<PatientDisability> findByAppoinmentIdAndStatus(Long appointmentId, String Status);
	List<PatientDisability> findByAppoinmentId(long maxAppId);

	PatientDisability findByDisabilityIdAndStatus(Long id, String Status);

}
