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
@Table(name="Approver3B_Setting")
@Setter @Getter
public class Approver3BSetting {

	@Id
	@Column(name="Approver3B_Id")
	@SequenceGenerator(name = "Approver3BSettingSequence", sequenceName = "SEQ_Approver3B_Setting", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="Approver3BSettingSequence")
	private Long approver3BId;
	
	@Column(name = "is3BApprover")    
	private boolean is3BApprover;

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
