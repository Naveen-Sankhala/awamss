package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasStatus;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MasStatusJpaRepository extends JpaRepository<MasStatus, Long>{

	@Query("Select s from MasStatus s where TRIM(s.statusTable)=:StatusTable and TRIM(s.statusCode)=:StatusCode ")
	MasStatus findByStatusTableContainingAndStatusCodeContaining(String StatusTable, String StatusCode);

	List<MasStatus> findByStatusTableContainingAndStatusCodeIn(String StatusTable, List<String> StatusCodes);

	@Query("Select s from MasStatus s where s.statusTable='Appointment_Register' and s.statusCode='I' ")
	MasStatus findByStatusAppointmentInitiated();
}
