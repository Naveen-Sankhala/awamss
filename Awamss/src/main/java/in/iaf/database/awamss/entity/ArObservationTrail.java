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

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;


@ApiIgnore
@Entity
@Table(name="Ar_Observation_Trail")
@Setter @Getter
public class ArObservationTrail {
	
	@Id
	@Column(name="Trail_Id")
	@SequenceGenerator(name = "ArObservationTrail", sequenceName = "SEQ_Ar_Observation_Trail", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="ArObservationTrail")
	private Long trailId;
	
	@Column(name="Observation_Id", nullable = false)
	private Long observationId;
	
	@JsonIgnore
	@Column(name="Appointment_Id", nullable = false)
	private Long appointmentId;
	
	@JsonIgnore
	@Column(name="Field_Id", nullable = true)
	private Long fieldId;
	
	@Column(name="Observation", nullable = false, length = 1000)
	private String observation;
	
	@Column(name="Last_Reply", length = 500)
	private String lastReply;
	
	@JsonIgnore
	@Column(name = "Hospital_Id")
	private Long hospitalId;
		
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
	
	/*@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="Observation_Id",insertable=false,updatable=false)
	private ArObservation arObservation;*/
	
}
