package in.iaf.database.awamss.repo;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasHospital;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MasHospitalJpaRepository extends JpaRepository<MasHospital,Long>{

	List<MasHospital> findByHospitalIdIn(List<MasHospital> findByUserId);

	Collection<MasHospital> findByHospitalId(long hospitalId);
	
	List<MasHospital> findByParentIdAndStatus(long parentId,String statusCode);
	
	List<MasHospital> findByStatusOrderByHospitalIdAsc(String statusCode);

	List<MasHospital> findByStatusAndHospitalTypeContainingOrderByHospitalIdAsc(String string, String type);

}
