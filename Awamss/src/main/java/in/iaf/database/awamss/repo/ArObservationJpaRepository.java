package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.ArObservation;

/**
 * @author Anita
 *
 */

@Repository
public interface ArObservationJpaRepository extends JpaRepository<ArObservation, Long> {
	
	ArObservation findByObservationId(Long observationId);

	List<ArObservation> findByAppointmentId(Long appointmentId);


}
