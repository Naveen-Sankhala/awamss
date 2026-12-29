package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Getter @Setter
@Table(name="MAS_STORE_ITEM_GENERIC")
public class MasStoreItemGeneric implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="ITEM_GENERIC_ID")
	private Long itemGenericId;

	@Column(name="CONTRA_INDICATION")
	private String contraIndication;

	@Column(name="DOSAGE_CALCULATION")
	private String dosageCalculation;

	@Column(name="DRUG_INTERACTION")
	private String drugInteraction;

	@Column(name="GENERIC_NAME")
	private String genericName;

	@Column(name="LAST_CHG_BY")
	private Integer lastChgBy;

	@Column(name="LAST_CHG_DATE")
	private Date lastChgDate;

	@Column(name="SIDE_EFFECTS")
	private String sideEffects;

	@Column(name="SPECIAL_PRECAUTION")
	private String specialPrecaution;

	private String status;

	@OneToMany(mappedBy="masStoreItemGeneric")
	private List<MasStoreItem> masStoreItems;

	@ManyToOne
	@JoinColumn(name="PHARMA_INDEX_ID")
	private MasStorePharmaIndex masStorePharmaIndex;

	public MasStoreItemGeneric() {
	}

	}