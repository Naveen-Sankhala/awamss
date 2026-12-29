package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.ArObservationTrail;

@Repository
public interface ArObservationTrailJpaRepository extends JpaRepository<ArObservationTrail, Long> {

	List<ArObservationTrail> findByObservationIdOrderByTrailId(Long observationId);

}
