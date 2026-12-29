package in.iaf.database.awamss.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.DentalMissingTeethDetails;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface DentalMissingTeethDetailsJpaRepository extends JpaRepository<DentalMissingTeethDetails, Long>{

}
