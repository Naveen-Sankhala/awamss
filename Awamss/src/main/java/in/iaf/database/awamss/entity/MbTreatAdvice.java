package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Entity
@Setter @Getter
@Table(name="MB_TREAT_ADVICE")
public class MbTreatAdvice implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@SequenceGenerator(name = "MBTreatmentAdvice", sequenceName = "SEQ_MB_TREAT_ADVICE", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MBTreatmentAdvice")
	private Long id;

	private String advice;
	
	@JsonIgnore
	@Column(name="CREATED_BY")
	private Long createdBy;
	
	@JsonIgnore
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
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="Disability_Id",nullable=true)
	private PatientDisability patientDisability;

	public MbTreatAdvice() {
	}

}