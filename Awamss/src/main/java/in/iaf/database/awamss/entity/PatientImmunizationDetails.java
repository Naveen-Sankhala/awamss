package in.iaf.database.awamss.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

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
@Table(name = "PATIENT_IMMUNIZATION_DETAILS")
@Setter
@Getter
public class PatientImmunizationDetails {

	@Id
	@Column(name = "PATIENT_IMM_DETAIL_ID")
	@SequenceGenerator(name = "ImmunizationSequence", sequenceName = "SEQ_Immunization", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ImmunizationSequence")
	private Long patinetImmDetailId;

	@JsonIgnore
	@Column(name = "Patient_Id")
	private Long patientId;

	@Column(name = "IMMUNIZATION_ID")
	private Long immunizationId;

	@ManyToOne
	@JoinColumn(name = "IMMUNIZATION_ID", insertable = false, updatable = false)
	private MasImmunization masImmunization;

	@Temporal(TemporalType.DATE)
	@Column(name = "IMMUNIZATION_DATE")
	private Date immunizationDate;

	@Column(name = "REMARKS")
	private String remarks;

	@JsonIgnore
	@Column(name = "LAST_CHG_BY")
	private Long lastChgBy;

	@JsonIgnore
	@Temporal(TemporalType.DATE)
	@Column(name = "LAST_CHG_DATE")
	private Date lastChgDate;

	@JsonIgnore
	@Column(name = "HOSPITAL_ID")
	private Long hospitalId;

	@Column(name = "Dose")
	private String dose;

	@Column(name = "Route")
	private String route;

	@Column(name = "Batch_No")
	private String batchNo;

	@Temporal(TemporalType.DATE)
	@Column(name = "DOM")
	private Date dateOFManufacture;

	@Temporal(TemporalType.DATE)
	@Column(name = "DOE")
	private Date dateOFExpiry;

	@Temporal(TemporalType.DATE)
	@Column(name = "DUE_DATE")
	private Date dueDate;

	@JsonIgnore
	@Column(name = "status")
	private String status;

}
