package in.iaf.medicalBoard.bo;

import java.util.Date;
import java.util.List;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;

import in.iaf.common.bo.PatientBo;
import in.iaf.database.awamss.entity.InvestigationHeader;
import in.iaf.database.awamss.entity.PatientDisability;
import lombok.Getter;
import lombok.Setter;

/**
 * @author Shubham Gupta
 *
 */

@Setter @Getter
public class CaseSheetBO {
	private Long appointmentId;
	private PatientBo patientDetails;

	private List<PatientDisability> patientDisability;

	private List<InvestigationHeader> investigationHeaderList;
	
	
	//MEDICAL_BOARD_DETAILS
	private String referredHospital;
	private String briefSummaryOfCase;
	private String presentCondition;
	private String referredSpecialist;
	private String referralPurpose;
	
	//SysExam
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
	@NotNull
	private String cardioPeripheralPulsation ="Normal";
	@NotNull
	private String cardioHeartSize ="Normal";
	@NotNull
	private String cardioSounds ="Normal";
	@NotNull
	private String cardioRhythm ="Regular";
	@NotNull
	private String respiratorySystem ="NAD";
	@NotNull
	private String gastroLiver ="Not Palpable";
	@NotNull
	private String gastroSpleen ="Not Palpable";
	@NotNull
	private String centralHigherMentalFunction ="Normal";
	@NotNull
	private String centralSpeech ="Normal";
	@NotNull
	private String centralReflexes ="Normal";
	
	private String centralTremors ="Nil";
	private String centralSelfBalancing ="Fairly Steady";
	@NotNull
	private String locomotorSystem ="NAD";
	@NotNull
	private String spine ="NAD";
	@NotNull
	private String hernia ="Nil";
	@NotNull
	private String hydrocele ="Nil";
	@NotNull
	private String hemorrhoids ="Nil";
	@NotNull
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

	private String visionDistVsnwithoutGlsR ="6/6";
	private String visionDistVsnWithoutGlsL ="6/6";
	private String visionDistVsnWithGlsR ="6/6";
	private String visionDistVsnWithGlsL ="6/6";
	private String visionNearVsnWithoutGlsR ="N6";
	private String visionNearVsnWithoutGlsL ="N6";
	private String visionNearVsnWithGlsR ="N6";
	private String visionNearVsnWithGlsL ="N6";
	private String visionColourPercaption ="II SH";
	@NotNull
	private Integer hearingFWR =600;
	@NotNull
	private Integer hearingFWL =600;
	@NotNull
	private Integer hearingFWBoth =600;
	@NotNull
	private Integer hearingRCV =600;
	@NotNull
	private Integer hearingLCV =600;
	@NotNull
	private Integer hearingCVBoth =600;
	
	private String hearingTympMembraneLeft ="Intact";
	private String hearingTympMembraneRight ="Intact";
	@NotNull
	private String hearingMobilityR ="Normal";
	@NotNull
	private String hearingMobilityL ="Normal";
	@NotNull
	private String hearingNoseThroatSinuses ="NAD";
	@NotNull
	private String hearingAudiometryRecord ="Not Done";
	
	/*table dental_details*/	
	//private Integer dentalId;
	private Integer totalNoOfTeeth;
	private Integer totalNoOfDefectiveTeeth;
	private Integer totalNoOfDentalPoints;
	private Integer totalMissing;
	private Integer totalUnsaveable;
	private String conditionOfGums;
	private String remarks;
	private long medicalOfficerId;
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



}
