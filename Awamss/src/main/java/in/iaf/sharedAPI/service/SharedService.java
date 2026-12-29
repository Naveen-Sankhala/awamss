package in.iaf.sharedAPI.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.iaf.database.awamss.entity.IafacPers;
import in.iaf.database.awamss.entity.MasHospital;
import in.iaf.sharedAPI.bo.UserHospitalsBO;
import in.iaf.sharedAPI.dao.ISharedDao;
import in.iaf.util.NotFoundException;
import in.iaf.util.ObjectMapperUtils;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Shubham Gupta
 *
 */

@Slf4j
@Service
public class SharedService implements ISharedService{
	
	@Autowired
	private ISharedDao iSharedDao;
	
	@Override
	public Map<String, Object> getUserHospitals(String username) {
		List<UserHospitalsBO> userHospitalsBO = null;
		List<MasHospital> userHospitals = null;
		Map<String, Object> response = new HashMap<>();
		try {
			userHospitals = iSharedDao.getUserHospitals(username);
			userHospitalsBO=ObjectMapperUtils.mapAll(userHospitals, UserHospitalsBO.class);
			response.put("userHospitalsBO", userHospitalsBO);
			response.put("isLoggedIn", isLoggedIn(username));
		}catch (Exception e) {
			throw new NotFoundException(String.format("'%s' USER NOT FOUND", username));
		}
		return response;
	}

	@Override
	public boolean isLoggedIn(String username) {
		boolean result = false;
		try {
			result=iSharedDao.isLoggedIn(username);
		}catch(Exception e) {
			log.info("User first time login in Awamss");
		}
		return result;
	}

	@Override
	public List<IafacPers> personal(Long serviveNo) {
		List<IafacPers> iafacPers= iSharedDao.personal(serviveNo);
		if(iafacPers== null)
			throw new NotFoundException("No Record Found...!!!");
		
		return iafacPers;
	}

}
