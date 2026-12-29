package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasInvestigation;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MasInvestigationJpaRepository extends JpaRepository<MasInvestigation, Long>{
	
	List<MasInvestigation> findByinvestigationNameContaining(String investigationName);

	List<MasInvestigation> findAllByOrderByInvestigationNameAsc();

	List<MasInvestigation> findByStatusOrderByInvestigationNameAsc(String string);

}
