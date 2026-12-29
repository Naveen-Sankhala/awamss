package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.PatientImmunizationDetails;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface PatientImmunizationDetailsJpaRepository extends JpaRepository<PatientImmunizationDetails, Long> {

	List<PatientImmunizationDetails> findByPatientIdAndStatus(long patientId,String status);
}
