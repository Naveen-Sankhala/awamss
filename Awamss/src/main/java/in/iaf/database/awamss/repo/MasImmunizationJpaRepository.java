package in.iaf.database.awamss.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasImmunization;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MasImmunizationJpaRepository extends JpaRepository<MasImmunization, Long> {

	Page<MasImmunization> findByStatus(String string, Pageable paging);

	Page<MasImmunization> findByStatusAndImmunizationNameIgnoreCaseContaining(String string, String title,
			Pageable paging);
	
}
