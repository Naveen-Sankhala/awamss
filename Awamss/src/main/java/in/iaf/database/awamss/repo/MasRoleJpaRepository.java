package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasRole;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MasRoleJpaRepository extends JpaRepository<MasRole, Long>{

	Page<MasRole> findByStatus(String string, Pageable paging);

	Page<MasRole> findByStatusAndRoleNameIgnoreCaseContaining(String string, String title, Pageable paging);

	Page<MasRole> findByStatusAndRoleCodeIn(String string, List<String> roleCode, Pageable paging);

	Page<MasRole> findByStatusAndRoleNameIgnoreCaseContainingAndRoleCodeIn(String string, String title,List<String> asList, Pageable paging);

}
