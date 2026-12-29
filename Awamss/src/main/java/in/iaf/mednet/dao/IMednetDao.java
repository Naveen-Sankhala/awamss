package in.iaf.mednet.dao;

import java.util.List;

import org.springframework.stereotype.Service;

import in.iaf.database.mednet.entity.IafacCovidData;

/**
 * @author Shubham Gupta
 *
 */

@Service
public interface IMednetDao {

	IafacCovidData getCovidData(Long id);

	boolean saveIafacData(List<IafacCovidData> iafacCovidDataList);
}
