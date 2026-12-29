package in.iaf.database.awamss.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.MasIdealWt;

@Repository
public interface MasIdealWtJpaRepository extends JpaRepository<MasIdealWt, Long> {

	MasIdealWt findByAgeAndHeightInCm(int age, int height);

}
