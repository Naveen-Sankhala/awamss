package in.iaf.mednet.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.iaf.database.mednet.entity.IafacCovidData;
import in.iaf.database.mednet.repo.IafacCovidDataRepo;

/**
 * @author Shubham Gupta
 *
 */

@Service
public class MednetDao implements IMednetDao {

	@Autowired
	private IafacCovidDataRepo iafacCovidDataRepo;

	@Override
	public IafacCovidData getCovidData(Long id) {
		Optional<IafacCovidData> findFirst = iafacCovidDataRepo.findById(id);
		return findFirst.get();
	}

	@Override
	public boolean saveIafacData(List<IafacCovidData> iafacCovidDataList) {
		return iafacCovidDataRepo.saveAll(iafacCovidDataList) != null;
	}
	
	

}
