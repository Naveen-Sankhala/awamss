package in.iaf.database.awamss.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.LifeStyleFactors;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface LifeStyleFactorsJpaRepository extends JpaRepository<LifeStyleFactors, Long>{
	LifeStyleFactors findByAppointmentId(long appointMentId);
}
