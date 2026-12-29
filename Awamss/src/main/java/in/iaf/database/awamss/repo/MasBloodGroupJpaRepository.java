package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasBloodGroup;

@Repository
public interface MasBloodGroupJpaRepository extends JpaRepository<MasBloodGroup, Long> {
	
	List<MasBloodGroup> findByStatusOrderByBloodGroupName(String status);
	
	MasBloodGroup findByBloodGroupCodeAndStatus(String code ,String status);

}
