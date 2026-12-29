package in.iaf.database.awamss.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.SysExam;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface SysExamJpaRepository extends JpaRepository<SysExam, Long>{
	SysExam findByAppointmentId(Long maxAppointmentId);
}
