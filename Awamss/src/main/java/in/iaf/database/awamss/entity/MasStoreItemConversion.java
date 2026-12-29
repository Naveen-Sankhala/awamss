package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Shubham Gupta
 *
 */

@ApiIgnore
@Entity
@Setter @Getter
@Table(name = "MAS_STORE_ITEM_CONVERSION")
public class MasStoreItemConversion implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "ITEM_CONVERSION_ID")
	private Long itemConversionId;

	@Column(name = "CONVERSION_FACTOR1")
	private Integer conversionFactor1;

	@Column(name = "CONVERSION_FACTOR2")
	private Integer conversionFactor2;

	private String formula;

	@Column(name = "INTERMEDIATE_UNIT_ID")
	private Integer intermediateUnitId;

	@Column(name = "ISSUE_UNIT_ID")
	private Integer issueUnitId;

	@Column(name = "ITEM_UNIT_NAME")
	private String itemUnitName;

	@Column(name = "LAST_CHG_BY")
	private Integer lastChgBy;

	@Column(name = "LAST_CHG_DATE")
	private Date lastChgDate;

	@Column(name = "PURCHASE_UNIT_ID")
	private Integer purchaseUnitId;

	private String status;

	@OneToMany(mappedBy = "masStoreItemConversion")
	private List<MasStoreItem> masStoreItems;

	public MasStoreItemConversion() {
	}

}