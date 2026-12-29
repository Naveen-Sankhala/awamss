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
@Table(name="MAS_ITEM_TYPE")
public class MasItemType implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="ITEM_TYPE_ID")
	private Long itemTypeId;

	@Column(name="ITEM_TYPE_CODE")
	private String itemTypeCode;

	@Column(name="ITEM_TYPE_NAME")
	private String itemTypeName;

	@Column(name="LAST_CHG_BY")
	private Long lastChgBy;

	@Column(name="LAST_CHG_DATE")
	private Date lastChgDate;

	private String status;

	@OneToMany(mappedBy="masItemType")
	private List<MasStoreItem> masStoreItems;

	public MasItemType() {
	}

	}