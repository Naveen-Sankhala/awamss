package in.iaf.database.awamss.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MedicalBoardDetail;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MedicalBoardDetailJpaRepository extends JpaRepository<MedicalBoardDetail, Long> {
	
	MedicalBoardDetail findByAppointmentId(long maxMBAppointmentId);

}
