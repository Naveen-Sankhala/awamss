package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.InvTemplateDetail;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface InvTemplateDetailJpaRepository extends JpaRepository<InvTemplateDetail, Long>{


	List<InvTemplateDetail> findByInvTemplateHeaderHeaderId(long headerId);

	void deleteByInvTemplateHeaderHeaderId(Long headerId);

	/*
	 * @Query("Select A From InvTemplateDetail A where A.headerId=:headerId")
	 * List<InvTemplateDetail> findByHeaderId(@Param("headerId") int headerId);
	 */
}
