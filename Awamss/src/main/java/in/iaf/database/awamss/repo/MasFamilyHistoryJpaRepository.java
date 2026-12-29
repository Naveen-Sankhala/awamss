package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasFamilyHistory;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MasFamilyHistoryJpaRepository extends JpaRepository<MasFamilyHistory, Long> {

	List<MasFamilyHistory> findByStatus(String status);

}
