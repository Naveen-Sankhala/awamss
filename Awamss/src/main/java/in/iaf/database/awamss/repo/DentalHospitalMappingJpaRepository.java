package in.iaf.database.awamss.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.DentalHospitalMapping;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface DentalHospitalMappingJpaRepository extends JpaRepository<DentalHospitalMapping, Long> {

	DentalHospitalMapping findByHospitalId(long hospitalId);

}
