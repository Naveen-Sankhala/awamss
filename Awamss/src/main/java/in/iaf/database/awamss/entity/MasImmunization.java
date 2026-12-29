package in.iaf.database.awamss.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.data.annotation.LastModifiedDate;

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
@Table(name="MAS_IMMUNIZATION")
@Setter @Getter
public class MasImmunization {

	@Id
	@Column(name="IMMUNIZATION_ID", nullable = false, length = 10)
	private Long immunizationId;
	
	@JsonIgnore
	@Column(name="IMMUNIZATION_CODE")
	private String immunizationCode;
	
	@Column(name="IMMUNIZATION_NAME")
	private String immunizationName;
	
	@JsonIgnore
	@Column(name="STATUS")
	private  String status;
	
	@JsonIgnore
	@Column(name="LAST_CHG_BY")
	private Long lastChgBy;
	
	@JsonIgnore
	@LastModifiedDate
	@Temporal(TemporalType.DATE)
	@Column(name="LAST_CHG_DATE")
	private Date lastChgDate;
	
	@Column(name="AGE")
	private String age;
	
}
