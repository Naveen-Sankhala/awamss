package in.iaf.database.awamss.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.InvestigationSetting;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface InvestigationSettingJpaRepository extends JpaRepository<InvestigationSetting, Long>{

}
