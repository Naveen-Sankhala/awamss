package in.iaf.common.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import in.iaf.common.bo.MasInvestigationBo;
import in.iaf.database.awamss.entity.InvTemplateDetail;
import in.iaf.database.awamss.entity.InvTemplateHeader;
import in.iaf.database.awamss.entity.MasBloodGroup;
import in.iaf.database.awamss.entity.MasBranchTrade;
import in.iaf.database.awamss.entity.MasFamilyHistory;
import in.iaf.database.awamss.entity.MasHospital;
import in.iaf.database.awamss.entity.MasOccation;
import in.iaf.database.awamss.entity.MasRank;
import in.iaf.database.awamss.entity.MasRelation;
import in.iaf.database.awamss.entity.MasService;
import in.iaf.database.awamss.entity.MasServiceType;
import in.iaf.database.awamss.entity.MasUnit;
import in.iaf.database.awamss.entity.MasUom;
import in.iaf.database.awamss.entity.Menus;

/**
 * @author Shubham Gupta
 *
 */

@Service
public interface ICommonService {
	
	List<MasOccation> getAllOccation(String sType);

	List<MasRank> getAllRank();
	
	List<MasRelation> getAllRelation();
	
	List<MasInvestigationBo> getInvestigationList();

	Map<String, Object> getImmunization(String title, int page, int size);

	Map<String, Object> getRoles(String hospitalType ,String title, int page, int size);

	Map<String, Object> getParentMenus(String title, int page, int size);

	Map<String, Object> getICD(String title, int page, int size,List<Long> ids);

	Map<String, Object> getCategory(String title, int page, int size);

	Map<String, Object> getFrequency(String title, int page, int size);

	Map<String, Object> getMasStoreItems(String title, int page, int size,List<Long> ids);

	Map<String, Object> getMasRestrictions(String title, int page, int size);

	Map<String, Object> getMasDocuments(String title, int page, int size);

	Map<String, Object> getIdealWeight(Integer age, Integer height, Integer weight);
	
	List<InvTemplateHeader> getInvestigationTemplate(long hospitalId);
	
	List<InvTemplateDetail> getInvTemplateDetail(long headerId);

	List<MasFamilyHistory> getMasFamilyHistory();

	List<MasHospital> getMasHospitals(String type);

	List<Menus> getAllMenus();

	List<MasUnit> getmasUnits();

	List<MasServiceType> getmasServiceType();
	
	List<MasService> getmasService();

	List<MasBranchTrade> getmasBranchTrade();

	List<MasBloodGroup> getmasBloodGroup();

	List<MasRank> getServiceMasRank(Long serviceId);

	List<MasUom> getMasUom();

	

}
