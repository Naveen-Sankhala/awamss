package in.iaf.database.awamss.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasFrequency;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MasFrequencyJpaRepository extends JpaRepository<MasFrequency, Long> {

	Page<MasFrequency> findByStatus(String string, Pageable paging);

	Page<MasFrequency> findByStatusAndFrequencyNameIgnoreCaseContaining(String string, String title, Pageable paging);

}
