package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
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
@Table(name="MAS_ICDCAUSEGRP")
public class MasIcdcausegrp implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="ICD_CAUSE_ID")
	private Long icdCauseId;

	@Column(name="ICD_CAUSE_CODE")
	private String icdCauseCode;

	@Column(name="ICD_CAUSE_NAME")
	private String icdCauseName;

	@Column(name="LAST_CHG_BY")
	private Long lastChgBy;

	@Column(name="LAST_CHG_DATE")
	private Date lastChgDate;

	private String status;
	
	@JsonIgnore
	@OneToMany(mappedBy="masIcdcausegrp")
	private List<MasIcd> masIcds;

	public MasIcdcausegrp() {
	}


}