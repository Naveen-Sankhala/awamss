package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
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
@Table(name="INVESTIGATION_HEADER")
@Setter @Getter
@NamedStoredProcedureQuery(name = "PROC_GET_LATEST_INV_DETAILS", procedureName = "PROC_GET_LATEST_INV_DETAILS",resultClasses = {
		InvestigationHeader.class
},
parameters = {
		@StoredProcedureParameter(mode = ParameterMode.IN, name = "V_PATIENT_ID", type = Long.class),
		//@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "CUR1", type = Patient.class),
		@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "CUR2", type = InvestigationDetails.class)
})
public class InvestigationHeader implements Serializable{


	/**
	 * 
	 */
	private static final long serialVersionUID = -1222343664564321901L;

	@Id
	@Column(name="HEADER_ID")
	@SequenceGenerator(name = "InvestigationHeaderSequence", sequenceName = "SEQ_INVESTIGATION_HEADER", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="InvestigationHeaderSequence")
	private Long headerId;

	@Column(name="APPOINTMENT_ID" )//Appointment_Id
	private Long appointmentId;
	
	@Column(name="PATIENT_ID" )
	private Long patientId;
	
	@Column(name="INVESTIGATION_ID" )
	private Long investigationId;
	
	@Column(name="INVESTIGATION_TYPE" )
	private String investigationType;
	
	@Column(name="INVESTIGATION_BY_APPLICATION" )
	private String investigationByApplication;

	@Column(name="STATUS_ID" )
	private Long statusId;

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "STATUS_ID",insertable=false,updatable=false)
	private MasStatus masStatus;

	@Column(name = "CREATED_BY")
	private Long createdBy;

	@CreationTimestamp
	@Column(name="CREATED_DATE")
	private LocalDateTime createdDate;

	@Column(name = "APPROVED_BY")
	private Long approvedBy;

	@Column(name="APPROVED_DATE")
	private LocalDateTime approvedDate;

	@JsonIgnore
	@ManyToOne(optional = false,fetch = FetchType.LAZY)
	@JoinColumn(name = "APPOINTMENT_ID" , insertable = false, updatable = false)
	private AppointmentRegister appointmetRegister;
	
	//@JsonIgnore
	@OneToOne
	@JoinColumn(name = "INVESTIGATION_ID",insertable=false,updatable=false)
	private MasInvestigation masInvestigation;

	@OneToMany(mappedBy="investigationHeader", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<InvestigationDetails> investigationDetailsList;


}
