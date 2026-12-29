package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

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
@Table(name = "MEDICAL_BOARD_DETAILS")
public class MedicalBoardDetail implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@SequenceGenerator(name = "MedicalBoardDetail", sequenceName = "SEQ_MEDICAL_BOARD_DETAILS", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "MedicalBoardDetail")
	private Long id;
	
	@Column(name="Appointment_Id", nullable=false, length=10)
	private Long appointmentId;

	@Column(name = "Brief_Summary_of_case")
	private String briefSummaryOfCase;

	@Column(name = "PRESENT_CONDITION")
	private String presentCondition;

	@Column(name = "referred_specialist")
	private String referredSpecialist;
	
	@Column(name = "referred_hospital")
	private String referredHospital;
	
	@Column(name = "DATE_OF_NEXT_BOARD")
	private Date dateOfNextBoard;
	
	@Column(name = "PLACE_OF_NEXT_BOARD")
	private String placeOfNextBoard;
	
	@Column(name = "Referral_Purpose")
	private String referralPurpose;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "Appointment_Id",referencedColumnName ="Appointment_Id",insertable=false,updatable=false)
	private AppointmentRegister appointmetRegister;

}