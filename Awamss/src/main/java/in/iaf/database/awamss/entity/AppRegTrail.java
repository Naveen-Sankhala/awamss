package in.iaf.database.awamss.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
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
@Table(name="AppReg_Trail")
@Setter @Getter
public class AppRegTrail {

	@Id
	@Column(name="Id")
	@SequenceGenerator(name = "AppRegTrailSequence", sequenceName = "SEQ_AppReg_Trail", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="AppRegTrailSequence")
	private Long id;
	
	
	@Column(name="Appointment_Id", nullable=false, length=10)
	private Long appointmentId;
	
	@Column(name="MA_Id", nullable=true, length=10)
	private Long maId;
	
	@Column(name="MA_ApproveDate")
	private LocalDateTime maApproveDate;
	
	@Column(name="MO_Id", nullable=true, length=10)
	private Long moId;
	
	@Column(name="MO_ApproveDate")
	private LocalDateTime moApproveDate;
	
	@Column(name="MOMB1_ID", nullable=true, length=10)
	private Long moMBOneId;
	
	@Column(name="MOMB1_DATE")
	private LocalDateTime moMBOneDate;
	
	@Column(name="MOMB2_ID", nullable=true, length=10)
	private Long moMBTwoId;
	
	@Column(name="MOMB2_DATE")
	private LocalDateTime moMBTwoDate;
     
	@Column(name="POMB_ID", nullable=true, length=10)
	private Long poMBId;
	
	@Column(name="POMB_DATE")
	private LocalDateTime poMBDate;
	
	@Column(name="SMO_Id", nullable=true, length=10)
	private Long smoId;
	
	@Column(name="SMO_ApproveDate")
	private LocalDateTime smoApproveDate;
	
	@Column(name="CI_Id", nullable=true, length=10)
	private Long ciId;
	
	@Column(name="CI_ApproveDate")
	private LocalDateTime ciApproveDate;
	
	@Column(name="COMM_APPROVER_Id", nullable=true, length=10)
	private Long commApproverId;
	
	@Column(name="COMM_APPROVER_ApproveDate")
	private LocalDateTime commApproverApproveDate;
	
	@Column(name="AFROIC_Id", nullable=true, length=10)
	private Long afroICId;
	
	@Column(name="AFROIC_ApproveDate")
	private LocalDateTime afroICApproveDate;
	
	@Column(name="AFRO_APPROVER_Id", nullable=true, length=10)
	private Long afroApproverId;
	
	@Column(name="AFRO_APPROVER_ApproveDate")
	private LocalDateTime afroApproverApproveDate;
	
	@Column(name="AHQIC_Id", nullable=true, length=10)
	private Long ahqICId;
	
	@Column(name="AHQIC_ApproveDate")
	private LocalDateTime ahqICApproveDate;
	
	@Column(name="AHQ_APPROVER_Id", nullable=true, length=10)
	private Long ahqApproverId;
	
	@Column(name="AHQ_APPROVER_ApproveDate")
	private LocalDateTime ahqApproverApproveDate;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "Appointment_Id",referencedColumnName ="Appointment_Id",insertable=false,updatable=false)
	private AppointmentRegister appointmetRegister;

	
}
