package in.iaf.admin.service;

import java.util.ArrayList;
import java.util.List;


import org.springframework.stereotype.Service;

import in.iaf.admin.bo.IafAcPatientRegisterBo;
import in.iaf.admin.bo.InvTempBo;
import in.iaf.admin.bo.PatientRegistrationBo;
import in.iaf.admin.bo.UpdatedPatientInfoBo;
import in.iaf.admin.bo.UserBO;
import in.iaf.database.awamss.entity.UserLog;
import in.iaf.jwt.resource.MenuBo;
import in.iaf.medicalExam.bo.HinNoDetailsBo;

/**
 * @author Shubham Gupta
 *
 */

@Service
public interface IAdminService {

	boolean createMenu(MenuBo menuBo, long userId);
	boolean deleteMenu(Long menuId);
	boolean createInvTemplate(InvTempBo invTempBo, long userId, long hospitalId);
	boolean updateInvTemplate(long headerId, ArrayList<Long> investigationIds, long userId);
	boolean deleteInvTemplate(Long headerId);
	UserBO getUsersDetail(String loginName, long hospitalId, String hospitalType);
	boolean createNewUser(UserBO userBO, long userId, long hospitalId, String hospitalType);
	Boolean isUserCurrentlyWorking(String loginName);
	boolean unitsMapping(ArrayList<Long> unitIds, long hospitalId);
	List<Long> getMappedUnits(long hospitalId);
	boolean dentalHospitalMapping(Long dentalHospitalId, long hospitalId, long userId);
	Long getMappedDentalHospital(long hospitalId);
	List<HinNoDetailsBo> getPatientHinNoDetails(Long serviceStatusId,Long serviceId,String serviceNo);
	PatientRegistrationBo getPatientDeatilByPatientId(Long patientId);
	boolean patientRegistration(PatientRegistrationBo patientRegBo, long userId, long hospitalId);
	boolean updateUser(UserBO userBO, Long userId, Long hospitalId, String hospitalType);
	List<UserLog> getLoginDetails(String serviceNo);
	UpdatedPatientInfoBo updatePatientIAFACInfo(IafAcPatientRegisterBo iafAcPatientRegisterBo);
	
}
