package in.iaf.admin.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import in.iaf.database.awamss.entity.InvTemplateHeader;
import in.iaf.database.awamss.entity.MasBranchTrade;
import in.iaf.database.awamss.entity.MasRank;
import in.iaf.database.awamss.entity.MasUnit;
import in.iaf.database.awamss.entity.Menus;
import in.iaf.database.awamss.entity.Patient;
import in.iaf.database.awamss.entity.UserLog;
import in.iaf.database.awamss.entity.Users;

/**
 * @author Shubham Gupta
 *
 */

@Service
public interface IAdminDao {
	
	boolean createMenu(Menus menu);

	boolean deleteMenu(Long menuId);

	boolean createInvTemplate(InvTemplateHeader invHeader);

	InvTemplateHeader getInvTemplateHeader(Long headerId);

	boolean deleteInvTemplate(Long headerId);

	boolean delInvTemplateDetail(Long headerId);

	Patient getUsersDetailByServiceNo(String loginName) ;

	boolean isUserCurrentlyWorking(String loginName) throws Exception;

	boolean saveUser(Users users);
	
	List<Long> getMappedUnits(long hospitalId);

	boolean unitsMapping(ArrayList<Long> unitIds, long hospitalId);

	boolean dentalHospitalMapping(Long dentalHospitalId, long hospitalId, long userId);

	Long getMappedDentalHospital(long hospitalId);

	List<Patient> getPatientHinNoDetails(Long serviceStatusId,Long serviceId,String serviceNo);

	Patient getPatientDeatilByPatientId(Long patientId);
	
	boolean savePatient(Patient patient);
	
	Users loadUserByUsername(String username);

	boolean deleteUserHospitalRoles(Long userId);

	List<UserLog> getLoginDetails(String serviceNo);

	List<Long> getLocalAdminRoles();

	List<Patient> getPatientDetail(String servicenumber);

	MasUnit getMasUnitIdIafacUnitId(String afrounitid);

	MasRank getMasRankIdIafAcRankId(String rankid);

	MasBranchTrade getBtIdIafacTradeId(String branchtradeid);

	boolean savePatient(List<Patient> patient);

	
}
