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
@Table(name="MAS_ITEM_CATEGORY")
public class MasItemCategory implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="ITEM_CATEGORY_ID")
	private Long itemCategoryId;

	@Column(name="ITEM_CATEGORY_CODE")
	private String itemCategoryCode;

	@Column(name="ITEM_CATEGORY_NAME")
	private String itemCategoryName;

	@Column(name="LAST_CHG_BY")
	private Long lastChgBy;

	@Column(name="LAST_CHG_DATE")
	private Date lastChgDate;

	private String status;

	@ManyToOne
	@JoinColumn(name="SECTION_ID")
	private MasStoreSection masStoreSection;

	@OneToMany(mappedBy="masItemCategory")
	private List<MasStoreItem> masStoreItems;

	public MasItemCategory() {
	}

	
}