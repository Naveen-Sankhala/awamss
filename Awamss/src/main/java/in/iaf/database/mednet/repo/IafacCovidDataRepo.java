package in.iaf.database.mednet.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.mednet.entity.IafacCovidData;

@Repository
public interface IafacCovidDataRepo extends JpaRepository<IafacCovidData, Long> {

}
