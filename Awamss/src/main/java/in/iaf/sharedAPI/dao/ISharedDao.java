package in.iaf.sharedAPI.dao;

import java.util.List;

import org.springframework.stereotype.Service;

import in.iaf.database.awamss.entity.IafacPers;
import in.iaf.database.awamss.entity.MasHospital;

/**
 * @author Shubham Gupta
 *
 */

@Service
public interface ISharedDao {

	List<MasHospital> getUserHospitals(String username) throws Exception;

	boolean isLoggedIn(String username)  throws Exception;

	List<IafacPers> personal(Long serviveNo);

}
