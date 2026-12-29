package in.iaf.medicalExam.bo;

import java.util.Date;

import javax.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class DentalDetailsBo {
	
	private long dentalId;
	//private Integer appointmentId;
	private String 	patientName;
	private String 	patientServiceNo;
	private String 	rankName;
	private String 	patientHINNO;
	private String 	relationName;
	private String  patientUnitName ;
	private String  patientBranchId ;
	private Date  	patientDOB ;
	private Date  	patientDOC ;
	private String  patientGender ;
	private String  patientCommType ;
	private String 	occationName;
	private String 	prevMedicalCat;
	private String	pastMedHist;
	
	@NotNull
	private Integer totalNoOfTeeth;
	@NotNull
	private Integer totalNoOfDefectiveTeeth;
	@NotNull
	private Integer totalNoOfDentalPoints;
	@NotNull
	private Integer	totalMissing;
	@NotNull
	private Integer totalUnsaveable;
	
	@NotNull
	private String 	conditionOfGums;
	
	@NotNull
	private String 	remarks;
	
	
	private long missingTeethId;
	@NotNull
	private Boolean missedTeethUL1;
	@NotNull
	private Boolean missedTeethUL2;
	@NotNull
	private Boolean missedTeethUL3;
	@NotNull
	private Boolean missedTeethUL4;
	@NotNull
	private Boolean missedTeethUL5;
	@NotNull
	private Boolean missedTeethUL6;
	@NotNull
	private Boolean missedTeethUL7;
	@NotNull
	private Boolean missedTeethUL8;
	@NotNull
	private Boolean missedTeethUR1;
	@NotNull
	private Boolean missedTeethUR2;
	@NotNull
	private Boolean missedTeethUR3;
	@NotNull
	private Boolean missedTeethUR4;
	@NotNull
	private Boolean missedTeethUR5;
	@NotNull
	private Boolean missedTeethUR6;
	@NotNull
	private Boolean missedTeethUR7;
	@NotNull
	private Boolean missedTeethUR8;
	@NotNull
	private Boolean missedTeethLL1;
	@NotNull
	private Boolean missedTeethLL2;
	@NotNull
	private Boolean missedTeethLL3;
	@NotNull
	private Boolean missedTeethLL4;
	@NotNull
	private Boolean missedTeethLL5;
	@NotNull
	private Boolean missedTeethLL6;
	@NotNull
	private Boolean missedTeethLL7;
	@NotNull
	private Boolean missedTeethLL8;
	@NotNull
	private Boolean missedTeethLR1;
	@NotNull
	private Boolean missedTeethLR2;
	@NotNull
	private Boolean missedTeethLR3;
	@NotNull
	private Boolean missedTeethLR4;
	@NotNull
	private Boolean missedTeethLR5;
	@NotNull
	private Boolean missedTeethLR6;
	@NotNull
	private Boolean missedTeethLR7;
	@NotNull
	private Boolean missedTeethLR8;
	
	private long unsaveableTeethId;
	@NotNull
	private Boolean unsaveableTeethUL1;
	@NotNull
	private Boolean unsaveableTeethUL2;
	@NotNull
	private Boolean unsaveableTeethUL3;
	@NotNull
	private Boolean unsaveableTeethUL4;
	@NotNull
	private Boolean unsaveableTeethUL5;
	@NotNull
	private Boolean unsaveableTeethUL6;
	@NotNull
	private Boolean unsaveableTeethUL7;
	@NotNull
	private Boolean unsaveableTeethUL8;
	@NotNull
	private Boolean unsaveableTeethUR1;
	@NotNull
	private Boolean unsaveableTeethUR2;
	@NotNull
	private Boolean unsaveableTeethUR3;
	@NotNull
	private Boolean unsaveableTeethUR4;
	@NotNull
	private Boolean unsaveableTeethUR5;
	@NotNull
	private Boolean unsaveableTeethUR6;
	@NotNull
	private Boolean unsaveableTeethUR7;
	@NotNull
	private Boolean unsaveableTeethUR8;
	@NotNull
	private Boolean unsaveableTeethLL1;
	@NotNull
	private Boolean unsaveableTeethLL2;
	@NotNull
	private Boolean unsaveableTeethLL3;
	@NotNull
	private Boolean unsaveableTeethLL4;
	@NotNull
	private Boolean unsaveableTeethLL5;
	@NotNull
	private Boolean unsaveableTeethLL6;
	@NotNull
	private Boolean unsaveableTeethLL7;
	@NotNull
	private Boolean unsaveableTeethLL8;
	@NotNull
	private Boolean unsaveableTeethLR1;
	@NotNull
	private Boolean unsaveableTeethLR2;
	@NotNull
	private Boolean unsaveableTeethLR3;
	@NotNull
	private Boolean unsaveableTeethLR4;
	@NotNull
	private Boolean unsaveableTeethLR5;
	@NotNull
	private Boolean unsaveableTeethLR6;
	@NotNull
	private Boolean unsaveableTeethLR7;
	@NotNull
	private Boolean unsaveableTeethLR8;
	@NotNull
	private long medicalOfficerID;
	
	private String medicalOfficer;

}
