package in.iaf.common.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import in.iaf.common.bo.MasInvestigationBo;
import in.iaf.common.dao.ICommonDao;
import in.iaf.database.awamss.entity.InvTemplateDetail;
import in.iaf.database.awamss.entity.InvTemplateHeader;
import in.iaf.database.awamss.entity.MasBloodGroup;
import in.iaf.database.awamss.entity.MasBranchTrade;
import in.iaf.database.awamss.entity.MasFamilyHistory;
import in.iaf.database.awamss.entity.MasHospital;
import in.iaf.database.awamss.entity.MasIdealWt;
import in.iaf.database.awamss.entity.MasInvestigation;
import in.iaf.database.awamss.entity.MasOccation;
import in.iaf.database.awamss.entity.MasRank;
import in.iaf.database.awamss.entity.MasRelation;
import in.iaf.database.awamss.entity.MasService;
import in.iaf.database.awamss.entity.MasServiceType;
import in.iaf.database.awamss.entity.MasUnit;
import in.iaf.database.awamss.entity.MasUom;
import in.iaf.database.awamss.entity.Menus;
import in.iaf.util.EntityNotFoundException;
import in.iaf.util.ObjectMapperUtils;
import lombok.extern.slf4j.Slf4j;
/**
 * @author Shubham Gupta
 *
 */
@Slf4j
@Service
public class CommonService implements ICommonService {

	@Autowired
	private ICommonDao iCommonDao;

	@Override
	public List<MasOccation> getAllOccation(String sType) {
		List<MasOccation> masOccationList = iCommonDao.getAllOccation(sType);
		if(masOccationList==null || masOccationList.isEmpty())
			throw new EntityNotFoundException(MasOccation.class, "sType", sType.toString());
		
		return masOccationList;
	}

	@Cacheable(cacheNames = "MasRankCache")
	@Override
	public List<MasRank> getAllRank() {
		List<MasRank> rankList = iCommonDao.getAllRank();
		if(rankList==null || rankList.isEmpty())
			throw new EntityNotFoundException(MasRank.class);
		
		return rankList;
	}

	@Cacheable(cacheNames = "MasRelationCache")
	@Override
	public List<MasRelation> getAllRelation() {
		List<MasRelation> relationList = iCommonDao.getAllRelation();
		if(relationList==null || relationList.isEmpty())
			throw new EntityNotFoundException(MasRelation.class);
		
		return relationList;
	}

	@Cacheable(cacheNames = "MasInvestigationCache")
	@Override
	public List<MasInvestigationBo> getInvestigationList() {
		List<MasInvestigationBo> filterMasInvetigation = null;
		List<MasInvestigation> masInvestigationList = iCommonDao.getInvestigationList();
		if(masInvestigationList==null || masInvestigationList.isEmpty())
			throw new EntityNotFoundException(MasInvestigation.class);
		else
			filterMasInvetigation=ObjectMapperUtils.mapAll(masInvestigationList, MasInvestigationBo.class);

		return filterMasInvetigation;
	}

	@Override
	public Map<String, Object> getImmunization(String title, int page, int size) {
		return iCommonDao.getImmunization(title,page,size);
	}

	@Override
	public Map<String, Object> getRoles(String hospitalType,String title, int page, int size) {
		return iCommonDao.getRoles(hospitalType,title,page,size);
	}

	@Override
	public Map<String, Object> getParentMenus(String title, int page, int size) {
		return iCommonDao.getParentMenus(title,page,size);
	}

	@Override
	public Map<String, Object> getICD(String title, int page, int size, List<Long> ids) {
		return iCommonDao.getICD(title,page,size,ids);
	}

	@Override
	public Map<String, Object> getCategory(String title, int page, int size) {
		return iCommonDao.getCategory(title,page,size);
	}

	@Override
	public Map<String, Object> getFrequency(String title, int page, int size) {
		return iCommonDao.getFrequency(title,page,size);
	}

	@Override
	public Map<String, Object> getMasStoreItems(String title, int page, int size,List<Long> ids) {
		return iCommonDao.getMasStoreItems(title,page,size,ids);
	}

	@Override
	public Map<String, Object> getMasRestrictions(String title, int page, int size) {
		return iCommonDao.getMasRestrictions(title,page,size);
	}

	@Override
	public Map<String, Object> getMasDocuments(String title, int page, int size) {
		return iCommonDao.getMasDocuments(title,page,size);
	}

	@Override
	public Map<String, Object> getIdealWeight(Integer age, Integer height, Integer weight) {
		MasIdealWt masIdealWt = null;
		Map<String,Object> map = null;
		try {
			masIdealWt = iCommonDao.getIdealWeight(age,height);
			double idealWeight = masIdealWt.getIdealWt().doubleValue();
			double sd = masIdealWt.getSd();
			String overWeight="";
			double bmi= weight.doubleValue()/((masIdealWt.getHeightInCm().doubleValue()/100)*(masIdealWt.getHeightInCm().doubleValue()/100));
			
			if((idealWeight-(1*sd)) <= weight.doubleValue() && weight.doubleValue() <= (idealWeight+(1*sd))) {
				overWeight="Less than 1 SD";
			}
			else if((idealWeight-(2*sd)) <= weight.doubleValue() && weight.doubleValue() <= (idealWeight+(2*sd))) {
				overWeight="More than 1 SD";
			}
			else {
				overWeight="More than 2 SD";
			}
			
			map = new HashMap<>();
			map.put("Age", masIdealWt.getAge());
			map.put("HeightInCm", masIdealWt.getHeightInCm());
			map.put("IdealWeight", masIdealWt.getIdealWt());
			map.put("SD", masIdealWt.getSd());
			map.put("OverWeight", overWeight);
			map.put("BMI", Math.round(bmi*100.0)/100.0);
			
		} catch (Exception e) {	
			log.error("Error Occured : ", e);
		}
		return map;
	}

	@Override
	public List<InvTemplateHeader> getInvestigationTemplate(long hospitalId) {
		List<InvTemplateHeader> invTemplateHeader =iCommonDao.getInvestigationTemplate(hospitalId);
		if(invTemplateHeader==null || invTemplateHeader.isEmpty())
			throw new EntityNotFoundException(InvTemplateHeader.class, "hospitalId", String.valueOf(hospitalId));
		
		return invTemplateHeader;
	}

	@Override
	public List<InvTemplateDetail> getInvTemplateDetail(long headerId) {
		List<InvTemplateDetail> invTemplateDetail = iCommonDao.getInvTemplateDetail(headerId);
		if(invTemplateDetail==null || invTemplateDetail.isEmpty())
			throw new EntityNotFoundException(InvTemplateDetail.class, "headerId", String.valueOf(headerId));
		
		return invTemplateDetail;
	}

	@Cacheable(cacheNames = "MasFamilyCache")
	@Override
	public List<MasFamilyHistory> getMasFamilyHistory() {
		List<MasFamilyHistory> masFamilyHistory = iCommonDao.getMasFamilyHistory();
		if(masFamilyHistory==null || masFamilyHistory.isEmpty())
			throw new EntityNotFoundException(MasFamilyHistory.class);
		
		return masFamilyHistory;
	}

	@Override
	public List<MasHospital> getMasHospitals(String type) {
		List<MasHospital> masHospital = iCommonDao.getMasHospitals(type.trim());
		if(masHospital==null || masHospital.isEmpty())
			throw new EntityNotFoundException(MasHospital.class, "type", String.valueOf(type));
		
		return masHospital;
	}

	@Override
	public List<Menus> getAllMenus() {
		List<Menus> menuList=iCommonDao.getAllMenus();
		if(menuList==null || menuList.isEmpty())
			throw new EntityNotFoundException(Menus.class);

		return menuList;
	}

	@Cacheable(cacheNames = "MasUnitCache")
	@Override
	public List<MasUnit> getmasUnits() {
		List<MasUnit> masunits =iCommonDao.getmasUnits();
		if(masunits==null || masunits.isEmpty())
			throw new EntityNotFoundException(MasUnit.class);
		
		return masunits;
	}

	@Cacheable(cacheNames = "MasServiceTypeCache")
	@Override
	public List<MasServiceType> getmasServiceType() {
		List<MasServiceType> masServiceType = iCommonDao.getmasServiceType();
		if(masServiceType==null || masServiceType.isEmpty())
			throw new EntityNotFoundException(MasServiceType.class);
		
		return masServiceType;
	}
	
	@Cacheable(cacheNames = "MasServiceCache")
	@Override
	public List<MasService> getmasService() {
		List<MasService> masService = iCommonDao.getmasService();
		if(masService==null || masService.isEmpty())
			throw new EntityNotFoundException(MasService.class);
		
		return masService;
	}
	
	@Cacheable(cacheNames = "MasBranchTradeCache")
	@Override
	public List<MasBranchTrade> getmasBranchTrade() {
		List<MasBranchTrade> masBranchTrade = iCommonDao.getmasBranchTrade();
		if(masBranchTrade==null || masBranchTrade.isEmpty())
			throw new EntityNotFoundException(MasBranchTrade.class);
		
		return masBranchTrade;
	}

	@Cacheable(cacheNames = "MasBloodGroupCache")
	@Override
	public List<MasBloodGroup> getmasBloodGroup() {
		List<MasBloodGroup> masBloodGroup = iCommonDao.getmasBloodGroup();
		if(masBloodGroup==null || masBloodGroup.isEmpty())
			throw new EntityNotFoundException(MasBloodGroup.class);
		
		return masBloodGroup;
	}

	@Override
	public List<MasRank> getServiceMasRank(Long serviceId) {
		List<MasRank> serviceRankType = iCommonDao.getServiceMasRank(serviceId);
		if(serviceRankType==null || serviceRankType.isEmpty())
			throw new EntityNotFoundException(MasRank.class, "serviceId", String.valueOf(serviceId));
		
		return serviceRankType;
	}

	@Cacheable(cacheNames = "MasUomCache")
	@Override
	public List<MasUom> getMasUom() {
		List<MasUom> masUomList = iCommonDao.getMasUom();
		if(masUomList==null || masUomList.isEmpty())
			throw new EntityNotFoundException(MasUom.class, "", String.valueOf(""));
		
		return masUomList;
	}

}
