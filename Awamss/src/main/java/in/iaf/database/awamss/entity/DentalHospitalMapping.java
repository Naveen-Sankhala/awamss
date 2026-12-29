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

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Shubham Gupta
 *
 */

@ApiIgnore
@Entity
@Table(name="Dental_Hospital_Mapping")
@Setter @Getter
public class DentalHospitalMapping {

	@Id
	@Column(name="DhMapping_Id")
	@SequenceGenerator(name = "DentalHospitalMappingSequence", sequenceName = "SEQ_Dental_Hospital_Mapping", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="Approver3BSettingSequence")
	private Long dhMappingId;
	
	@Column(name = "Dental_hospital_Id")    
	private Long dentalHospitalId;

	@Column(name = "hospital_Id")        
	private Long hospitalId;

	@Column(name = "Created_By")
	private Long createdBy;

	@CreationTimestamp
	@Column(name="Created_Date")
	private LocalDateTime createdDate;

	@Column(name = "Last_Chg_By")
	private Long lastChgBy;

	@UpdateTimestamp
	@Column(name="last_chg_date")
	private LocalDateTime lastChgDate;

}
