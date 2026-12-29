package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.DentalDetails;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface DentalDetailsJpaRepository extends JpaRepository<DentalDetails, Long>{
	
	DentalDetails findByDentalId(Long dentalId);
	
	List<DentalDetails> findByStatusIdAndAppointmetRegisterPatientPatientServiceNoAndAppointmetRegisterHospitalId(
			Integer statusId, String serviceNo,int hospitalId);
	
	List<DentalDetails> findByStatusIdAndAppointmetRegisterHospitalId(Integer statusId, int hospitalId);
	
	DentalDetails findByAppointmentId(long appointMentId);
	
	@Query("Select max(a.dentalId) from DentalDetails a where a.appointmetRegister.masStatus.statusCode ='MEC' and a.appointmetRegister.patientId=:patientId")
	Long getMaxDentalId(@Param("patientId") long patientId);

	DentalDetails findFirstByPatientIdAndMasStatusStatusCodeOrderByDentalIdDesc(long patientId, String statusCode);
}
