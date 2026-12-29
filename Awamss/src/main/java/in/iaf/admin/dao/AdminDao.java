package in.iaf.admin.dao;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import in.iaf.database.awamss.entity.DentalHospitalMapping;
import in.iaf.database.awamss.entity.InvTemplateHeader;
import in.iaf.database.awamss.entity.MasBranchTrade;
import in.iaf.database.awamss.entity.MasRank;
import in.iaf.database.awamss.entity.MasUnit;
import in.iaf.database.awamss.entity.Menus;
import in.iaf.database.awamss.entity.Patient;
import in.iaf.database.awamss.entity.UserLog;
import in.iaf.database.awamss.entity.Users;
import in.iaf.database.awamss.repo.DentalHospitalMappingJpaRepository;
import in.iaf.database.awamss.repo.InvTemplateDetailJpaRepository;
import in.iaf.database.awamss.repo.InvTemplateHeaderJpaRepository;
import in.iaf.database.awamss.repo.MasBranchTradeJpaRepository;
import in.iaf.database.awamss.repo.MasRankJpaRepository;
import in.iaf.database.awamss.repo.MasRoleJpaRepository;
import in.iaf.database.awamss.repo.MasUnitJpaRepository;
import in.iaf.database.awamss.repo.MenusJpaRepository;
import in.iaf.database.awamss.repo.PatientJpaRepository;
import in.iaf.database.awamss.repo.UserHospitalsJpaRepository;
import in.iaf.database.awamss.repo.UserLogJpaRepository;
import in.iaf.database.awamss.repo.UserRolesJpaRepository;
import in.iaf.database.awamss.repo.UsersJpaRepository;

/**
 * @author Shubham Gupta
 *
 */

@Service
public class AdminDao implements IAdminDao{
	
	private final Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@PersistenceContext
	@Autowired
	private EntityManager em;
	
	@Autowired
	private MenusJpaRepository menusJpaRepo;
	
	@Autowired
	private InvTemplateHeaderJpaRepository invTemplateHeaderJpaRepo;
	
	@Autowired
	private InvTemplateDetailJpaRepository invTemplateDetailJpaRepo;
	
	@Autowired
	private PatientJpaRepository patientJpaRepo;
	
	@Autowired
	private UsersJpaRepository usersJpaRepo;
	
	@Autowired
	private MasUnitJpaRepository masUnitJpaRepo;
	
	@Autowired
	private DentalHospitalMappingJpaRepository dentalHospitalMappingJpaRepo;
	
	@Autowired
	private UserRolesJpaRepository userRolesJpaRepo;
	
	@Autowired
	private UserHospitalsJpaRepository userHospitalsJpaRepo;
	
	@Autowired
	private UserLogJpaRepository userLogJpaRepo;
	
	@Autowired
	private MasRoleJpaRepository masRoleJpaRepo;
	
	@Autowired
	private MasUnitJpaRepository masUnitJpaRepository;
	
	@Autowired
	private MasRankJpaRepository masRankJpaRepository;
	
	@Autowired
	private MasBranchTradeJpaRepository masBranchTradeJpaRepository;

	@Override
	public boolean createMenu(Menus menu) {
		if(menu.getMenuOrder()==null || menu.getMenuOrder()==0) {
			int orderNo = menusJpaRepo.getMaxOrderId();
			menu.setMenuOrder(orderNo+1);
		}
		return menusJpaRepo.save(menu) != null;
	}

	@Override
	public boolean deleteMenu(Long menuId) {
		menusJpaRepo.deleteById(menuId);
		return true;
	}

	@Override
	public boolean createInvTemplate(InvTemplateHeader invHeader) {
		return invTemplateHeaderJpaRepo.save(invHeader) != null;
	}

	@Override
	public InvTemplateHeader getInvTemplateHeader(Long headerId) {
		return invTemplateHeaderJpaRepo.findByHeaderId(headerId);
	}

	@Override
	public boolean deleteInvTemplate(Long headerId) {
		invTemplateHeaderJpaRepo.deleteByHeaderId(headerId);
		return true;
	}

	@Override
	public boolean delInvTemplateDetail(Long headerId) {
		invTemplateDetailJpaRepo.deleteByInvTemplateHeaderHeaderId(headerId);
		return true;
	}
	
	@Override
	public boolean isUserCurrentlyWorking(String loginName) throws Exception {
		
		List<Users> masUserList = usersJpaRepo.findByUsername(loginName);
		Optional<Users> findFirst = masUserList.stream()
				.filter(user -> user.getUsername().equals(loginName)).findFirst();

		return findFirst.isPresent();
	}
	
	@Override
	public Patient getUsersDetailByServiceNo(String loginName) {
		 return patientJpaRepo.findByPatientServiceNoAndStatusAndMasRelationRelationCode(loginName,"Y","06").get(0);
	}
	
	@Override
	public boolean saveUser(Users users) {
		return usersJpaRepo.save(users) !=null;
	}
	
	@Override
	public List<Long> getMappedUnits(long hospitalId) {
		List<Long> mappedUnitList=new ArrayList<>();
		List<MasUnit> unitList=masUnitJpaRepo.findByStatusAndHospitalIdOrderByUnitNameAsc("Y",hospitalId);
		unitList.forEach(elem ->{
			mappedUnitList.add(elem.getUnitId());
			});
		 return mappedUnitList;
	}
	
	@Override
	public boolean unitsMapping(ArrayList<Long> unitIdsList, long hospitalId) {
		boolean result=false;
		String sSql="",unitIds="";
		int countUpdated =0;
		unitIds=unitIdsList.stream().map(String::valueOf).collect(Collectors.joining(","));
		
		sSql="Update Mas_Unit set HOSPITAL_ID=null Where HOSPITAL_ID="+hospitalId;
		em.createNativeQuery(sSql).executeUpdate();
		
		sSql="Update Mas_Unit set HOSPITAL_ID="+hospitalId+" Where UNIT_ID in ("+unitIds+")";
		logger.info("Method:: unitsMapping-> Sql is :: "+sSql);

		countUpdated =em.createNativeQuery(sSql).executeUpdate();
		if(countUpdated>0) {
			result=true;
		}
		return result;
	}

	@Override
	public boolean dentalHospitalMapping(Long dentalHospitalId, long hospitalId, long userId) {
		DentalHospitalMapping dentalHospitalMapping=null;
		dentalHospitalMapping=dentalHospitalMappingJpaRepo.findByHospitalId(hospitalId);
		if(dentalHospitalMapping!=null) {
			dentalHospitalMapping.setLastChgBy(userId);
		}else {
			dentalHospitalMapping=new DentalHospitalMapping();
			dentalHospitalMapping.setCreatedBy(userId);
			dentalHospitalMapping.setHospitalId(hospitalId);
		}
		dentalHospitalMapping.setDentalHospitalId(dentalHospitalId);
		return dentalHospitalMappingJpaRepo.save(dentalHospitalMapping)!=null;
	}

	@Override
	public Long getMappedDentalHospital(long hospitalId){
		return dentalHospitalMappingJpaRepo.findByHospitalId(hospitalId).getDentalHospitalId();
	}


	@Override
	public List<Patient> getPatientHinNoDetails(Long serviceStatusId,Long serviceId,String serviceNo){
		return patientJpaRepo.findByPatientServiceNoAndServiceIdAndServiceStatusIdAndStatus(serviceNo, serviceId, serviceStatusId, "Y");
	}

	@Override
	public Patient getPatientDeatilByPatientId(Long patientId){
		return patientJpaRepo.findByPatientIdAndStatus(patientId, "Y");
	}
	
	@Override
	public boolean savePatient(Patient patient){
		return patientJpaRepo.save(patient) !=null;
	}
	
	@Override
	public Users loadUserByUsername(String username) {
		Optional<Users> findFirst = usersJpaRepo.findByUsername(username).stream()
				.filter(user -> user.getUsername().equals(username)).findFirst();

		if (!findFirst.isPresent()) {
			return null;
		}
		return findFirst.get();
	}

	@Override
	public boolean deleteUserHospitalRoles(Long userId) {
		userRolesJpaRepo.deleteByUsersUserId(userId);
		userHospitalsJpaRepo.deleteByUsersUserId(userId);
		return true;
	}

	@Override
	public List<UserLog> getLoginDetails(String serviceNo) {
		return userLogJpaRepo.findByServiceNo(serviceNo);
	}
	
	@Override
	public List<Long> getLocalAdminRoles() {
		Pageable paging = PageRequest.of(0, 100, Sort.by("roleName"));
		return masRoleJpaRepo.findByStatusAndRoleCodeIn("Y", Arrays.asList("LA","MA","MO","SMO","MOMB1","MOMB2","POMB"),paging)
				.stream().map(map -> map.getRoleId()).collect(Collectors.toList());
	}

	@Override
	public List<Patient> getPatientDetail(String servicenumber) {
		return patientJpaRepo.findByPatientServiceNoAndStatus(servicenumber, "Y");
	}

	@Override
	public MasUnit getMasUnitIdIafacUnitId(String afrounitid) {
		return masUnitJpaRepository.findByIafacUnitIdAndStatus(afrounitid,"Y");
	}

	@Override
	public MasRank getMasRankIdIafAcRankId(String rankid) {
		return  masRankJpaRepository.findByIafAcRankIdAndStatus(rankid, "Y") ;
	}

	@Override
	public MasBranchTrade getBtIdIafacTradeId(String branchtradeid) {
		return masBranchTradeJpaRepository.findByIafacTradeIdAndStatus(branchtradeid, "Y");
	}

	@Override
	public boolean savePatient(List<Patient> patient) {
		return patientJpaRepo.saveAll(patient) !=null;
	}


}
