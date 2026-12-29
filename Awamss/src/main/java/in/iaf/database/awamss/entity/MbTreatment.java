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
@Table(name = "MB_TREATMENT")

public class MbTreatment implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@SequenceGenerator(name = "seqMbTreatment", sequenceName = "SEQ_MB_TREATMENT", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqMbTreatment")
	private Long id;
	
	private String remark;
	
	@JsonIgnore
	@Column(name = "CREATED_BY")
	private Long createdBy;
	
	@JsonIgnore
	@CreationTimestamp
	@Column(name = "CREATED_DATE")
	private LocalDateTime createdDate;
	
	@JsonIgnore
	@Column(name = "LAST_CHG_BY")
	private Long lastChgBy;
	
	@JsonIgnore
	@UpdateTimestamp
	@Column(name = "LAST_CHG_DATE")
	private LocalDateTime lastChgDate;
	
	@Column(name = "FREQUENCY_ID")
	private Long frequencyId;

	@ManyToOne
	@JoinColumn(name = "FREQUENCY_ID",insertable = false,updatable = false)
	private MasFrequency masFrequency;
	
	@Column(name = "ITEM_ID")
	private Long itemId;
	
	@ManyToOne
	@JoinColumn(name = "ITEM_ID",insertable = false,updatable = false)
	private MasStoreItem masStoreItem;
	
	@Column(name = "user_defined_drug")
	private String userDefinedDrug;
    
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "Disability_Id", referencedColumnName = "Disability_Id", nullable=false )
	private PatientDisability patientDisability;

	public MbTreatment() {
	}

	
}