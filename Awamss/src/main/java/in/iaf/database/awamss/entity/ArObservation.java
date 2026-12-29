package in.iaf.database.awamss.entity;

import java.time.LocalDateTime;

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
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author
 *
 */

@ApiIgnore
@Entity
@Table(name="AR_OBSERVATION")
@Setter @Getter
public class ArObservation {

	@Id
	@Column(name="Observation_id")
	@SequenceGenerator(name = "ArObservationSequence", sequenceName = "SEQ_AR_OBSERVATION", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="ArObservationSequence")
	private Long observationId;
	
	@JsonIgnore
	@Column(name="Field_Id")
	private Long fieldId;
	
	@JsonIgnore
	@Column(name="Appointment_Id", nullable = false)
	private Long appointmentId;
	
	@NotNull(message = "is Required..")
	@Column(name="Observation", nullable = false, length = 1000)
	private String observation;
	
	@NotNull(message = "is Required..")
	@Column(name="Last_Reply", length = 500)
	private String lastReply;
		
	@NotNull(message = "is Required..")
	@Column(name = "Status", nullable = false, length = 1)
	private String status;
	
	@CreationTimestamp
	@Column(name="created_date")
	private LocalDateTime createdDate;
	
	@Column(name="Created_By")
	private Long createdBy;
	
	@Column(name="last_chg_by")
	private Long lastChgBy;
	
	@UpdateTimestamp
	@Column(name="last_chg_date")
	private LocalDateTime lastChgDate;
	
	@JsonIgnore
	@Column(name = "Hospital_Id")
	private Long hospitalId;
	
	@JsonIgnore
	@Column(name = "Action_Id")
	private Long actionId;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "Action_Id",insertable=false,updatable=false)
	private MasStatus masStatus;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "Hospital_Id",insertable=false,updatable=false)
	private MasHospital masHospital;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "last_chg_by",insertable=false,updatable=false)
	private Users users;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="Appointment_Id",insertable=false,updatable=false)
	private AppointmentRegister appointmentRegister;
	
	/*@OneToMany(mappedBy="arObservation",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private List<ArObservationTrail> arObservationTrailList;*/

}

