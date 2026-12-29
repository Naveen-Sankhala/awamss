package in.iaf.database.awamss.entity;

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
@Setter @Getter
@Table(name = "MEDICAL_BOARD_RESTRICTION_DTL")
public class MedicalBoardRestrictionDetail {
	
	@Id
	@SequenceGenerator(name = "MBRestrictionDetail", sequenceName = "SEQ_MB_RESTRICTION_DTL", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "MBRestrictionDetail")
	private Long id;
	
	@Column(name = "RESTRICTION_ID")
	private Long restrictionId;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="DISABILITY_Id", nullable=true)
	private PatientDisability patientDisability;

}
