package in.iaf.database.awamss.entity;

import java.io.Serializable;
import javax.persistence.*;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

import java.time.LocalDateTime;


/**
 * The persistent class for the SIEZE_3BDATA database table.
 * 
 */
@ApiIgnore
@Entity
@Table(name="SIEZE_3BDATA")
@NamedQuery(name="Sieze3bdata.findAll", query="SELECT s FROM Sieze3bdata s")
@Setter @Getter
public class Sieze3bdata implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@SequenceGenerator(name="SIEZE_3BDATA_SIEZEID_GENERATOR" )
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="SIEZE_3BDATA_SIEZEID_GENERATOR")
	@Column(name="SIEZE_ID")
	private Long siezeId;

	private int age;

	private String allergies;

	@Column(name="AME_DATE")
	private LocalDateTime ameDate;

	@Column(name="APPOINTMENT_ID")
	private Long appointmentId;

	@Column(name="BLOOD_GROUP_ID")
	private Long bloodGroupId;

	@Column(name="BRANCH_TRADE")
	private String branchTrade;

	private String breast;

	@Column(name="CARDIO_BP")
	private String cardioBp;

	@Column(name="CARDIO_HEART_SIZE")
	private String cardioHeartSize;

	@Column(name="CARDIO_PERIPHERAL_PULSATION")
	private String cardioPeripheralPulsation;

	@Column(name="CARDIO_PULSE")
	private Long cardioPulse;

	@Column(name="CARDIO_RHYTHM")
	private String cardioRhythm;

	@Column(name="CARDIO_SOUNDS")
	private String cardioSounds;

	@Column(name="CENTRAL_HIGHER_MENTAL_FUNCTION")
	private String centralHigherMentalFunction;

	@Column(name="CENTRAL_REFLEXES")
	private String centralReflexes;

	@Column(name="CENTRAL_SELF_BALANCING")
	private String centralSelfBalancing;

	@Column(name="CENTRAL_SPEECH")
	private String centralSpeech;

	@Column(name="CENTRAL_TREMORS")
	private String centralTremors;

	@Column(name="CONDITION_OF_GUMS")
	private String conditionOfGums;

	@Column(name="CORONARY_RISK_FACTORS")
	private String coronaryRiskFactors;

	@Column(name="DATE_OF")
	private LocalDateTime dateOf;

	private LocalDateTime dob;

	@Column(name="EXAM_HOSPITAL_ID_NAME")
	private String examHospitalIdName;

	@Column(name="FINAL_CATEGORY")
	private String finalCategory;

	@Column(name="GASTRO_LIVER")
	private String gastroLiver;

	@Column(name="GASTRO_SPLEEN")
	private String gastroSpleen;

	@Column(name="GYNECOLOGY_LAST_CONFINEMENT_ON")
	private LocalDateTime gynecologyLastConfinementOn;

	@Column(name="GYNECOLOGY_LMP")
	private LocalDateTime gynecologyLmp;

	@Column(name="GYNECOLOGY_MENSTRUAL_HISTORY")
	private String gynecologyMenstrualHistory;

	@Column(name="GYNECOLOGY_NO_OF_ABORTIONS")
	private Long gynecologyNoOfAbortions;

	@Column(name="GYNECOLOGY_NO_OF_CHILDREN")
	private Long gynecologyNoOfChildren;

	@Column(name="GYNECOLOGY_NO_OF_PREGNANCY")
	private Long gynecologyNoOfPregnancy;

	@Column(name="GYNECOLOGY_PROLAPSE")
	private String gynecologyProlapse;

	@Column(name="GYNECOLOGY_USG_ABDOMEN")
	private String gynecologyUsgAbdomen;

	@Column(name="GYNECOLOGY_VAGINAL_DISCHARGE")
	private String gynecologyVaginalDischarge;

	@Column(name="HEARING_AUDIOMETRY_RECORD")
	private String hearingAudiometryRecord;

	@Column(name="HEARING_CV_BOTH")
	private Long hearingCvBoth;

	@Column(name="HEARING_FW_BOTH")
	private Long hearingFwBoth;

	@Column(name="HEARING_FWL")
	private Long hearingFwl;

	@Column(name="HEARING_FWR")
	private Long hearingFwr;

	@Column(name="HEARING_LCV")
	private Long hearingLcv;

	@Column(name="HEARING_MOBILITY_L")
	private String hearingMobilityL;

	@Column(name="HEARING_MOBILITY_R")
	private String hearingMobilityR;

	@Column(name="HEARING_NOSE_THROAT_SINUSES")
	private String hearingNoseThroatSinuses;

	@Column(name="HEARING_RCV")
	private Long hearingRcv;

	@Column(name="HEARING_TYMP_MEMBRANE_LEFT")
	private String hearingTympMembraneLeft;

	@Column(name="HEARING_TYMP_MEMBRANE_RIGHT")
	private String hearingTympMembraneRight;

	private String hemorrhoids;

	private String hernia;

	private String hydrocele;

	@Column(name="LAST_AME_CARRIED_OUT")
	private String lastAmeCarriedOut;

	@Column(name="LAST_CHG_DATE")
	private LocalDateTime lastChgDate;

	@Column(name="LL_1_MIS")
	private String ll1Mis;

	@Column(name="LL_1_UNSV")
	private String ll1Unsv;

	@Column(name="LL_2_MIS")
	private String ll2Mis;

	@Column(name="LL_2_UNSV")
	private String ll2Unsv;

	@Column(name="LL_3_MIS")
	private String ll3Mis;

	@Column(name="LL_3_UNSV")
	private String ll3Unsv;

	@Column(name="LL_4_MIS")
	private String ll4Mis;

	@Column(name="LL_4_UNSV")
	private String ll4Unsv;

	@Column(name="LL_5_MIS")
	private String ll5Mis;

	@Column(name="LL_5_UNSV")
	private String ll5Unsv;

	@Column(name="LL_6_MIS")
	private String ll6Mis;

	@Column(name="LL_6_UNSV")
	private String ll6Unsv;

	@Column(name="LL_7_MIS")
	private String ll7Mis;

	@Column(name="LL_7_UNSV")
	private String ll7Unsv;

	@Column(name="LL_8_MIS")
	private String ll8Mis;

	@Column(name="LL_8_UNSV")
	private String ll8Unsv;

	@Column(name="LOCOMOTOR_SYSTEM")
	private String locomotorSystem;

	@Column(name="LR_1_MIS")
	private String lr1Mis;

	@Column(name="LR_1_UNSV")
	private String lr1Unsv;

	@Column(name="LR_2_MIS")
	private String lr2Mis;

	@Column(name="LR_2_UNSV")
	private String lr2Unsv;

	@Column(name="LR_3_MIS")
	private String lr3Mis;

	@Column(name="LR_3_UNSV")
	private String lr3Unsv;

	@Column(name="LR_4_MIS")
	private String lr4Mis;

	@Column(name="LR_4_UNSV")
	private String lr4Unsv;

	@Column(name="LR_5_MIS")
	private String lr5Mis;

	@Column(name="LR_5_UNSV")
	private String lr5Unsv;

	@Column(name="LR_6_MIS")
	private String lr6Mis;

	@Column(name="LR_6_UNSV")
	private String lr6Unsv;

	@Column(name="LR_7_MIS")
	private String lr7Mis;

	@Column(name="LR_7_UNSV")
	private String lr7Unsv;

	@Column(name="LR_8_MIS")
	private String lr8Mis;

	@Column(name="LR_8_UNSV")
	private String lr8Unsv;

	private String malignancy;

	@Column(name="MEDICAL_OFFICERID")
	private Long medicalOfficerid;

	private String name;

	private String observation;

	@Column(name="PAST_MEDICAL_HIS")
	private String pastMedicalHis;

	@Column(name="PHYCAP_BMI")
	private Long phycapBmi;

	@Column(name="PHYCAP_CHEST_FULL_EXPIRATION")
	private Long phycapChestFullExpiration;

	@Column(name="PHYCAP_HEIGHT")
	private Long phycapHeight;

	@Column(name="PHYCAP_HIP")
	private Long phycapHip;

	@Column(name="PHYCAP_IDEAL_WEIGHT")
	private Long phycapIdealWeight;

	@Column(name="PHYCAP_OVER_WEIGHT")
	private String phycapOverWeight;

	@Column(name="PHYCAP_RANGE_OF_EXPANSION")
	private Long phycapRangeOfExpansion;

	@Column(name="PHYCAP_SPORTSMAN")
	private String phycapSportsman;

	@Column(name="PHYCAP_WAIST")
	private Long phycapWaist;

	@Column(name="PHYCAP_WEIGHT")
	private Long phycapWeight;

	@Column(name="PHYCAP_WHR")
	private Long phycapWhr;

	@Column(name="PRESENT_MEDICAL_CATEG")
	private String presentMedicalCateg;

	private String rank;

	private String remarks;

	@Column(name="RESPIRATORY_SYSTEM")
	private String respiratorySystem;

	@Column(name="SERVICE")
	private String service;

	@Column(name="SERVICE_NO")
	private String serviceNo;

	private String sex;

	private String spine;

	@Column(name="TOTAL_MISSING")
	private Long totalMissing;

	@Column(name="TOTAL_NO_OF_DEFECTIVE_TEETH")
	private Long totalNoOfDefectiveTeeth;

	@Column(name="TOTAL_NO_OF_DENTAL_POINTS")
	private Long totalNoOfDentalPoints;

	@Column(name="TOTAL_NO_OF_TEETH")
	private Long totalNoOfTeeth;

	@Column(name="TOTAL_SERVICE")
	private Long totalService;

	@Column(name="TOTAL_UNSAVEABLE")
	private Long totalUnsaveable;

	@Column(name="TYPE_OF_COMMISSION")
	private String typeOfCommission;

	@Column(name="UL_1_MIS")
	private String ul1Mis;

	@Column(name="UL_1_UNSV")
	private String ul1Unsv;

	@Column(name="UL_2_MIS")
	private String ul2Mis;

	@Column(name="UL_2_UNSV")
	private String ul2Unsv;

	@Column(name="UL_3_MIS")
	private String ul3Mis;

	@Column(name="UL_3_UNSV")
	private String ul3Unsv;

	@Column(name="UL_4_MIS")
	private String ul4Mis;

	@Column(name="UL_4_UNSV")
	private String ul4Unsv;

	@Column(name="UL_5_MIS")
	private String ul5Mis;

	@Column(name="UL_5_UNSV")
	private String ul5Unsv;

	@Column(name="UL_6_MIS")
	private String ul6Mis;

	@Column(name="UL_6_UNSV")
	private String ul6Unsv;

	@Column(name="UL_7_MIS")
	private String ul7Mis;

	@Column(name="UL_7_UNSV")
	private String ul7Unsv;

	@Column(name="UL_8_MIS")
	private String ul8Mis;

	@Column(name="UL_8_UNSV")
	private String ul8Unsv;

	private String unitorship;

	@Column(name="UR_1_MIS")
	private String ur1Mis;

	@Column(name="UR_1_UNSV")
	private String ur1Unsv;

	@Column(name="UR_2_MIS")
	private String ur2Mis;

	@Column(name="UR_2_UNSV")
	private String ur2Unsv;

	@Column(name="UR_3_MIS")
	private String ur3Mis;

	@Column(name="UR_3_UNSV")
	private String ur3Unsv;

	@Column(name="UR_4_MIS")
	private String ur4Mis;

	@Column(name="UR_4_UNSV")
	private String ur4Unsv;

	@Column(name="UR_5_MIS")
	private String ur5Mis;

	@Column(name="UR_5_UNSV")
	private String ur5Unsv;

	@Column(name="UR_6_MIS")
	private String ur6Mis;

	@Column(name="UR_6_UNSV")
	private String ur6Unsv;

	@Column(name="UR_7_MIS")
	private String ur7Mis;

	@Column(name="UR_7_UNSV")
	private String ur7Unsv;

	@Column(name="UR_8_MIS")
	private String ur8Mis;

	@Column(name="UR_8_UNSV")
	private String ur8Unsv;

	@Column(name="VISION_COLOUR_PERCAPTION")
	private String visionColourPercaption;

	@Column(name="VISION_DIST_VSN_WITH_GLS_L")
	private String visionDistVsnWithGlsL;

	@Column(name="VISION_DIST_VSN_WITH_GLS_R")
	private String visionDistVsnWithGlsR;

	@Column(name="VISION_DIST_VSN_WITHOUT_GLS_L")
	private String visionDistVsnWithoutGlsL;

	@Column(name="VISION_DIST_VSN_WITHOUT_GLS_R")
	private String visionDistVsnWithoutGlsR;

	@Column(name="VISION_NEAR_VSN_WITH_GLS_L")
	private String visionNearVsnWithGlsL;

	@Column(name="VISION_NEAR_VSN_WITH_GLS_R")
	private String visionNearVsnWithGlsR;

	@Column(name="VISION_NEAR_VSN_WITHOUT_GLS_L")
	private String visionNearVsnWithoutGlsL;

	@Column(name="VISION_NEAR_VSN_WITHOUT_GLS_R")
	private String visionNearVsnWithoutGlsR;
     
	@Column(name="RELATION_ID")
	private Long relationId;

	public Sieze3bdata() {
	}


}