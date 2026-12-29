package in.iaf.sharedAPI.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.iaf.database.awamss.entity.IafacPers;
import in.iaf.database.awamss.entity.MasHospital;
import in.iaf.database.awamss.entity.UserHospitals;
import in.iaf.database.awamss.repo.IafacPersJpaRepository;
import in.iaf.database.awamss.repo.UserHospitalsJpaRepository;
import in.iaf.database.awamss.repo.UserLogJpaRepository;
import in.iaf.database.awamss.repo.UsersJpaRepository;

/**
 * @author Shubham Gupta
 *
 */

@Service
public class SharedDao implements ISharedDao {
	
	@Autowired
	private UserHospitalsJpaRepository userHospitalsJpaRepo;
	
	@Autowired
	private UsersJpaRepository masUserJpaRepo;
	
	@Autowired
	private UserLogJpaRepository userLogJpaRepo;
	
	@Autowired
	private IafacPersJpaRepository iafacPersJpaRepo;
	
	@Override
	public List<MasHospital> getUserHospitals(String username) throws Exception{
		List<MasHospital> hospitalList=new ArrayList<MasHospital>();
		
		List<UserHospitals> list = userHospitalsJpaRepo.findByUsersUserId(
				masUserJpaRepo.findByUsername(username).get(0).getUserId());
		
		for (UserHospitals userHospitals : list)
			hospitalList.add(userHospitals.getMasHospital());
		
		return hospitalList;
	}

	@Override
	public boolean isLoggedIn(String username) throws Exception {
		boolean result = false;

		switch(userLogJpaRepo.isLoggedIn(username))	{

		case '0':
			result= false;
			break;
		case '1':
			result= true;
			break;
		}
		return result;
	}

	@Override
	public List<IafacPers> personal(Long serviveNo) {
		return iafacPersJpaRepo.findByServicenumber(serviveNo);
	}

}
