package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.InvTemplateHeader;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface InvTemplateHeaderJpaRepository extends JpaRepository<InvTemplateHeader, Long>{

	List<InvTemplateHeader> findByHospitalIdAndStatus(long hospitalId, String c);

	InvTemplateHeader findByHeaderId(Long headerId);

	void deleteByHeaderId(Long headerId);

}
