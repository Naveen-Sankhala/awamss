package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasOccation;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MasOccationJpaRepository extends JpaRepository<MasOccation, Long>{
	List<MasOccation> findByOccationType(String occationType);

	List<MasOccation> findByOccationTypeAndStatus(String sType, String Status);
	
}
