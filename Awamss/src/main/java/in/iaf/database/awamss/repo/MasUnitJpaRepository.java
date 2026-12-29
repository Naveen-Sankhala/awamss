package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasUnit;

@Repository
public interface MasUnitJpaRepository extends JpaRepository<MasUnit, Long>{

	List<MasUnit> findByStatusOrderByUnitNameAsc(String status);
	
	List<MasUnit>  findByStatusAndHospitalIdOrderByUnitNameAsc(String status,long hospitalId);
	
	MasUnit findByIafacUnitIdAndStatus(String iafacUnitId,String status);
}
