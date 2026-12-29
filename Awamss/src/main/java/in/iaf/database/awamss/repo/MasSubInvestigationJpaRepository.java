package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasSubInvestigation;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MasSubInvestigationJpaRepository extends JpaRepository<MasSubInvestigation, Long> {

	List<MasSubInvestigation> findByInvestigationIdAndStatus(Long invstigationId, String Status);

}
