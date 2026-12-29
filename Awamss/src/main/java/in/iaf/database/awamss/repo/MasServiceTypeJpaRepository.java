package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasServiceType;

@Repository
public interface MasServiceTypeJpaRepository extends JpaRepository<MasServiceType, Long> {
	
	List<MasServiceType> findByStatusOrderByServiceStatusName(String status);

}
