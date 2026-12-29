package in.iaf.mednet.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.iaf.mednet.bo.IafacCovidDataBo;

/**
 * @author Shubham Gupta
 *
 */

@Service
public interface IMednetService {

	boolean saveIafacData(List<IafacCovidDataBo> iafacCovidDataBo);
	
}
