package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MedicalBoardDocumentDetail;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MBDocDetailJpaRepository extends JpaRepository<MedicalBoardDocumentDetail, Long> {

	MedicalBoardDocumentDetail findByAppointmentIdAndDocId(long appointmentId, long docId);

	List<MedicalBoardDocumentDetail> findByAppointmentId(long appointmentId);

}
