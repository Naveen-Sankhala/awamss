package in.iaf.database.awamss.entity;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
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
@Table(name = "MAS_INVESTIGATION")
@Setter @Getter
public class MasInvestigation {

	@JsonIgnore
	@Id
	@Column(name="Investigation_Id")
	private Long investigationId;

	@Column(name="Investigation_Name")
	private String investigationName;

	@JsonIgnore
	@Column(name="Status")
	private String status;

	@JsonIgnore
	@Column(name="Uom_Id")
	private Long uomId;

	@JsonIgnore
	@Column(name="Confidential")
	private String confidential;

	@JsonIgnore
	@Column(name="Appear_In_Discharge_Summary")
	private String appearInDischargeSummary ;

	@JsonIgnore
	@Column(name="Investigation_Type")
	private String investigationType;

	@JsonIgnore
	@Column(name="Multiple_Results")
	private String multipleResults;

	@JsonIgnore
	@Column(name="Quantity")
	private String quantity;

	@JsonIgnore
	@Column(name="Charge_Code_Id")
	private Long chargeCodeId;

	@JsonIgnore
	@Column(name="Sample_Id")
	private Long sampleId;

	@JsonIgnore
	@Column(name="Normal_Value")
	private String normalValue ; 

	@JsonIgnore
	@Column(name="Last_Chg_By")
	private String lastChgBy; 

	@JsonIgnore
	@Column(name="Last_Chg_Date")
	private Date lastChgDate ; 

	@JsonIgnore
	@Column(name="Main_Chargecode_Id")
	private Long mainChargecodeId; 

	@JsonIgnore
	@Column(name="Sub_Chargecode_Id")
	private Long subChargecodeId; 

	@JsonIgnore
	@Column(name="Appointment_Required")
	private String appointmentRequired; 

	@JsonIgnore
	@Column(name="Equipment_Id")
	private String equipmentId;

	@Column(name="Min_Normal_Value")
	private String minNormalValue; 

	@Column(name="Max_Normal_Value")
	private String maxNormalValue; 

	@JsonIgnore
	@Column(name="Collection_Id")
	private Long collectionId; 

	@JsonIgnore
	@Column(name="Test_Order_No")
	private Integer testOrderNo; 

	@JsonIgnore
	@Column(name="Number_OR_STRING")
	private String numberOrString;

	@JsonIgnore
	@Column(name="Blood_Bank_Screen_Test")
	private String bloodBankScreenTest; 

	@JsonIgnore
	@Column(name="Blood_Reaction_Test")
	private String bloodReactionTest; 

	@JsonIgnore
	@Column(name="Instructions")
	private String instructions;

	@JsonIgnore
	@Column(name="Report_Type_Id")
	private String reportTypeId; 

	@JsonIgnore
	@Column(name="Summary_Type_Id")
	private String summaryTypeId ; 

	@JsonIgnore
	@Column(name="Bld_Bank_Grouping_Test")
	private String bldBankGroupingTest; 

	@JsonIgnore
	@Column(name="Critical_Max_Value")
	private String criticalMaxValue; 

	@JsonIgnore
	@Column(name="Critical_Min_Value")
	private String criticalMinValue; 

	@JsonIgnore
	@Column(name="Short_Name")
	private String shortName; 

	@JsonIgnore
	@Column(name="Test_Sequence")
	private Integer testSequence;
	
	@JsonIgnore
	@OneToMany(mappedBy="masInvestigation",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private List<MasSubInvestigation> masSubInvestigation;

}
