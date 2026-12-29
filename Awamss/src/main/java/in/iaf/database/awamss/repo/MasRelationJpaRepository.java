package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasRelation;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MasRelationJpaRepository extends JpaRepository<MasRelation, Long>{

	List<MasRelation> findByStatus(String status);

}
