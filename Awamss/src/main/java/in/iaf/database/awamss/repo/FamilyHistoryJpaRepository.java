package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import in.iaf.database.awamss.entity.FamilyHistory;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface FamilyHistoryJpaRepository extends JpaRepository<FamilyHistory, Long> {
	
	@Transactional
	@Modifying
	@Query("delete from FamilyHistory f where f.id In(:id)")
	void deleteByIdIn(List<Long> id);

}
