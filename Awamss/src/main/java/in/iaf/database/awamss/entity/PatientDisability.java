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
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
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
@Setter @Getter
@Entity
@Table(name="PATIENT_DISABILITIES")
public class PatientDisability implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7874027974490090932L;

	@Id
	@SequenceGenerator(name = "PatientDisabilitySequence", sequenceName = "SEQ_PATIENT_DISABILITIES", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="PatientDisabilitySequence")
	@Column(name="Disability_Id")
	private Long disabilityId;

	@Column(name="APPOINTMENT_ID")
	private Long appoinmentId;

	@Column(name="ICD_ID")
	private Long icdId;

	@Column(name="USER_DEFINED_ICD")
	private String userDefinedIcd;

	@Column(name="CATEGORY_ID")
	private Long categoryId;
	
	@Column(name="PREV_CATEGORY_ID")
	private Long prevCategoryId;

	@Column(name="DATE_OF_ORIGIN")
	private Date dateOfOrigin;

	@Column(name="PLACE_OF_ORIGIN")
	private String placeOfOrigin;
	
	@Column(name="PREV_MED_CAT_DATE")
	private Date previousMedCatDate;
	
	@Column(name="NEXT_MED_CAT_DATE")
	private Date nextMedCatDate;
	
	@Column(name="IsPermanent")
	private boolean isPermanent;
	
	@Column(name="Dis_Period_In_Weeks")
	private Integer disPeriodInWeeks;
	
	@Column(name = "IS_DISABILITY_SERVICE")
	private boolean isDisabilityService;
	
	@Column(name = "IS_DISABILITY_SERVICE_REMARK")
	private String isDisabilityServiceRemark;
	
	@Column(name = "IS_AGGRAVATED_SERVICE")
	private boolean isAggravatedService;
	
	@Column(name = "IS_AGGRAVATED_SERVICE_REMARK")
	private String isAggravatedServiceRemark;
	
	@Column(name = "PREV_DISABLEMENT_PERCENT")
	private Double previousDisablementPercent;
	
	@Column(name = "PRESENT_DISABLEMENT_PERCENT")
	private Double presentDisablementPercent ;
	
	@Column(name = "VARIATION_REASON")
	private String variationReason;
	
	@Column(name="IS_PREV_DISABILITY")
	private boolean isPrevDisability;
	
	@Column(name="CREATED_BY")
	private Long createdBy;

	@CreationTimestamp
	@Column(name="CREATED_DATE")
	private LocalDateTime createdDate;

	@JsonIgnore
	@Column(name="LAST_CHG_BY")
	private Long lastChgBy;

	@JsonIgnore
	@UpdateTimestamp
	@Column(name="LAST_CHG_DATE")
	private LocalDateTime lastChgDate;

	@JsonIgnore
	@Column(name="status")
	private String status;

	@OneToMany(cascade=CascadeType.ALL,fetch=FetchType.LAZY,mappedBy="patientDisability")
	private List<MbTreatment> mbTreatments;

	@OneToMany(cascade = CascadeType.ALL,fetch = FetchType.LAZY,mappedBy="patientDisability")
	private List<MbTreatAdvice> mbTreatAdvices;
	
	@OneToMany(cascade = CascadeType.ALL,fetch = FetchType.LAZY,mappedBy="patientDisability")
	private List<MedicalBoardRestrictionDetail> mbRestrictions;

	@OneToOne
	@JoinColumn(name="ICD_ID",insertable = false,updatable = false)
	private MasIcd masIcd;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "APPOINTMENT_ID",referencedColumnName = "Appointment_Id", nullable = false,insertable = false,updatable = false )
	private AppointmentRegister appointmentRegister;

}