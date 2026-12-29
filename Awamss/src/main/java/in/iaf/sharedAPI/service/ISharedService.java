package in.iaf.sharedAPI.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import in.iaf.database.awamss.entity.IafacPers;

/**
 * @author Shubham Gupta
 *
 */

@Service
public interface ISharedService {

	Map<String, Object> getUserHospitals(String username);

	boolean isLoggedIn(String username);

	List<IafacPers> personal(Long serviveNo);

}
