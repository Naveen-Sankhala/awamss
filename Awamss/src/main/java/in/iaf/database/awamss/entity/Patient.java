package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.CreationTimestamp;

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
@Table(name="Patient")
@Setter @Getter
public class Patient implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="Patient_Id")
	@SequenceGenerator(name = "PatientSequence", sequenceName = "SEQ_PATIENT", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="PatientSequence")
	private Long patientId;
	
	@Column(name="Patient_Name")
	private String patientName;

	@Column(name="Patient_HINNO", unique = true)
	private String patientHINNO;
	
	@Column(name="Patient_ServiceNo")
	private String patientServiceNo;
	
	@Column(name="Rank_Id")
	private Long rankId;
	
	@OneToOne
	@JoinColumn(name="Rank_Id",insertable = false,updatable = false)
	private MasRank masRank;
	
	@Column(name="Unit_Id")
	private Long unitId;
	
	@OneToOne
	@JoinColumn(name="Unit_Id",insertable = false,updatable = false)
	private MasUnit masUnit;	
	
	@Column(name="Relation_Id")
	private Long relationId;
	
	@OneToOne
	@JoinColumn(name="Relation_Id",insertable = false,updatable = false)
	private MasRelation masRelation;
	
	@Column(name="Service_Id")
	private Long serviceId;
	
	@Column(name="BT_ID")
	private Long btId;
	
	@OneToOne
	@JoinColumn(name="BT_ID",insertable = false,updatable = false)
	private MasBranchTrade masBranchTrade;
	
	@Temporal(TemporalType.DATE)
	@Column(name="Patient_DOB")
	private Date patientDOB;
	
	@Column(name="Patient_Gender")
	private String patientGender;
	
	@Column(name="SERVICE_STATUS_ID")
	private Long serviceStatusId;
	
	@Temporal(TemporalType.DATE)
	@Column(name="Patient_DOC")
	private Date patientDOC;
	
	@Column(name="Type_Of_Comm", nullable=false)
	private String typeOfComm;
	
	@Column(name="Patient_Address")
	private String patientAddress;
	
	@Column(name="Patient_ContactNo")
	private String patientContactNo;
		
	@Column(name = "Status")
	private String status;
	
	@Column(name="Is_AirCrew")
	private Boolean isAirCrew;
	
	@Column(name="BLOOD_GROUP_ID")
	private Long bloodGroupId;
	
	@Column(name="Patient_Pancard_No")
	private String patientPanCardNo;
	
	@Column(name="Patient_Aadharno")
	private Long patientAadharNo;
	
	@Column(name="Patient_Residence_Address")
	private String residenceAddress;
	
	@Column(name="Patient_Chksuffix")
	private String patientChksuffix;
	
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "SERVICE_STATUS_ID",insertable=false,updatable=false)
	private MasServiceType masServiceType;
	
	@CreationTimestamp
	@Column(name="Created_Date")
	private LocalDateTime createdDate;
	
	@OneToMany(mappedBy="patient",fetch = FetchType.LAZY)
	private List<AppointmentRegister> appointmetRegister;
	
	public Patient() {
		
	}

}

