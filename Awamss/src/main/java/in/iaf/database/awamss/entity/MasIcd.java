package in.iaf.database.awamss.entity;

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
@Getter @Setter
@Table(name="MAS_ICD")
public class MasIcd  {

	@Id
	@Column(name="ICD_ID")
	private Long icdId;
	
	@JsonIgnore
	@Column(name="ICD_CODE")
	private String icdCode;

	@Column(name="ICD_NAME")
	private String icdName;

	@JsonIgnore
	@Column(name="LAST_CHG_BY")
	private Long lastChgBy;

	@JsonIgnore
	@Column(name="LAST_CHG_DATE")
	private Date lastChgDate;

	@JsonIgnore
	private String status;

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name="ICD_CAUSE_ID")
	private MasIcdcausegrp masIcdcausegrp;

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name="ICD_SUB_CATEGORY_ID")
	private MasIcdSubCategory masIcdSubCategory;

	public MasIcd() {
	}

	public MasIcd(Long icdId, String icdName) {
		super();
		this.icdId = icdId;
		this.icdName = icdName;
	}


}