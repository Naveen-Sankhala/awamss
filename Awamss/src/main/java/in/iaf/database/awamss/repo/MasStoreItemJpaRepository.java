package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasStoreItem;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MasStoreItemJpaRepository extends JpaRepository<MasStoreItem, Long> {

	Page<MasStoreItem> findByStatus(String string, Pageable paging);

	Page<MasStoreItem> findByStatusAndNomenclatureIgnoreCaseContaining(String string, String title, Pageable paging);

	Page<MasStoreItem> findByItemIdIn(List<Long> ids, Pageable paging);

}
