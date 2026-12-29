package in.iaf.database.awamss.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasRestriction;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MasRestrictionJpaRepository extends JpaRepository<MasRestriction, Long> {

	Page<MasRestriction> findByRestrictionNameIgnoreCaseContaining(String title, Pageable paging);

}
