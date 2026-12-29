package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasService;

@Repository
public interface MasServiceJpaRepository extends JpaRepository<MasService, Long> {
	
	List<MasService> findByStatusOrderByServiceName(String status);

}
