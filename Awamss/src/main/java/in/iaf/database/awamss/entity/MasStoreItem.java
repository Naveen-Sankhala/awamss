package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Shubham Gupta
 *
 */

@ApiIgnore
@Entity
@Table(name="MAS_STORE_ITEM")
@Setter
@Getter
public class MasStoreItem implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="ITEM_ID")
	private Long itemId;
	
	@JsonIgnore
	@Column(name="A_DISP_QTY")
	private Integer aDispQty;
	
	@JsonIgnore
	private String abc;
	
	@JsonIgnore
	private String allergy;
	
	@JsonIgnore
	@Column(name="BRAND_ID")
	private Integer brandId;
	
	@JsonIgnore
	@Column(name="BRANDED_GENERIC")
	private String brandedGeneric;
	
	@JsonIgnore
	@Column(name="COMMON_NAME")
	private String commonName;
	
	@JsonIgnore
	@Column(name="COMPANY_ID")
	private Integer companyId;
	
	@JsonIgnore
	@Column(name="CONTROLLED_DRUG")
	private String controlledDrug;
	
	@JsonIgnore
	@Column(name="COST_PRICE")
	private String costPrice;
	
	@JsonIgnore
	@Column(name="DANGEROUS_DRUG")
	private String dangerousDrug;
	
	@JsonIgnore
	@Column(name="DEPARTMENT_ID")
	private Integer departmentId;
	
	@JsonIgnore
	@Column(name="DISP_UNIT")
	private String dispUnit;
	
	@JsonIgnore
	private String expiry;
	
	@JsonIgnore
	@Column(name="FAST_MOVING_DAYS")
	private Integer fastMovingDays;
	
	@JsonIgnore
	@Column(name="GROUP_123")
	private String group123;
	
	@JsonIgnore
	@Column(name="GROUP_ID")
	private Integer groupId;
	
	@JsonIgnore
	@Column(name="HIGH_RISK_MEDICNE")
	private String highRiskMedicne;

	@JsonIgnore
	@Column(name="HIGH_VALUE_DRUG")
	private String highValueDrug;

	@JsonIgnore
	@Column(name="HOSPITAL_ID")
	private Integer hospitalId;

	@JsonIgnore
	@Column(name="INTERMEDIATE_UNIT_ID")
	private Integer intermediateUnitId;
	
	@JsonIgnore
	@Column(name="ITEM_TYPE")
	private String itemType;
	
	@JsonIgnore
	@Column(name="LAST_CHG_BY")
	private String lastChgBy;
	
	@JsonIgnore
	@Column(name="LAST_CHG_DATE")
	private Date lastChgDate;
	
	@JsonIgnore
	@Column(name="LAST_CHG_TIME")
	private String lastChgTime;
	
	@JsonIgnore
	@Column(name="LEAD_TIME")
	private String leadTime;
	
	@JsonIgnore
	private String location;
	
	@JsonIgnore
	@Column(name="MAX_STOCK")
	private Integer maxStock;
	
	@JsonIgnore
	@Column(name="MIN_STOCK")
	private Integer minStock;
	
	
	private String nomenclature;
	
	@JsonIgnore
	@Column(name="NON_MOVING_DAYS")
	private Integer nonMovingDays;
	
	@JsonIgnore
	@Column(name="NON_PAC")
	private String nonPac;
	
	@JsonIgnore
	@Column(name="OLD_NIV_NO")
	private String oldNivNo;
	
	@JsonIgnore
	private String pac;
	
	@JsonIgnore
	@Column(name="PPP_ITEM")
	private String pppItem;
	
	@JsonIgnore
	@Column(name="PVMS_NO")
	private String pvmsNo;
	
	@JsonIgnore
	@Column(name="RATE_CONTRACT_ITEM")
	private String rateContractItem;
	
	@JsonIgnore
	private String remarks;
	
	@JsonIgnore
	private String rol;
	
	@JsonIgnore
	@Column(name="SALES_TAX")
	private Integer salesTax;
	
	@JsonIgnore
	private String salt;
	
	@JsonIgnore
	@Column(name="SELF_LIFE")
	private String selfLife;
	
	@JsonIgnore
	@Column(name="SLOW_MOVING_DAYS")
	private Integer slowMovingDays;
	
	@JsonIgnore
	@Column(name="SOPHISTICATED_ITEM")
	private String sophisticatedItem;
	
	@JsonIgnore
	@Column(name="SOURCE_OF_SUPPLY")
	private String sourceOfSupply;
	
	@JsonIgnore
	private String specification;
	
	@JsonIgnore
	private String status;
	
	@JsonIgnore
	private String strength;
	
	@JsonIgnore
	@Column(name="SUPPLIER_ID")
	private Integer supplierId;
	
	@JsonIgnore
	private String temperature;
	
	@JsonIgnore
	private String ved;

	//bi-directional many-to-one association to MasItemCategory
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name="ITEM_CATEGORY_ID")
	private MasItemCategory masItemCategory;

	//bi-directional many-to-one association to MasItemType
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name="ITEM_TYPE_ID")
	private MasItemType masItemType;

	//bi-directional many-to-one association to MasManufacturer
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name="MANUFACTURER_ID")
	private MasManufacturer masManufacturer;

	//bi-directional many-to-one association to MasStoreItemConversion
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name="ITEM_CONVERSION_ID")
	private MasStoreItemConversion masStoreItemConversion;

	//bi-directional many-to-one association to MasStoreItemGeneric
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name="ITEM_GENERIC_ID")
	private MasStoreItemGeneric masStoreItemGeneric;

	//bi-directional many-to-one association to MasStoreSection
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name="SECTION_ID")
	private MasStoreSection masStoreSection;

	public MasStoreItem() {
	}

}