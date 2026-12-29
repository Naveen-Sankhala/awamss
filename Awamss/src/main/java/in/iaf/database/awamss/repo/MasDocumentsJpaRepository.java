package in.iaf.database.awamss.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasDocuments;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MasDocumentsJpaRepository extends JpaRepository<MasDocuments, Long> {

	Page<MasDocuments> findByStatus(String string, Pageable paging);

	Page<MasDocuments> findByStatusAndDocNameIgnoreCaseContaining(String string, String title, Pageable paging);

}
