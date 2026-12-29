package in.iaf.database.awamss.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Shubham Gupta
 *
 */

@ApiIgnore
@Entity
@Table(name="User_Hospitals")
@Setter @Getter
public class UserHospitals {

	@Id
	@Column(name="UserHospital_Id")
	@SequenceGenerator(name = "UserHospitalsSequence", sequenceName = "SEQ_USER_HOSPITALS", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="UserHospitalsSequence")
	private Long userHospitalId;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="USER_ID",nullable = false)	
	private Users users;
	
	@Column(name="HOSPITAL_ID")
	private Long hospitalId;
	
	@ManyToOne
	@JoinColumn(name="HOSPITAL_ID",insertable=false,updatable=false)
	private MasHospital masHospital;
	
	@Column(name = "Status")
	private String status;
	
	@Column(name = "CREATED_BY")
	private Long createdBy;

	@CreationTimestamp
	@Column(name="Created_Date")
	private LocalDateTime createdDate;

	@Column(name = "LAST_CHG_BY")
	private Long lastChangedBy;

	@UpdateTimestamp
	@Column(name="last_chg_date")
	private LocalDateTime lastChgDate;
	
}
