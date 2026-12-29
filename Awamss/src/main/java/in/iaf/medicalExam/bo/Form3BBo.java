package in.iaf.medicalExam.bo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Range;

import in.iaf.database.awamss.entity.ArObservation;
import in.iaf.database.awamss.entity.InvestigationHeader;
import in.iaf.database.awamss.entity.PatientImmunizationDetails;
import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class Form3BBo {

	private long patientId;
	private String  patientName ;
	private String  patientHINNO ;
	private String  patientServiceNo ;
	private String  rankName ;
	private String  patientUnitName ;
	private String  patientRealation ;
	private String  patientService ;
	private String  patientBranchId ;
	
	@Temporal(TemporalType.DATE)
	private Date  	patientDOB ;
	private String  patientGender ;
	private String  patientCommType ;
	private String  patientAddress ;
	
	@Temporal(TemporalType.DATE)
	private Date  	patientDOC ;
	private String  patientContactNo ;
	private String  occationName;
	private String 	prevMedicalCat;
	private String	pastMedHist;
	@NotNull(message = "is required")
	@Min(value = 1, message = "Must be greater  then 1")
	private long newMedicalCatId;
	
	private Boolean isPermanent;
	private Integer disPeriodInWeeks;

	private long appointmentId;    

	/*table dental_details*/	
	//private Integer dentalId;
	private Integer totalNoOfTeeth;
	private Integer totalNoOfDefectiveTeeth;
	private Integer totalNoOfDentalPoints;
	private Integer totalMissing;
	private Integer totalUnsaveable;
	private String conditionOfGums;
	private String remarks;
	
	@NotNull(message = "is required")
	private Long medicalOfficerId;
	
	private String medicalOfficer;

	/*table dental_mising_teeth_dtl*/	
	private long dentalMtId;
	private Boolean missedTeethUL1;
	private Boolean missedTeethUL2;
	private Boolean missedTeethUL3;
	private Boolean missedTeethUL4;
	private Boolean missedTeethUL5;
	private Boolean missedTeethUL6;
	private Boolean missedTeethUL7;
	private Boolean missedTeethUL8;
	private Boolean missedTeethUR1;
	private Boolean missedTeethUR2;
	private Boolean missedTeethUR3;
	private Boolean missedTeethUR4;
	private Boolean missedTeethUR5;
	private Boolean missedTeethUR6;
	private Boolean missedTeethUR7;
	private Boolean missedTeethUR8;
	private Boolean missedTeethLL1;
	private Boolean missedTeethLL2;
	private Boolean missedTeethLL3;
	private Boolean missedTeethLL4;
	private Boolean missedTeethLL5;
	private Boolean missedTeethLL6;
	private Boolean missedTeethLL7;
	private Boolean missedTeethLL8;
	private Boolean missedTeethLR1;
	private Boolean missedTeethLR2;
	private Boolean missedTeethLR3;
	private Boolean missedTeethLR4;
	private Boolean missedTeethLR5;
	private Boolean missedTeethLR6;
	private Boolean missedTeethLR7;
	private Boolean missedTeethLR8;

	/*table dental_unsaveable_teeth_dtl*/
	private long dentalUtId;
	private Boolean unsaveableTeethUL1;
	private Boolean unsaveableTeethUL2;
	private Boolean unsaveableTeethUL3;
	private Boolean unsaveableTeethUL4;
	private Boolean unsaveableTeethUL5;
	private Boolean unsaveableTeethUL6;
	private Boolean unsaveableTeethUL7;
	private Boolean unsaveableTeethUL8;
	private Boolean unsaveableTeethUR1;
	private Boolean unsaveableTeethUR2;
	private Boolean unsaveableTeethUR3;
	private Boolean unsaveableTeethUR4;
	private Boolean unsaveableTeethUR5;
	private Boolean unsaveableTeethUR6;
	private Boolean unsaveableTeethUR7;
	private Boolean unsaveableTeethUR8;
	private Boolean unsaveableTeethLL1;
	private Boolean unsaveableTeethLL2;
	private Boolean unsaveableTeethLL3;
	private Boolean unsaveableTeethLL4;
	private Boolean unsaveableTeethLL5;
	private Boolean unsaveableTeethLL6;
	private Boolean unsaveableTeethLL7;
	private Boolean unsaveableTeethLL8;
	private Boolean unsaveableTeethLR1;
	private Boolean unsaveableTeethLR2;
	private Boolean unsaveableTeethLR3;
	private Boolean unsaveableTeethLR4;
	private Boolean unsaveableTeethLR5;
	private Boolean unsaveableTeethLR6;
	private Boolean unsaveableTeethLR7;
	private Boolean unsaveableTeethLR8;

	/*table investigation_header*/		
	private List<InvestigationHeader> investigationHeaderList;

	/*table immunization*/	
	private List<PatientImmunizationDetails> patientImmunizationDetails;


	/*table LIFESTYLEFACTORS	*/	
	//private Integer lifeStyleFactorsId;
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String coronaryRiskFactors ="Nil";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String allergies="NAD";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String alcohol ="Non-drinker";
	private Boolean isSmoker=false;
	private Boolean gt10Smoker =false;
	private Boolean isAdvice;
	private String observation;
	//private List<FamilyHistory> familyHistory;
	private ArrayList<Long> FamilyHistory;

	/*table SYS_EXAM*/	
	//private Integer sysExamId;
	private double phyCapHeight;
	private double phyCapWeight;
	private Integer phyCapIdealWeight;
	private String phyCapOverWeight;
	private double phyCapBMI;
	private double phyCapWaist;
	private double phyCapHip;
	private double phyCapWHR;
	private double PhyCapChestFullexpiration;
	private double phyCapRangeOfExpansion;
	private String phyCapSportsman="N";
	private Integer cardioPulse;
	private String cardioBP;
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String cardioPeripheralPulsation ="Normal";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String cardioHeartSize ="Normal";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String cardioSounds ="Normal";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String cardioRhythm ="Regular";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String respiratorySystem ="NAD";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String gastroLiver ="Not Palpable";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String gastroSpleen ="Not Palpable";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String centralHigherMentalFunction ="Normal";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String centralSpeech ="Normal";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String centralReflexes ="Normal";
	
	private String centralTremors ="Nil";
	private String centralSelfBalancing ="Fairly Steady";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String locomotorSystem ="NAD";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String spine ="NAD";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String hernia ="Nil";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String hydrocele ="Nil";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String hemorrhoids ="Nil";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String breast ="NAD";
	
	private String gynecologyMenstrualHistory ="NA";
	@Temporal(TemporalType.DATE)
	private Date gynecologyLMP;
	private Integer gynecologyNoOfPregnancy =0;
	private Integer gynecologyNoOfAbortions =0;
	private Integer gynecologyNoOfChildren =0;
	@Temporal(TemporalType.DATE)
	private Date gynecologyLastConfinementOn;
	private String gynecologyVaginalDischarge="Nil";
	private String gynecologyProlapse="Nil";
	private String gynecologyUSGAbdomen="Not Done";

	/*table eyeent*/

	//private Integer eyeEntId;
	private String visionDistVsnwithoutGlsR ="6/6";
	private String visionDistVsnWithoutGlsL ="6/6";
	private String visionDistVsnWithGlsR ="N/A";
	private String visionDistVsnWithGlsL ="N/A";
	private String visionNearVsnWithoutGlsR ="N6";
	private String visionNearVsnWithoutGlsL ="N6";
	private String visionNearVsnWithGlsR ="N/A";
	private String visionNearVsnWithGlsL ="N/A";
	private String visionColourPercaption ="II SH";
	
	@NotNull(message = "is required") 
	@Range(min=1, max=1000, message = "Size should be Between 1 to 1000")
	private Integer hearingFWR =600;
	
	@NotNull(message = "is required") 
	@Range(min=1, max=1000, message = "Size should be Between 1 to 1000")
	private Integer hearingFWL =600;
	
	@NotNull(message = "is required") 
	@Range(min=1, max=1000, message = "Size should be Between 1 to 1000")
	private Integer hearingFWBoth =600;
	@NotNull(message = "is required")
	@Range(min=1, max=1000, message = "Size should be Between 1 to 1000")
	private Integer hearingRCV =600;
	@NotNull(message = "is required") 
	@Range(min=1, max=1000, message = "Size should be Between 1 to 1000")
	private Integer hearingLCV =600;
	@NotNull(message = "is required")
	@Range(min=1, max=1000, message = "Size should be Between 1 to 1000")
	private Integer hearingCVBoth =600;
	
	private String hearingTympMembraneLeft ="Intact";
	private String hearingTympMembraneRight ="Intact";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String hearingMobilityR ="Normal";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String hearingMobilityL ="Normal";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String hearingNoseThroatSinuses ="NAD";
	@NotNull(message = "is required") @Size(min = 1,message = "is required")
	private String hearingAudiometryRecord ="Not Done";

	//BY ANITA
	/*table ArObservation for capturing observation*/	
	private List<ArObservation> arObservationDetails;

}
