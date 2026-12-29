package in.iaf.database.awamss.entity;

import java.io.Serializable;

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

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Shubham Gupta
 *
 */

@ApiIgnore
@Entity
@Table(name = "Dental_Missing_Teeth_Dtl")
@Setter @Getter
public class DentalMissingTeethDetails implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="MT_ID")
	@SequenceGenerator(name = "missingTeethSeq", sequenceName = "SEQ_DENTAL_MISSING_TEETH_DTL", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="missingTeethSeq")
	private Long id;

	@Column(name = "UL_1")
	private Boolean missedTeethUL1;

	@Column(name = "UL_2")
	private Boolean missedTeethUL2;

	@Column(name = "UL_3")
	private Boolean missedTeethUL3;

	@Column(name = "UL_4")
	private Boolean missedTeethUL4;

	@Column(name = "UL_5")
	private Boolean missedTeethUL5;

	@Column(name = "UL_6")
	private Boolean missedTeethUL6;

	@Column(name = "UL_7")
	private Boolean missedTeethUL7;

	@Column(name = "UL_8")
	private Boolean missedTeethUL8;

	@Column(name = "UR_1")
	private Boolean missedTeethUR1;

	@Column(name = "UR_2")
	private Boolean missedTeethUR2;

	@Column(name = "UR_3")
	private Boolean missedTeethUR3;

	@Column(name = "UR_4")
	private Boolean missedTeethUR4;

	@Column(name = "UR_5")
	private Boolean missedTeethUR5;

	@Column(name = "UR_6")
	private Boolean missedTeethUR6;

	@Column(name = "UR_7")
	private Boolean missedTeethUR7;

	@Column(name = "UR_8")
	private Boolean missedTeethUR8;

	@Column(name = "LL_1")
	private Boolean missedTeethLL1;

	@Column(name = "LL_2")
	private Boolean missedTeethLL2;

	@Column(name = "LL_3")
	private Boolean missedTeethLL3;

	@Column(name = "LL_4")
	private Boolean missedTeethLL4;

	@Column(name = "LL_5")
	private Boolean missedTeethLL5;

	@Column(name = "LL_6")
	private Boolean missedTeethLL6;

	@Column(name = "LL_7")
	private Boolean missedTeethLL7;

	@Column(name = "LL_8")
	private Boolean missedTeethLL8;

	@Column(name = "LR_1")
	private Boolean missedTeethLR1;

	@Column(name = "LR_2")
	private Boolean missedTeethLR2;

	@Column(name = "LR_3")
	private Boolean missedTeethLR3;

	@Column(name = "LR_4")
	private Boolean missedTeethLR4;

	@Column(name = "LR_5")
	private Boolean missedTeethLR5;

	@Column(name = "LR_6")
	private Boolean missedTeethLR6;

	@Column(name = "LR_7")
	private Boolean missedTeethLR7;

	@Column(name = "LR_8")
	private Boolean missedTeethLR8;

	@OneToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "Dental_Id")
	private DentalDetails dentalDetails;


}
