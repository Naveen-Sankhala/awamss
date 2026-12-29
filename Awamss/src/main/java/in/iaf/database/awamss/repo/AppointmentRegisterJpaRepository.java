package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.AppointmentRegister;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface AppointmentRegisterJpaRepository extends JpaRepository<AppointmentRegister, Long> {

	AppointmentRegister findByAppointmentId(Long appointmentId);
	
	@Query("SELECT e FROM AppointmentRegister e WHERE e.patientId=:patientId And e.appointmentType=:appointmentType And e.occationId=:occationId And e.masStatus.statusCode Not IN ('MEC','MBC')") 
	List<AppointmentRegister> findByPatientIdAndAppointmentTypeAndOccationId(
			@Param("patientId") long patientId,@Param("appointmentType") String appointmentType ,@Param("occationId") long occationId);
	
	List<AppointmentRegister> findByPatientPatientServiceNoAndHospitalIdAndMasStatusStatusCodeOrderByCreatedDate(
			String serviceNo, int hospitalId, String StatusCode);

	@Query("Select max(a.appointmentId) from AppointmentRegister a where a.masStatus.statusCode in('MEC','MBC') and a.patientId=:patientId and a.appointmentType=:type")
	Long maxAppointmentIdByType(@Param("patientId") Long patientId,@Param("type") String type);


	//List<AppointmetRegister> findByHospitalIdInAndMasStatusStatusCodeContainingAndAppRegTrailCommApproverIdOrderByCreatedDate(List<Integer>  hospitalIds,String StatusCode,Integer approverId);
 
	//List<AppointmetRegister> findByHospitalIdInAndMasStatusStatusCodeContainingAndAppRegTrailCommApproverIdAndPatientPatientServiceNoOrderByCreatedDate(List<Integer>  hospitalIds,String StatusCode,Integer approverId,String patientServiceNo);

	//List<AppointmetRegister> findByPatientPatientServiceNoAndMasStatusStatusCodeContainingOrderByCreatedDate(
		//	String patientServiceNo, String string);

	//List<AppointmetRegister> findByMasStatusStatusCodeContainingOrderByCreatedDate(String string);

	//List<AppointmetRegister> findByMasStatusStatusCodeContainingAndAppRegTrailAfroApproverIdAndPatientPatientServiceNoOrderByCreatedDate(
		//	String string, int userId, String patientServiceNo);

	//List<AppointmetRegister> findByMasStatusStatusCodeContainingAndAppRegTrailAfroApproverIdOrderByCreatedDate(
			//String string, int userId);

	//List<AppointmetRegister> findByMasStatusStatusCodeContainingAndAppRegTrailAhqApproverIdAndPatientPatientServiceNoOrderByCreatedDate(
		//	String string, int userId, String patientServiceNo);

	//List<AppointmetRegister> findByMasStatusStatusCodeContainingAndAppRegTrailAhqApproverIdOrderByCreatedDate(
		//	String string, int userId);
	
	@Query("Select max(a.appointmentId) from AppointmentRegister a where a.masStatus.statusCode in('MEC','MBC') and a.patientId=:patientId ")
	Long maxAppointmentId(@Param("patientId") Long patientId);

	@Query("Select max(a.category.categoryName) from AppointmentRegister a where a.masStatus.statusCode in('MEC','MBC') and a.patientId=:patientId ")
	String getPrevMedicalCat(long patientId);
	
	@Query("Select max(a.categoryId) from AppointmentRegister a where a.masStatus.statusCode in('MEC','MBC') and a.patientId=:patientId ")
	Long getPrevMedicalCatId(long patientId);
	

}
