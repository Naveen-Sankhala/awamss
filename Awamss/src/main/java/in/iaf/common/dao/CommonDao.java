package in.iaf.common.dao;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import in.iaf.database.awamss.entity.CATEGORY;
import in.iaf.database.awamss.entity.InvTemplateDetail;
import in.iaf.database.awamss.entity.InvTemplateHeader;
import in.iaf.database.awamss.entity.MasBloodGroup;
import in.iaf.database.awamss.entity.MasBranchTrade;
import in.iaf.database.awamss.entity.MasDocuments;
import in.iaf.database.awamss.entity.MasFamilyHistory;
import in.iaf.database.awamss.entity.MasFrequency;
import in.iaf.database.awamss.entity.MasHospital;
import in.iaf.database.awamss.entity.MasIcd;
import in.iaf.database.awamss.entity.MasIdealWt;
import in.iaf.database.awamss.entity.MasImmunization;
import in.iaf.database.awamss.entity.MasInvestigation;
import in.iaf.database.awamss.entity.MasOccation;
import in.iaf.database.awamss.entity.MasRank;
import in.iaf.database.awamss.entity.MasRelation;
import in.iaf.database.awamss.entity.MasRestriction;
import in.iaf.database.awamss.entity.MasRole;
import in.iaf.database.awamss.entity.MasService;
import in.iaf.database.awamss.entity.MasServiceType;
import in.iaf.database.awamss.entity.MasStoreItem;
import in.iaf.database.awamss.entity.MasUnit;
import in.iaf.database.awamss.entity.MasUom;
import in.iaf.database.awamss.entity.Menus;
import in.iaf.database.awamss.repo.CategoryJpaRepository;
import in.iaf.database.awamss.repo.InvTemplateDetailJpaRepository;
import in.iaf.database.awamss.repo.InvTemplateHeaderJpaRepository;
import in.iaf.database.awamss.repo.MasBloodGroupJpaRepository;
import in.iaf.database.awamss.repo.MasBranchTradeJpaRepository;
import in.iaf.database.awamss.repo.MasDocumentsJpaRepository;
import in.iaf.database.awamss.repo.MasFamilyHistoryJpaRepository;
import in.iaf.database.awamss.repo.MasFrequencyJpaRepository;
import in.iaf.database.awamss.repo.MasHospitalJpaRepository;
import in.iaf.database.awamss.repo.MasIcdJpaRepository;
import in.iaf.database.awamss.repo.MasIdealWtJpaRepository;
import in.iaf.database.awamss.repo.MasImmunizationJpaRepository;
import in.iaf.database.awamss.repo.MasInvestigationJpaRepository;
import in.iaf.database.awamss.repo.MasOccationJpaRepository;
import in.iaf.database.awamss.repo.MasRankJpaRepository;
import in.iaf.database.awamss.repo.MasRelationJpaRepository;
import in.iaf.database.awamss.repo.MasRestrictionJpaRepository;
import in.iaf.database.awamss.repo.MasRoleJpaRepository;
import in.iaf.database.awamss.repo.MasServiceJpaRepository;
import in.iaf.database.awamss.repo.MasServiceTypeJpaRepository;
import in.iaf.database.awamss.repo.MasStoreItemJpaRepository;
import in.iaf.database.awamss.repo.MasUnitJpaRepository;
import in.iaf.database.awamss.repo.MasUomJpaRepository;
import in.iaf.database.awamss.repo.MenusJpaRepository;

/**
 * @author Shubham Gupta
 *
 */

@Service
public class CommonDao  implements ICommonDao {

	@Autowired
	private MasOccationJpaRepository masOccationJpaRepo;
	
	@Autowired
	private MasRankJpaRepository masRankJpaRepo;
	
	@Autowired
	private MasRelationJpaRepository masRelationJpaRepo;
	
	@Autowired 
	private MasInvestigationJpaRepository masInvestigationJpaRepo;
	
	@Autowired 
	private MasImmunizationJpaRepository masImmunizationJpaRepo;
	
	@Autowired
	private MasRoleJpaRepository masRoleJpaRepo;
	
	@Autowired
	private MenusJpaRepository menusJpaRepo;
	
	@Autowired
	private MasIcdJpaRepository masIcdJpaRepo;
	
	@Autowired
	private CategoryJpaRepository categoryJpaRepo;
	
	@Autowired
	private MasFrequencyJpaRepository masFrequencyJpaRepo;
	
	@Autowired
	private MasStoreItemJpaRepository masStoreItemJpaRepo;
	
	@Autowired
	private MasRestrictionJpaRepository masRestrictionJpaRepo;
	
	@Autowired
	private MasDocumentsJpaRepository masDocumentsJpaRepo;
	
	@Autowired
	private MasIdealWtJpaRepository masIdealWtJpaRepo;
	
	@Autowired
	private InvTemplateHeaderJpaRepository invTemplateHeaderJpaRepo;
	
	@Autowired
	private InvTemplateDetailJpaRepository invTemplateDetailJpaRepo;
	
	@Autowired
	private MasFamilyHistoryJpaRepository masFamilyHistoryJpaRepo;
	
	@Autowired
	private MasHospitalJpaRepository masHospitalJpaRepo;
	
	@Autowired
	private MasUnitJpaRepository masUnitJpaRepo;
	
	@Autowired
	private MasServiceTypeJpaRepository masServiceTypeJpaRepo;
	
	@Autowired
	private MasServiceJpaRepository masServiceJpaRepo;
	
	@Autowired
	private MasBranchTradeJpaRepository masBranchTradeJpaRepo;
	
	@Autowired
	private MasBloodGroupJpaRepository masBloodGroupJpaRepo;
	
	@Autowired
	private MasUomJpaRepository masUomJpaRepo;

	@Override
	public List<MasOccation> getAllOccation(String sType) {
		return masOccationJpaRepo.findByOccationTypeAndStatus(sType,"Y");
	}

	@Override
	public List<MasRank> getAllRank() {
		return masRankJpaRepo.findByStatus("Y");
	}

	@Override
	public List<MasRelation> getAllRelation() {
		return masRelationJpaRepo.findByStatus("Y");
	}

	@Override
	public List<MasInvestigation> getInvestigationList() {
		return masInvestigationJpaRepo.findByStatusOrderByInvestigationNameAsc("Y");
	}

	@Override
	public Map<String, Object> getImmunization(String title, int page, int size) {

		List<MasImmunization> masImmunization = new ArrayList<MasImmunization>();
		Pageable paging = PageRequest.of(page, size, Sort.by("immunizationName"));

		Page<MasImmunization> pageImmunization;
		if (title == null)
			pageImmunization = masImmunizationJpaRepo.findByStatus("Y",paging);
		else
			pageImmunization = masImmunizationJpaRepo.findByStatusAndImmunizationNameIgnoreCaseContaining("Y",title, paging);

		masImmunization = pageImmunization.getContent();

		Map<String, Object> response = new HashMap<>();
		response.put("immunization", masImmunization);
		response.put("currentPage", pageImmunization.getNumber());
		response.put("totalItems", pageImmunization.getTotalElements());
		response.put("totalPages", pageImmunization.getTotalPages());
		return response;
	}

	@Override
	public Map<String, Object> getRoles(String hospitalType,String title, int page, int size) {
		List<MasRole> masRole = new ArrayList<MasRole>();
		Pageable paging = PageRequest.of(page, size, Sort.by("roleName"));
		Page<MasRole> pageRole =null;

		if( hospitalType.equalsIgnoreCase("S")) {
			if(title == null)
				pageRole = masRoleJpaRepo.findByStatusAndRoleCodeIn("Y",Arrays.asList("LA","MA","MO","SMO","MOMB1","MOMB2","POMB"),paging);
			else
				pageRole = masRoleJpaRepo.findByStatusAndRoleNameIgnoreCaseContainingAndRoleCodeIn("Y",title,Arrays.asList("LA","MA","MO","SMO","MOMB1","MOMB2","POMB"),paging);
		}if(hospitalType.equalsIgnoreCase("D")) {
			if(title == null)
				pageRole = masRoleJpaRepo.findByStatusAndRoleCodeIn("Y",Arrays.asList("DLA","DA","DO"),paging);
			else
				pageRole = masRoleJpaRepo.findByStatusAndRoleNameIgnoreCaseContainingAndRoleCodeIn("Y",title,Arrays.asList("DLA","DA","DO"),paging);
		}
		else if(!hospitalType.equalsIgnoreCase("S") && !hospitalType.equalsIgnoreCase("D")){
			if(title == null)
				pageRole = masRoleJpaRepo.findByStatus("Y", paging);
			else
				pageRole = masRoleJpaRepo.findByStatusAndRoleNameIgnoreCaseContaining("Y",title, paging);
		}
		masRole = pageRole.getContent();

		Map<String, Object> response = new HashMap<>();
		response.put("roles", masRole);
		response.put("currentPage", pageRole.getNumber());
		response.put("totalItems", pageRole.getTotalElements());
		response.put("totalPages", pageRole.getTotalPages());
		return response;
	}

	@Override
	public Map<String, Object> getParentMenus(String title, int page, int size) {
		List<Menus> menus = new ArrayList<Menus>();
		Pageable paging = PageRequest.of(page, size, Sort.by("title"));

		Page<Menus> pageMenu;
		if (title == null)
			pageMenu = menusJpaRepo.findByHasSubMenuAndStatus(true,"Y",paging);
		else
			pageMenu = menusJpaRepo.findByHasSubMenuAndStatusAndTitleIgnoreCaseContaining(true,"Y",title, paging);

		menus = pageMenu.getContent();

		Map<String, Object> response = new HashMap<>();
		response.put("menus", menus);
		response.put("currentPage", pageMenu.getNumber());
		response.put("totalItems", pageMenu.getTotalElements());
		response.put("totalPages", pageMenu.getTotalPages());
		return response;
	}

	@Override
	public Map<String, Object> getICD(String title, int page, int size,List<Long> ids) {
		List<MasIcd> masIcd = new ArrayList<MasIcd>();
		Pageable paging = PageRequest.of(page, size, Sort.by("icdName"));

		Page<MasIcd> pageMasIcd;
		if (title == null && ids==null)
			pageMasIcd = masIcdJpaRepo.findByStatus("Y",paging);
		else if(ids!=null && ids.size()>0)
			pageMasIcd = masIcdJpaRepo.findByIcdIdIn(ids, paging);
		else
			pageMasIcd = masIcdJpaRepo.findByStatusAndIcdNameIgnoreCaseContaining("Y",title, paging);

		masIcd = pageMasIcd.getContent();
		
		List<MasIcd> masIcdList=masIcd.stream().map(icd -> new MasIcd(icd.getIcdId(),icd.getIcdName()+ " ("+icd.getIcdCode()+")")).collect(Collectors.toList());

		Map<String, Object> response = new HashMap<>();
		response.put("MasIcd", masIcdList);
		response.put("currentPage", pageMasIcd.getNumber());
		response.put("totalItems", pageMasIcd.getTotalElements());
		response.put("totalPages", pageMasIcd.getTotalPages());
		return response;
	}

	@Override
	public Map<String, Object> getCategory(String title, int page, int size) {
		List<CATEGORY> category = new ArrayList<CATEGORY>();
		Pageable paging = PageRequest.of(page, size, Sort.by("categoryName"));

		Page<CATEGORY> pageCategory;
		if (title == null)
			pageCategory = categoryJpaRepo.findAll(paging);
		else
			pageCategory = categoryJpaRepo.findByCategoryNameIgnoreCaseContaining(title, paging);

		category = pageCategory.getContent();

		Map<String, Object> response = new HashMap<>();
		response.put("Category", category);
		response.put("currentPage", pageCategory.getNumber());
		response.put("totalItems", pageCategory.getTotalElements());
		response.put("totalPages", pageCategory.getTotalPages());
		return response;
	}

	@Override
	public Map<String, Object> getFrequency(String title, int page, int size) {
		List<MasFrequency> masFrequency = new ArrayList<MasFrequency>();
		Pageable paging = PageRequest.of(page, size, Sort.by("frequencyName"));

		Page<MasFrequency> pageMasFrequency;
		if (title == null)
			pageMasFrequency = masFrequencyJpaRepo.findByStatus("Y",paging);
		else
			pageMasFrequency = masFrequencyJpaRepo.findByStatusAndFrequencyNameIgnoreCaseContaining("Y",title, paging);

		masFrequency = pageMasFrequency.getContent();

		Map<String, Object> response = new HashMap<>();
		response.put("MasFrequency", masFrequency);
		response.put("currentPage", pageMasFrequency.getNumber());
		response.put("totalItems", pageMasFrequency.getTotalElements());
		response.put("totalPages", pageMasFrequency.getTotalPages());
		return response;
	}

	@Override
	public Map<String, Object> getMasStoreItems(String title, int page, int size,List<Long> ids) {
		List<MasStoreItem> masStoreItem = new ArrayList<MasStoreItem>();
		Pageable paging = PageRequest.of(page, size, Sort.by("nomenclature"));

		Page<MasStoreItem> pageMasStoreItem;
		if (title == null && ids==null)
			pageMasStoreItem = masStoreItemJpaRepo.findByStatus("Y",paging);
		else if(ids!=null && ids.size()>0)
			pageMasStoreItem = masStoreItemJpaRepo.findByItemIdIn(ids, paging);
		else
			pageMasStoreItem = masStoreItemJpaRepo.findByStatusAndNomenclatureIgnoreCaseContaining("Y",title, paging);

		masStoreItem = pageMasStoreItem.getContent();

		Map<String, Object> response = new HashMap<>();
		response.put("MasStoreItem", masStoreItem);
		response.put("currentPage", pageMasStoreItem.getNumber());
		response.put("totalItems", pageMasStoreItem.getTotalElements());
		response.put("totalPages", pageMasStoreItem.getTotalPages());
		return response;
	}
	
	@Override
	public Map<String, Object> getMasRestrictions(String title, int page, int size) {
		List<MasRestriction> masRestriction = new ArrayList<MasRestriction>();
		Pageable paging = PageRequest.of(page, size, Sort.by("restrictionName"));

		Page<MasRestriction> pageMasRestriction;
		if (title == null)
			pageMasRestriction = masRestrictionJpaRepo.findAll(paging);
		else
			pageMasRestriction = masRestrictionJpaRepo.findByRestrictionNameIgnoreCaseContaining(title, paging);

		masRestriction = pageMasRestriction.getContent();

		Map<String, Object> response = new HashMap<>();
		response.put("MasRestriction", masRestriction);
		response.put("currentPage", pageMasRestriction.getNumber());
		response.put("totalItems", pageMasRestriction.getTotalElements());
		response.put("totalPages", pageMasRestriction.getTotalPages());
		return response;
	}
	
	@Override
	public Map<String, Object> getMasDocuments(String title, int page, int size) {
		List<MasDocuments> masDocuments = new ArrayList<MasDocuments>();
		Pageable paging = PageRequest.of(page, size, Sort.by("docName"));

		Page<MasDocuments> pageMasDocuments;
		if (title == null)
			pageMasDocuments = masDocumentsJpaRepo.findByStatus("Y",paging);
		else
			pageMasDocuments = masDocumentsJpaRepo.findByStatusAndDocNameIgnoreCaseContaining("Y",title, paging);

		masDocuments = pageMasDocuments.getContent();

		Map<String, Object> response = new HashMap<>();
		response.put("MasDocuments", masDocuments);
		response.put("currentPage", pageMasDocuments.getNumber());
		response.put("totalItems", pageMasDocuments.getTotalElements());
		response.put("totalPages", pageMasDocuments.getTotalPages());
		return response;
	}

	@Override
	public MasIdealWt getIdealWeight(int age, int height) throws Exception {
		return masIdealWtJpaRepo.findByAgeAndHeightInCm(age,height);
	}
	
	@Override
	public List<InvTemplateHeader> getInvestigationTemplate(long hospitalId) {
		return invTemplateHeaderJpaRepo.findByHospitalIdAndStatus(hospitalId,"Y");
	}
	
	@Override
	public List<InvTemplateDetail> getInvTemplateDetail(long headerId) {
		return invTemplateDetailJpaRepo.findByInvTemplateHeaderHeaderId(headerId);
	}

	@Override
	public List<MasFamilyHistory> getMasFamilyHistory() {
		return masFamilyHistoryJpaRepo.findByStatus("Y");
	}

	@Override
	public List<MasHospital> getMasHospitals(String type) {
		if(!type.equalsIgnoreCase("All"))
			return masHospitalJpaRepo.findByStatusAndHospitalTypeContainingOrderByHospitalIdAsc("Y",type);
		else
			return masHospitalJpaRepo.findByStatusOrderByHospitalIdAsc("Y");
	}

	@Override
	public List<Menus> getAllMenus() {
		return menusJpaRepo.findByStatusOrderById("Y");
	}

	@Override
	public List<MasUnit> getmasUnits() {
		return masUnitJpaRepo.findByStatusOrderByUnitNameAsc("Y");
	}

	@Override
	public List<MasServiceType> getmasServiceType() {
		return masServiceTypeJpaRepo.findByStatusOrderByServiceStatusName("Y");
	}
	
	@Override
	public List<MasService> getmasService() {
		return masServiceJpaRepo.findByStatusOrderByServiceName("Y");
	}
	
	@Override
	public List<MasBranchTrade> getmasBranchTrade() {
		return masBranchTradeJpaRepo.findByStatusOrderByBtName("Y");
	}

	@Override
	public List<MasBloodGroup> getmasBloodGroup() {
		return masBloodGroupJpaRepo.findByStatusOrderByBloodGroupName("Y");
	}

	@Override
	public List<MasRank> getServiceMasRank(Long serviceId) {
		return masRankJpaRepo.findByServiceIdAndStatusOrderByRankId(serviceId,"Y");
	}

	@Override
	public List<MasUom> getMasUom() {
		return masUomJpaRepo.findByStatusOrderByUomName("Y");
	}

	
}
