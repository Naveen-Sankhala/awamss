package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasBranchTrade;

@Repository
public interface MasBranchTradeJpaRepository extends JpaRepository<MasBranchTrade, Long> {
	
	List<MasBranchTrade> findByStatusOrderByBtName(String status);
	
	MasBranchTrade findByIafacTradeIdAndStatus(String iafacTradeId,String status);

}
