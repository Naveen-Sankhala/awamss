package in.iaf.database.awamss.entity;

import java.io.Serializable;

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
@Table(name="Family_History")
@Setter @Getter
public class FamilyHistory implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -7756877273770399950L;

	@Id
	@Column(name="Id")
	@SequenceGenerator(name = "FamilyHistorySequence", sequenceName = "SEQ_Family_History", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="FamilyHistorySequence")
	private Long id;

	//@Column(name="Lifestylefactors_Id",length=10,nullable=false)
	//private Integer lifestylefactorsId;

	@Column(name="FamilyHistory_Id",length=10,nullable=false)
	private Long familyHistoryId;

	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "Lifestylefactors_Id", nullable = false)
	private LifeStyleFactors lifeStyleFactors;

	//getter method to retrieve the parent id in the child entity
	public Long getLifeStyleFactors_lifeStyleFactorsId(){
		return lifeStyleFactors.getLifeStyleFactorsId();
	}


	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "FamilyHistory_Id", nullable = false,insertable = false,updatable = false )
	private MasFamilyHistory masFamilyHistory;

	public FamilyHistory() {
		
	}

	public FamilyHistory(Long familyHistoryId, LifeStyleFactors lifeStyleFactors) {
		this.familyHistoryId = familyHistoryId;
		this.lifeStyleFactors = lifeStyleFactors;
	}
	

}
