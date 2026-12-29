package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.Patient;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface PatientJpaRepository extends JpaRepository<Patient, Long>{

	List<Patient> findByPatientServiceNoAndStatus(String patientServiceNo, String statusCode);

	Patient findByPatientIdAndStatus(long patientId, String statusCode);
	
	List<Patient> findByPatientServiceNoAndStatusAndMasRelationRelationCode(String loginName, String status, String relationCode);
	
	List<Patient> findByPatientIdAndMasUnitHospitalId(Long patientId, Long hospitalId);
	
	Patient findByPatientHINNOAndStatus(String patientHINNO, String statusCode);
	
	//Patient findByPatientServiceNoAndStatusAndMasRelationRelationCode
	
	List<Patient> findByPatientServiceNoAndServiceIdAndServiceStatusIdAndStatus(String patientServiceNo, Long serviceId,Long serviceStatusId,String statusCode);

	List<Patient> findByPatientIdAndMasUnitHospitalIdIn(Long patientId, List<Long> hospitals);

}
