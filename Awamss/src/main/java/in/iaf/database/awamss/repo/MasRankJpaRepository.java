package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasRank;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MasRankJpaRepository extends JpaRepository<MasRank, Long>{

	List<MasRank> findByStatus(String status);
	List<MasRank> findByServiceIdAndStatusOrderByRankId(Long serviceId,String status);
	
	MasRank findByIafAcRankIdAndStatus(String iafAcRankId,String status);

}
