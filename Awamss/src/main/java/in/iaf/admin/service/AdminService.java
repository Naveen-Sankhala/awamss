package in.iaf.admin.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import in.iaf.admin.bo.HospitalRoleBO;
import in.iaf.admin.bo.IafAcPatientRegisterBo;
import in.iaf.admin.bo.InvTempBo;
import in.iaf.admin.bo.PatientRegistrationBo;
import in.iaf.admin.bo.UpdatedPatientInfoBo;
import in.iaf.admin.bo.UserBO;
import in.iaf.admin.dao.IAdminDao;
import in.iaf.database.awamss.entity.DentalHospitalMapping;
import in.iaf.database.awamss.entity.InvTemplateDetail;
import in.iaf.database.awamss.entity.InvTemplateHeader;
import in.iaf.database.awamss.entity.MasBranchTrade;
import in.iaf.database.awamss.entity.MasRank;
import in.iaf.database.awamss.entity.MasUnit;
import in.iaf.database.awamss.entity.Menus;
import in.iaf.database.awamss.entity.Patient;
import in.iaf.database.awamss.entity.RoleMenus;
import in.iaf.database.awamss.entity.UserHospitals;
import in.iaf.database.awamss.entity.UserLog;
import in.iaf.database.awamss.entity.UserRoles;
import in.iaf.database.awamss.entity.Users;
import in.iaf.jwt.resource.MenuBo;
import in.iaf.medicalExam.bo.HinNoDetailsBo;
import in.iaf.util.EntityNotFoundException;
import in.iaf.util.NotFoundException;
import in.iaf.util.ObjectMapperUtils;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Shubham Gupta
 *
 */

@Slf4j
@Service
public class AdminService implements IAdminService{

	@Autowired
	private IAdminDao iAdminDao;
	
	@Autowired
	private MessageSource messageSource; 

	@Override
	@Transactional
	public boolean createMenu(MenuBo menuBo, long userId) {
		List<RoleMenus> roleMenusList=null;
		Menus menu=ObjectMapperUtils.map(menuBo, Menus.class);
		menu.setStatus("Y");
		log.info("Menu Create For ::"+menu.getTitle());
		roleMenusList=new ArrayList<RoleMenus>();
		for(int i=0;i<menuBo.getRoleIds().length;i++) {
			RoleMenus roleMenu=new RoleMenus();

			roleMenu.setMenus(menu);
			roleMenu.setRoleId((menuBo.getRoleIds()[i]).longValue());
			roleMenu.setStatus("Y");
			roleMenu.setCreatedBy(userId);

			roleMenusList.add(roleMenu);
		}
		menu.setRoleMenusList(roleMenusList);
		return iAdminDao.createMenu(menu);
	}

	@Override
	@Transactional
	public boolean deleteMenu(Long menuId) {
		return iAdminDao.deleteMenu(menuId);
	}

	@Override
	@Transactional
	public boolean createInvTemplate(InvTempBo invTempBo, long userId, long hospitalId) {
		InvTemplateHeader invHeader = new InvTemplateHeader();
		invHeader.setHospitalId(hospitalId);
		invHeader.setCreatedBy(userId);
		invHeader.setLastChangedBy(userId);
		invHeader.setStatus("Y");
		invHeader.setTemplateName(invTempBo.getTemplateName());

		List<InvTemplateDetail> invTemplateDetailList=null;

		invTemplateDetailList=invTempBo.getInvestigationIds().stream()
				.map(detail -> new InvTemplateDetail(detail, "Y", invHeader)).collect(Collectors.toList());

		invHeader.setInvTemplateDetailList(invTemplateDetailList);

		return iAdminDao.createInvTemplate(invHeader);
	}

	@Override
	@Transactional
	public boolean updateInvTemplate(long headerId, ArrayList<Long> investigationIds, long userId) {
		boolean result=false;
		InvTemplateHeader invHeader =iAdminDao.getInvTemplateHeader(headerId);
		if(invHeader==null) 
			throw new EntityNotFoundException(InvTemplateHeader.class, "headerId", String.valueOf(headerId));

		boolean isDelete=iAdminDao.delInvTemplateDetail(invHeader.getHeaderId());
		if(isDelete){
			invHeader.setLastChangedBy(userId);
			invHeader.setInvTemplateDetailList(null);
			List<InvTemplateDetail> invTemplateDetailList=null;
			InvTemplateHeader addHeader =invHeader;
			invTemplateDetailList=investigationIds.stream()
					.map(detail -> new InvTemplateDetail(detail, "Y", addHeader)).collect(Collectors.toList());

			invHeader.setInvTemplateDetailList(invTemplateDetailList);
			result=iAdminDao.createInvTemplate(invHeader);
		}
		return result;
	}

	@Override
	@Transactional
	public boolean deleteInvTemplate(Long headerId) {
		return iAdminDao.deleteInvTemplate(headerId);
	}
	
	@Override
	public Boolean isUserCurrentlyWorking(String loginName) {
		Boolean isWorking=false;
		try {
			isWorking= iAdminDao.isUserCurrentlyWorking(loginName);
		}
		catch (Exception e) {
			log.error("Error Occured : ", e);
		}
		return isWorking;
	}
	@Override
	public UserBO getUsersDetail(String loginName, long hospitalId, String hospitalType) {
		UserBO user=null;

		Users users = iAdminDao.loadUserByUsername(loginName);
		if(users==null) {
			Patient patient = iAdminDao.getUsersDetailByServiceNo(loginName);
			if(patient == null) 
				throw new EntityNotFoundException(Patient.class, "loginName", String.valueOf(loginName));
			else {
				user=new UserBO();
				user.setLoginName(patient.getPatientName());
				user.setPatientId(patient.getPatientId());
				user.setUserName(patient.getPatientServiceNo());
			}
			return user;
		}
		else {
			if(!users.getUserHospitals().stream().filter(usr->usr.getHospitalId().equals(hospitalId)).findAny().isPresent() && !hospitalType.equalsIgnoreCase("Q"))
				throw new AccessDeniedException("Access is denied...!!!");
				
			user=new UserBO();
			user.setLoginName(users.getLoginName());
			user.setPatientId(users.getPatientId());
			user.setUserName(users.getUsername());
			user.setEmailAddress(users.getEmailAddress());

			List<HospitalRoleBO> hospitalRoleBOList = new ArrayList<HospitalRoleBO>();
			if(users.getUserRoleList()!=null && !users.getUserRoleList().isEmpty()) {
				List<UserRoles> list= users.getUserRoleList().stream().sorted((roleList1,roleList2) -> roleList1.getHospitalId().compareTo(roleList2.getHospitalId())).collect(Collectors.toList());

				long newId=0;
				long oldId=0;
				List<Long> roleList=null;

				for (UserRoles userRole : list) {

					newId=userRole.getHospitalId();

					if(oldId!=newId) {

						if(oldId!=0) {
							hospitalRoleBOList.add(new HospitalRoleBO(oldId,roleList));
						}
						roleList=new ArrayList<Long>();
						oldId=userRole.getHospitalId();
					}
					roleList.add(userRole.getRoleId());
				}
				hospitalRoleBOList.add(new HospitalRoleBO(oldId,roleList));
				user.setRolesHospitalList(hospitalRoleBOList);
			}
			else if(users.getUserHospitals()!=null && !users.getUserHospitals().isEmpty()) {
				hospitalRoleBOList=users.getUserHospitals().stream().map(map-> new HospitalRoleBO(map.getHospitalId(),null)).collect(Collectors.toList());
				user.setRolesHospitalList(hospitalRoleBOList);
			}
			return user;
		}
	}
	
	@Transactional
	@Override
	public boolean createNewUser(UserBO userBO, long userId, long hospitalId, String hospitalType) {
		List<Long> validRoleId=null;
		Users users = new Users();
		Set<UserHospitals> userHospitals = new HashSet<UserHospitals>();
		Set<UserRoles> userRoles = new HashSet<UserRoles>();
		users.setLoginName(userBO.getLoginName());
		users.setEmailAddress(userBO.getEmailAddress());
		users.setPatientId(userBO.getPatientId());
		users.setUsername(userBO.getUserName());
		users.setStatus("Y");
		users.setCreatedBy(userId);
		users.setLastChgBy(userId);
		
		if(hospitalType.equalsIgnoreCase("S"))
			validRoleId= iAdminDao.getLocalAdminRoles();

		if(userBO.getRolesHospitalList()!=null && userBO.getRolesHospitalList().size() >0 ) {
			for(HospitalRoleBO usrHospital:userBO.getRolesHospitalList()) {
				UserHospitals userHospital=new UserHospitals();
				if(usrHospital.getHospitalId()==0)
					userHospital.setHospitalId(hospitalId);
				else
					userHospital.setHospitalId(usrHospital.getHospitalId());

				userHospital.setStatus("Y");
				userHospital.setUsers(users);
				userHospital.setCreatedBy(userId);
				userHospital.setLastChangedBy(userId);
				userHospitals.add(userHospital);
			}
			users.setUserHospitals(userHospitals);
			
			for(HospitalRoleBO usrHospital:userBO.getRolesHospitalList()) {

				for(Long roleId:usrHospital.getUserRoleList()) {
					
					if(hospitalType.equalsIgnoreCase("S") && !validRoleId.contains(roleId)) {
						throw new AccessDeniedException("Access is denied...!!!");
					}
					
					UserRoles userRole=new UserRoles();
					if(usrHospital.getHospitalId()==0)
						userRole.setHospitalId(hospitalId);
					else
						userRole.setHospitalId(usrHospital.getHospitalId());

					userRole.setRoleId(roleId);
					userRole.setStatus("Y");
					userRole.setUsers(users);
					userRole.setLastChangedBy(userId);
					userRole.setCreatedBy(userId);
					userRoles.add(userRole);
				}
			}
			users.setUserRoleList(userRoles);
		}
		return iAdminDao.saveUser(users);
	}
	
	@Override
	public List<Long> getMappedUnits(long hospitalId) {
		List<Long> unitList =iAdminDao.getMappedUnits(hospitalId);
		if(unitList==null || unitList.isEmpty())
				throw new EntityNotFoundException(MasUnit.class, "hospitalId", String.valueOf(hospitalId));
		
		return unitList;
	}

	@Transactional
	@Override
	public boolean unitsMapping(ArrayList<Long> unitIds, long hospitalId) {
		return iAdminDao.unitsMapping(unitIds,hospitalId);
	}
	
	@Override
	public boolean dentalHospitalMapping(Long dentalHospitalId, long hospitalId, long userId) {
		return iAdminDao.dentalHospitalMapping(dentalHospitalId,hospitalId,userId);
	}

	@Override
	public Long getMappedDentalHospital(long hospitalId) {
		Long dentalHospital = iAdminDao.getMappedDentalHospital(hospitalId);
		if(dentalHospital==null)
			throw new EntityNotFoundException(DentalHospitalMapping.class, "hospitalId", String.valueOf(hospitalId));

		return dentalHospital;
	}

	@Override
	public List<HinNoDetailsBo> getPatientHinNoDetails(Long serviceStatusId,Long serviceId,String serviceNo) {
		List<Patient> patientList = iAdminDao.getPatientHinNoDetails(serviceStatusId,serviceId,serviceNo);
		if(patientList==null || patientList.isEmpty())
			throw new EntityNotFoundException(Patient.class, "serviceStatusId", "serviceId", "serviceNo", String.valueOf(serviceStatusId),String.valueOf(serviceId),serviceNo);

		return patientList.stream().map(patient -> new HinNoDetailsBo(patient.getPatientId(),
						(patient.getMasRelation().getRelationCode().equalsIgnoreCase("06")?patient.getMasRank().getRankName()+" ":"")+patient.getPatientName()+" ["+patient.getPatientHINNO()+"]" +" ["+patient.getMasRelation().getRelationName()+"]"))
				.collect(Collectors.toList());
	}
		
	@Override
	public PatientRegistrationBo getPatientDeatilByPatientId(Long patientId) {
		PatientRegistrationBo patientRegBo=null;
		Patient patient = iAdminDao.getPatientDeatilByPatientId(patientId);
		if(patient==null)
			throw new EntityNotFoundException(Patient.class, "patientId", String.valueOf(patientId));

		patientRegBo=ObjectMapperUtils.map(patient, PatientRegistrationBo.class);
		patientRegBo.setPatientGender(patient.getPatientGender().trim());
		patientRegBo.setPatientAddress(patient.getPatientAddress()== null?" ":patient.getPatientAddress().trim());
		return patientRegBo;
	}
	
	@Transactional
	@Override
	public boolean patientRegistration(PatientRegistrationBo patientRegBo, long userId, long hospitalId) {
		Patient patient = null;
		if(patientRegBo.getPatientId() !=null && patientRegBo.getPatientId() >0) {
			patient = iAdminDao.getPatientDeatilByPatientId(patientRegBo.getPatientId());
			if(patient==null)
				throw new EntityNotFoundException(Patient.class, "patientId", String.valueOf(patientRegBo.getPatientId()));

			patient.setPatientId(patientRegBo.getPatientId());
		}else {
			patient=new Patient();
		}
		patient.setServiceStatusId(patientRegBo.getServiceStatusId());
		patient.setServiceId(patientRegBo.getServiceId());
		patient.setPatientServiceNo(patientRegBo.getPatientServiceNo());
		patient.setRelationId(patientRegBo.getRelationId());
		patient.setRankId(patientRegBo.getRankId());
		patient.setPatientName(patientRegBo.getPatientName());
		patient.setBtId(patientRegBo.getBtId());
		patient.setUnitId(patientRegBo.getUnitId());
		patient.setBloodGroupId(patientRegBo.getBloodGroupId());
		patient.setTypeOfComm(patientRegBo.getTypeOfComm());
		patient.setPatientDOB(patientRegBo.getPatientDOB());
		patient.setPatientDOC(patientRegBo.getPatientDOC());
		patient.setPatientContactNo(patientRegBo.getPatientContactNo());
		patient.setPatientAddress(patientRegBo.getPatientAddress());
		patient.setPatientGender(patientRegBo.getPatientGender());
		patient.setIsAirCrew(patientRegBo.getIsAirCrew());
		patient.setStatus("Y");

		return iAdminDao.savePatient(patient);
	}

	@Transactional
	@Override
	public boolean updateUser(UserBO userBO, Long userId, Long hospitalId, String hospitalType) {
		List<Long> validRoleId=null;
		Users users = iAdminDao.loadUserByUsername(userBO.getUserName());
		if(users==null)
			throw new EntityNotFoundException(Users.class, "UserName", String.valueOf(userBO.getUserName()));

		if(iAdminDao.deleteUserHospitalRoles(users.getUserId())) {
			if(hospitalType.equalsIgnoreCase("S"))
				validRoleId= iAdminDao.getLocalAdminRoles();
			
			Set<UserHospitals> userHospitals = new HashSet<UserHospitals>();
			Set<UserRoles> userRoles = new HashSet<UserRoles>();

			users.setLastChgBy(userId);

			if(userBO.getRolesHospitalList()!=null && userBO.getRolesHospitalList().size() >0 ) {
				for(HospitalRoleBO usrHospital:userBO.getRolesHospitalList()) {
					UserHospitals userHospital=new UserHospitals();
					if(usrHospital.getHospitalId()==0)
						userHospital.setHospitalId(hospitalId);
					else
						userHospital.setHospitalId(usrHospital.getHospitalId());

					userHospital.setStatus("Y");
					userHospital.setUsers(users);
					userHospital.setCreatedBy(userId);
					userHospital.setLastChangedBy(userId);
					userHospitals.add(userHospital);
				}
				users.setUserHospitals(userHospitals);
				for(HospitalRoleBO usrHospital:userBO.getRolesHospitalList()) {

					for(Long roleId:usrHospital.getUserRoleList()) {
						if(hospitalType.equalsIgnoreCase("S") && !validRoleId.contains(roleId)) {
							throw new AccessDeniedException("Access is denied...!!!");
						}
						UserRoles userRole=new UserRoles();
						if(usrHospital.getHospitalId()==0)
							userRole.setHospitalId(hospitalId);
						else
							userRole.setHospitalId(usrHospital.getHospitalId());

						userRole.setRoleId(roleId);
						userRole.setStatus("Y");
						userRole.setUsers(users);
						userRole.setLastChangedBy(userId);
						userRole.setCreatedBy(userId);
						userRoles.add(userRole);
					}
				}
				users.setUserRoleList(userRoles);
			}
			return iAdminDao.saveUser(users);
		}
		return false;
	}

	@Override
	public List<UserLog> getLoginDetails(String serviceNo) {
		List<UserLog> logList = iAdminDao.getLoginDetails(serviceNo);
		if(logList==null || logList.isEmpty())
			throw new EntityNotFoundException(UserLog.class, "serviceNo", String.valueOf(serviceNo));
		
		return logList;
	}

	@Override
	public UpdatedPatientInfoBo updatePatientIAFACInfo(IafAcPatientRegisterBo iafAcPatientRegisterBo) {
		boolean result=false;
		List<Patient> patientList = iAdminDao.getPatientDetail(iafAcPatientRegisterBo.getServicenumber().trim());
		if(patientList == null || patientList.isEmpty()) {
			throw new NotFoundException(String.format(messageSource.getMessage("14", null, LocaleContextHolder.getLocale()),iafAcPatientRegisterBo.getServicenumber()));
		}
		UpdatedPatientInfoBo updatedPatientInfoBo = new UpdatedPatientInfoBo();
		Patient personal=null;
		//MasUnit masUnit= null;
		List<Patient> updatePatient = new ArrayList<Patient>();
		MasUnit masUnit = iAdminDao.getMasUnitIdIafacUnitId(iafAcPatientRegisterBo.getAfrounitid());
		MasRank masRank = iAdminDao.getMasRankIdIafAcRankId(iafAcPatientRegisterBo.getRankid());
		MasBranchTrade  masBranchTrade  = iAdminDao.getBtIdIafacTradeId(iafAcPatientRegisterBo.getBranchtradeid());
		for(Patient patient:patientList) {
			personal= iAdminDao.getPatientDeatilByPatientId(patient.getPatientId());

			if(!patient.getPatientName().equals(iafAcPatientRegisterBo.getFirstname().trim())) {
				personal.setPatientName(iafAcPatientRegisterBo.getFirstname().trim());
				updatedPatientInfoBo.setFirstname(true);
			}
			if(patient.getPatientDOB().compareTo(iafAcPatientRegisterBo.getDob()) != 0 && patient.getMasRelation().getRelationCode().equalsIgnoreCase("06")) {
				personal.setPatientDOB(iafAcPatientRegisterBo.getDob());
				updatedPatientInfoBo.setDob(true);
			}
			if(!patient.getPatientGender().equalsIgnoreCase(iafAcPatientRegisterBo.getGender().trim())) {
				personal.setPatientGender(iafAcPatientRegisterBo.getGender());
				updatedPatientInfoBo.setGender(true);
			}

			if(patient.getRankId() != masRank.getRankId()) {
				personal.setRankId(masRank.getRankId());
				updatedPatientInfoBo.setRankid(true);
			}
			if(patient.getUnitId() != masUnit.getUnitId()) {
				personal.setUnitId(masUnit.getUnitId());
				updatedPatientInfoBo.setAfrounitid(true);
			}
			if(patient.getBtId() != masBranchTrade.getBtId()) {
				personal.setBtId(masBranchTrade.getBtId());
				updatedPatientInfoBo.setBranchtradeid(true);
			}
			if(iafAcPatientRegisterBo.getAviationstatus() !=null && !iafAcPatientRegisterBo.getAviationstatus().equalsIgnoreCase("")) {
				if(iafAcPatientRegisterBo.getAviationstatus() == "Y") {
					personal.setIsAirCrew(true);
				}else {
					personal.setIsAirCrew(false);
				}
				
				updatedPatientInfoBo.setAviationstatus(true);
			}
			if( patient.getPatientChksuffix() !=null &&(!patient.getPatientChksuffix().equalsIgnoreCase(iafAcPatientRegisterBo.getChksuffix()))) {
				personal.setPatientChksuffix(iafAcPatientRegisterBo.getChksuffix());
				updatedPatientInfoBo.setChksuffix(true);
			}
			if(patient.getPatientDOC() != null &&(patient.getPatientDOC().compareTo(iafAcPatientRegisterBo.getDoc()) !=0)) {
				personal.setPatientDOC(iafAcPatientRegisterBo.getDoc());
				updatedPatientInfoBo.setDoc(true);
			}
			if(patient.getPatientAddress() !=null && (!patient.getPatientAddress().equalsIgnoreCase(iafAcPatientRegisterBo.getPermanentaddress()))) {
				personal.setPatientAddress(iafAcPatientRegisterBo.getPermanentaddress());
				updatedPatientInfoBo.setPermanentaddress(true);
			}
			if(patient.getPatientContactNo() !=null &&(!patient.getPatientContactNo().equalsIgnoreCase(iafAcPatientRegisterBo.getPhone_no())) && patient.getMasRelation().getRelationCode().equalsIgnoreCase("06")) {
				personal.setPatientContactNo(iafAcPatientRegisterBo.getPhone_no());
				updatedPatientInfoBo.setPhone_no(true);
			}
			if(patient.getPatientAadharNo() !=null && (patient.getPatientAadharNo() != iafAcPatientRegisterBo.getAadhaar()) && patient.getMasRelation().getRelationCode().equalsIgnoreCase("06")) {
				personal.setPatientAadharNo(iafAcPatientRegisterBo.getAadhaar());
				updatedPatientInfoBo.setAadhaar(true);
			}
			if(patient.getPatientPanCardNo() !=null && (!patient.getPatientPanCardNo().equalsIgnoreCase(iafAcPatientRegisterBo.getPan())) && patient.getMasRelation().getRelationCode().equalsIgnoreCase("06")) {
				personal.setPatientPanCardNo(iafAcPatientRegisterBo.getPan());
				updatedPatientInfoBo.setPan(true);
			}
			if(patient.getResidenceAddress() != null && (!patient.getResidenceAddress().equalsIgnoreCase(iafAcPatientRegisterBo.getResidenceaddress()))) {
				personal.setResidenceAddress(iafAcPatientRegisterBo.getResidenceaddress());
				updatedPatientInfoBo.setResidenceaddress(true);
			}
			updatePatient.add(personal);
		}
		result = iAdminDao.savePatient(updatePatient);
		return updatedPatientInfoBo;
	}

}
