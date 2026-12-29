package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasIcd;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MasIcdJpaRepository extends JpaRepository<MasIcd, Long> {

	Page<MasIcd> findByStatus(String string, Pageable paging);

	Page<MasIcd> findByStatusAndIcdNameIgnoreCaseContaining(String string, String title, Pageable paging);

	Page<MasIcd> findByIcdIdIn(List<Long> ids, Pageable paging);

}
