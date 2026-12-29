package in.iaf.common.bo;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

/**
 * @author Shubham Gupta
 *
 */

@Setter @Getter
public class PatientBo {

	private Long patientId;
	private String 	patientName;
	private String 	patientServiceNo;
	private String 	rankName;
	private Long 	rankId;
	private Long 	relationId;
	private String 	relationName;
	private String 	patientHINNO;	
	private String  patientUnitName ;
	private String 	patientBranchTrade;
	private Date  	patientDOB ;
	private String  patientGender ;
	private String  patientAddress ;  //private String 	permanentAddress;
	private Date  	patientDOC;
	private String  patientContactNo ;
	private String 	patientCommType;
	private String 	prevMedicalCat;
	private String	pastMedHist;
	private String 	patientPanCardNo;
	private Long 	patientAadharNo;
	private String 	residenceAddress;
	private String 	patientChksuffix;

}
