package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.IafacPers;

@Repository
public interface IafacPersJpaRepository extends JpaRepository<IafacPers, Long> {

	List<IafacPers> findByServicenumber(Long serviveNo);

}
