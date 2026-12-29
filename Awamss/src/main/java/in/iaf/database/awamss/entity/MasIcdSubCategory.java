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
@Getter @Setter
@Table(name="MAS_ICD_SUB_CATEGORY")
public class MasIcdSubCategory implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="ICD_SUB_CATEGORY_ID")
	private Long icdSubCategoryId;

	@Column(name="ICD_SUB_CATEGORY_CODE")
	private String icdSubCategoryCode;

	@Column(name="ICD_SUB_CATEGORY_NAME")
	private String icdSubCategoryName;

	@Column(name="LAST_CHG_BY")
	private Long lastChgBy;

	@Column(name="LAST_CHG_DATE")
	private Date lastChgDate;

	private String status;
	
	@JsonIgnore
	@OneToMany(mappedBy="masIcdSubCategory")
	private List<MasIcd> masIcds;
	
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name="ICD_MAINCATEGORY_ID")
	private MasIcdMainCategory masIcdMainCategory;

	public MasIcdSubCategory() {
	}


}