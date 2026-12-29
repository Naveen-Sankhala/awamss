package in.iaf.database.awamss.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.InvestigationHeader;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface InvestigationHeaderJpaRepository extends JpaRepository<InvestigationHeader, Long>{

	InvestigationHeader findByAppointmentId(Integer appointmentId);
	
	InvestigationHeader findByHeaderId(Long headerId);
}
