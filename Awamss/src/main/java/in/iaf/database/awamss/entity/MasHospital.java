package in.iaf.database.awamss.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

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
@Table(name="Mas_Hospital")
@Setter @Getter
public class MasHospital {

	@Id
	@Column(name="Hospital_Id")
	@SequenceGenerator(name = "MasHospitalSequence", sequenceName = "SEQ_MAS_HOSPITAL", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MasHospitalSequence")
	private Long hospitalId;
	
	@Column(name = "Hospital_Name")
	private String HospitalName;
	
	@Column(name = "Hospital_Code")
	private String hospitalCode;
	
	@Column(name = "Hospital_Address")
	private String HospitalAddress;
	
	@JsonIgnore
	@Column(name = "Hospital_type")
	private String hospitalType;
	
	@JsonIgnore
	@Column(name="Status")
	private String status;
	
	@JsonIgnore
	@Column(name = "Parent_Id")
	private Long parentId;
	
	@JsonIgnore
	@Column(name = "CREATED_BY")
	private Long createdBy;

	@JsonIgnore
	@CreationTimestamp
	@Column(name="Created_Date")
	private LocalDateTime createdDate;

	@JsonIgnore
	@Column(name = "LAST_CHG_BY")
	private Long lastChangedBy;

	@JsonIgnore
	@UpdateTimestamp
	@Column(name="last_chg_date")
	private LocalDateTime lastChgDate;

}
