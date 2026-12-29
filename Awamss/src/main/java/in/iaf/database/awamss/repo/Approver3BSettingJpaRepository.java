package in.iaf.database.awamss.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.Approver3BSetting;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface Approver3BSettingJpaRepository extends JpaRepository<Approver3BSetting, Long>{

	Approver3BSetting findByHospitalId(long hospitalId);

}
