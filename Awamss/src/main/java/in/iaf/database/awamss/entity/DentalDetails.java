package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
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
@Table(name = "DENTAL_DETAILS")
@Setter @Getter
public class DentalDetails implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="DENTAL_ID")
	@SequenceGenerator(name = "dentalDetailsSeq", sequenceName = "SEQ_DENTAL_DETAILS", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="dentalDetailsSeq")
	private Long dentalId;
    

	@Column(name = "Appointment_Id")
	private Long appointmentId;

	@Column(name = "Patient_Id")
	private Long patientId;

	@Column(name = "Total_No_of_Teeth")
	private Integer totalNoOfTeeth;

	@Column(name = "Total_No_of_Defective_Teeth")
	private Integer totalNoOfDefectiveTeeth;

	@Column(name = "Total_No_of_Dental_Points")
	private Integer totalNoOfDentalPoints;

	@Column(name = "Total_Missing")
	private Integer totalMissing;

	@Column(name = "Total_Unsaveable")
	private Integer totalUnsaveable;

	@Column(name = "Condition_of_Gums", length = 50)
	private String conditionOfGums="Healthy";

	@Column(name = "Remarks")
	private String remarks="Fit Dental";
	
	@Column(name = "MEDICAL_OFFICERID")
	private Long medicalOfficerId;
	
	@Column(name = "dental_hospital_id")
	private Long dentalHospitalId;

	@Column(name = "Status_Id")
	private Long statusId;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "Status_Id",insertable=false,updatable=false)
	private MasStatus masStatus;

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
	
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "Appointment_Id",referencedColumnName ="Appointment_Id",insertable=false,updatable=false)
	private AppointmentRegister appointmetRegister;

	@OneToOne(mappedBy="dentalDetails", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private DentalMissingTeethDetails dentalMissingTeethDetails;
	
    @OneToOne(mappedBy="dentalDetails", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private DentalUnsaveableTeethDetails dentalUnsaveableTeethDetails;

	public DentalDetails() {
		
	}

}
