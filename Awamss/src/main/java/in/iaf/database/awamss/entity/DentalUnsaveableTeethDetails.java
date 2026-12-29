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
@Table(name="Dental_Unsaveable_Teeth_Dtl")
@Setter @Getter
public class DentalUnsaveableTeethDetails implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="UT_ID")
	@SequenceGenerator(name = "unsaveableTeethSeq", sequenceName = "SEQ_DENTAL_UNSAVE_TEETH_DTL", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="unsaveableTeethSeq")
	private Long id;

	@Column(name = "UL_1")
	private Boolean unsaveableTeethUL1;

	@Column(name = "UL_2")
	private Boolean unsaveableTeethUL2;

	@Column(name = "UL_3")
	private Boolean unsaveableTeethUL3;

	@Column(name = "UL_4")
	private Boolean unsaveableTeethUL4;

	@Column(name = "UL_5")
	private Boolean unsaveableTeethUL5;

	@Column(name = "UL_6")
	private Boolean unsaveableTeethUL6;

	@Column(name = "UL_7")
	private Boolean unsaveableTeethUL7;

	@Column(name = "UL_8")
	private Boolean unsaveableTeethUL8;

	@Column(name = "UR_1")
	private Boolean unsaveableTeethUR1;

	@Column(name = "UR_2")
	private Boolean unsaveableTeethUR2;

	@Column(name = "UR_3")
	private Boolean unsaveableTeethUR3;

	@Column(name = "UR_4")
	private Boolean unsaveableTeethUR4;

	@Column(name = "UR_5")
	private Boolean unsaveableTeethUR5;

	@Column(name = "UR_6")
	private Boolean unsaveableTeethUR6;

	@Column(name = "UR_7")
	private Boolean unsaveableTeethUR7;

	@Column(name = "UR_8")
	private Boolean unsaveableTeethUR8;

	@Column(name = "LL_1")
	private Boolean unsaveableTeethLL1;

	@Column(name = "LL_2")
	private Boolean unsaveableTeethLL2;

	@Column(name = "LL_3")
	private Boolean unsaveableTeethLL3;

	@Column(name = "LL_4")
	private Boolean unsaveableTeethLL4;

	@Column(name = "LL_5")
	private Boolean unsaveableTeethLL5;

	@Column(name = "LL_6")
	private Boolean unsaveableTeethLL6;

	@Column(name = "LL_7")
	private Boolean unsaveableTeethLL7;

	@Column(name = "LL_8")
	private Boolean unsaveableTeethLL8;

	@Column(name = "LR_1")
	private Boolean unsaveableTeethLR1;

	@Column(name = "LR_2")
	private Boolean unsaveableTeethLR2;

	@Column(name = "LR_3")
	private Boolean unsaveableTeethLR3;

	@Column(name = "LR_4")
	private Boolean unsaveableTeethLR4;

	@Column(name = "LR_5")
	private Boolean unsaveableTeethLR5;

	@Column(name = "LR_6")
	private Boolean unsaveableTeethLR6;

	@Column(name = "LR_7")
	private Boolean unsaveableTeethLR7;

	@Column(name = "LR_8")
	private Boolean unsaveableTeethLR8;

	@OneToOne(optional = false,fetch = FetchType.LAZY)
	@JoinColumn(name="Dental_Id")
	private DentalDetails dentalDetails;

}
