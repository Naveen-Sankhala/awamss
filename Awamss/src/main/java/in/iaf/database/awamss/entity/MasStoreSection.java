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
@Table(name="MAS_STORE_SECTION")
public class MasStoreSection implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="SECTION_ID")
	private Long sectionId;

	@Column(name="HOSPITAL_ID")
	private Integer hospitalId;

	@Column(name="LAST_CHG_BY")
	private Integer lastChgBy;

	@Column(name="LAST_CHG_DATE")
	private Date lastChgDate;

	@Column(name="SECTION_CODE")
	private String sectionCode;

	@Column(name="SECTION_NAME")
	private String sectionName;

	private String status;

	@OneToMany(mappedBy="masStoreSection")
	private List<MasItemCategory> masItemCategories;

	//bi-directional many-to-one association to MasStoreItem
	@OneToMany(mappedBy="masStoreSection")
	private List<MasStoreItem> masStoreItems;

	public MasStoreSection() {
	}

}