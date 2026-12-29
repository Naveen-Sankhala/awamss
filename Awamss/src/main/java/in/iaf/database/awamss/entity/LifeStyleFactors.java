package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Shubham Gupta
 *
 */

@ApiIgnore
@Entity
@Table(name="LifeStyleFactors")
@Setter @Getter
public class LifeStyleFactors implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -9063945852642011152L;

	@Id
	@Column(name="LifeStyleFactors_Id")
	@SequenceGenerator(name = "LifeStyleFactorsSequence", sequenceName = "SEQ_LIFESTYLEFACTORS", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="LifeStyleFactorsSequence")
	private Long lifeStyleFactorsId;

	@Column(name="Coronary_Risk_Factors")
	private String coronaryRiskFactors;

	@Column(name="Allergies")		
	private String allergies;

	@Column(name="Alcohol")			
	private String alcohol;
	
	@NotNull
	@Column(name="isSmoker")			
	private Boolean isSmoker;
	
	@Column(name="gt10Smoker")			
	private Boolean gt10Smoker;
	
	@NotNull
	@Column(name="isAdvice")			
	private Boolean isAdvice;
	
	@NotNull
	@Column(name="Observation")			
	private String observation;

	@NotNull
	@Column(name="Appointment_Id")       
	private Long appointmentId;

	@NotNull
	@Column(name="Status")        
	private String status;
	
	@OneToMany(mappedBy="lifeStyleFactors",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private List<FamilyHistory> familyHistory;

	@OneToOne(optional = false,fetch = FetchType.LAZY)
	@JoinColumn(name = "Appointment_Id" , insertable = false, updatable = false)
	private AppointmentRegister appointmetRegister;

	public LifeStyleFactors() {
		
	}

}
