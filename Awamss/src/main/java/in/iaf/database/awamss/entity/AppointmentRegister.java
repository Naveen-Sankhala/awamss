package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedStoredProcedureQuery;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.ParameterMode;
import javax.persistence.SequenceGenerator;
import javax.persistence.StoredProcedureParameter;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.CreationTimestamp;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Shubham Gupta
 *
 */

@ApiIgnore
@Entity
@Table(name="Appointment_Register")
@NamedStoredProcedureQuery(name = "GET_3B_DATA", procedureName = "GET_3B_DATA",resultClasses ={
		Patient.class,DentalDetails.class,InvestigationHeader.class,SysExam.class,EyeEnt.class,PatientImmunizationDetails.class,LifeStyleFactors.class },
parameters = {
		@StoredProcedureParameter(mode = ParameterMode.IN, name = "L_AAPID", type = Integer.class),
		@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "CUR1", type = Patient.class),
		@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "CUR2", type = DentalDetails.class),
		@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "CUR3", type = InvestigationHeader.class),
		@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "CUR4", type = SysExam.class),
		@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "CUR5", type = EyeEnt.class),
		@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "CUR6", type = PatientImmunizationDetails.class),
		@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "CUR7", type = LifeStyleFactors.class)
})
@Setter @Getter
public class AppointmentRegister implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 889544081163001095L;

	@Id
	@Column(name="Appointment_Id")
	@SequenceGenerator(name = "AppointmetRegisterSequence", sequenceName = "SEQ_APPOINTMENT_REGISTER", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="AppointmetRegisterSequence")
	private Long appointmentId;
	
	@NotNull
	@Column(name="Patient_Id" )
	private Long patientId;
	
	@NotNull
	@Column(name="Appointment_Type")
	private String appointmentType;
	
	@NotNull
	@Column(name = "Occation_Id")
	private Long occationId;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "Occation_Id",insertable=false,updatable=false)
	private MasOccation masOccation;
	
	@CreationTimestamp
	@Column(name="Appointment_Date")
	private LocalDateTime appointmentDate;
	
	@Column(name="Approved_Date")
	private LocalDateTime approveDate;
	
	@Column(name="Approved_By")
	private Long approvedBy;
	
	@Column(name = "Status_Id")
	private Long statusId;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "Status_Id",insertable=false,updatable=false)
	private MasStatus masStatus;
	
	@Column(name = "Hospital_Id")
	private Long hospitalId;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "Hospital_Id",insertable=false,updatable=false)
	private MasHospital masHospital;
	
	@Column(name = "Is_Opinion")
	private Boolean isOpinion;
	
	@Column(name = "CATEGORY_ID")
	private Long categoryId;
	
	@CreationTimestamp
	@Column(name="created_date")
	private LocalDateTime createdDate;
	
	@Column(name="Created_By")
	private Long createdBy;
	
	@Column(name="PERUSING_DATE")
	private LocalDateTime perusingDate;
	
	@Column(name="IsPermanent")
	private Boolean isPermanent;
	
	@Column(name="Dis_Period_In_Weeks")
	private Integer disPeriodInWeeks;
	
	@Column(name="MedCat_Effective_From")
	private Date medCatEffectiveFrom;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="CATEGORY_ID",insertable=false,updatable=false)
	private CATEGORY category;
	
	@OneToOne(mappedBy="appointmetRegister",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private DentalDetails dentalDetails;
	
	@OneToMany(mappedBy="appointmetRegister",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private List<InvestigationHeader> investigationHeader;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="Patient_Id",referencedColumnName ="Patient_Id",insertable=false,updatable=false)
	private Patient patient;
	
	@OneToOne(mappedBy="appointmetRegister",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private EyeEnt eyeEnt;
	
	@OneToOne(mappedBy="appointmetRegister",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private SysExam sysExam;
	
	@OneToOne(mappedBy="appointmetRegister",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private LifeStyleFactors lifeStyleFactors;
	
	@OneToOne(mappedBy="appointmetRegister",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private AppRegTrail appRegTrail ;
	
	@OneToOne(mappedBy="appointmetRegister",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private MedicalBoardDetail medicalBoardDetail;
	
	@OneToMany(mappedBy="appointmentRegister",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private List<PatientDisability> patientDisabilityList;
	
	@OneToMany(mappedBy="appointmentRegister",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private List<MedicalBoardDocumentDetail> mBoardDocumentDetail;
	
	/*
	 * //getter method to retrieve the parent id in the child entity public String
	 * getMasEmployee_empHinNo(){ return masEmployee.getEmpHinNo(); }
	 */
	
	@OneToMany(mappedBy="appointmentRegister",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private List<ArObservation> arObservationList;

	public AppointmentRegister() {

	}

}
	
		
		