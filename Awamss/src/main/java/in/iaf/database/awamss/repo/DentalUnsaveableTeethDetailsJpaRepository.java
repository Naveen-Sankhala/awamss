package in.iaf.database.awamss.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.DentalUnsaveableTeethDetails;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface DentalUnsaveableTeethDetailsJpaRepository extends JpaRepository<DentalUnsaveableTeethDetails, Long>{

}
