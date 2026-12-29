package in.iaf.database.awamss.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MbTreatment;

/**
 * @author Shubham Gupta
 *
 */
@Repository
public interface MbTreatmentJpaRepository extends JpaRepository<MbTreatment, Long> {
	Optional<MbTreatment>  findById(Integer id );
}
