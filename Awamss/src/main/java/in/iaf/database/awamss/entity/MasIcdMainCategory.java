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
@Table(name="MAS_ICD_MAIN_CATEGORY")
public class MasIcdMainCategory implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="ICD_MAINCATEGORY_ID")
	private Long icdMaincategoryId;

	@Column(name="ICD_MAINCATEGORY_CODE")
	private String icdMaincategoryCode;

	@Column(name="ICD_MAINCATEGORY_NAME")
	private String icdMaincategoryName;

	@Column(name="LAST_CHG_BY")
	private Long lastChgBy;

	@Column(name="LAST_CHG_DATE")
	private Date lastChgDate;

	private String status;

	//bi-directional many-to-one association to MasIcdSubCategory
	@OneToMany(mappedBy="masIcdMainCategory")
	private List<MasIcdSubCategory> masIcdSubCategories;

	public MasIcdMainCategory() {
	}


}