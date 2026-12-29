package in.iaf.database.awamss.entity;

import java.util.Date;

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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Shubham Gupta
 *
 */

@ApiIgnore
@Entity
@Table(name="SYS_EXAM")
@Setter @Getter
public class SysExam {

	@Id
	@Column(name="SysExam_Id")
	@SequenceGenerator(name = "SysExamSequence", sequenceName = "SEQ_SYS_EXAM", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="SysExamSequence")
	private Long sysExamId;

	@Column(name="PhyCap_Height",precision = 10, scale = 2)						
	private double phyCapHeight;

	@Column(name="PhyCap_Weight",precision = 10, scale = 2)					
	private double phyCapWeight;

	@Column(name="PhyCap_Ideal_Weight")					
	private Integer phyCapIdealWeight;

	@Column(name="PhyCap_Over_Weight")					
	private String phyCapOverWeight;

	@Column(name="PhyCap_BMI",precision = 10, scale = 2)							
	private double phyCapBMI;

	@Column(name="PhyCap_Waist",precision = 10, scale = 2)						
	private double phyCapWaist;

	@Column(name="PhyCap_Hip",precision = 10, scale = 2)							
	private double phyCapHip;

	@Column(name="PhyCap_WHR",precision = 10, scale = 2)							
	private double phyCapWHR;

	@Column(name="PhyCap_Chest_full_expiration",precision = 10, scale = 2)		
	private double PhyCapChestFullexpiration;

	@Column(name="PhyCap_Range_of_Expansion",precision = 10, scale = 2)		
	private double phyCapRangeOfExpansion;

	@Column(name="PhyCap_Sportsman")				//Physical Capacity End
	private String phyCapSportsman;

	@Column(name="Cardio_Pulse")					
	private Integer cardioPulse;

	@Column(name="Cardio_BP")							
	private String cardioBP;

	@Column(name="Cardio_Peripheral_Pulsation") 		
	private String cardioPeripheralPulsation;

	@Column(name="Cardio_Heart_Size")					
	private String cardioHeartSize;

	@Column(name="Cardio_Sounds") 						
	private String cardioSounds;

	@Column(name="Cardio_Rhythm")						
	private String cardioRhythm;

	@Column(name="Respiratory_System")				//Cardio Vascular System End
	private String respiratorySystem;

	@Column(name="Gastro_Liver")						
	private String gastroLiver;

	@Column(name="Gastro_Spleen")						//Gastro Intestinal System End
	private String gastroSpleen;

	@Column(name="Central_Higher_Mental_Function")		
	private String centralHigherMentalFunction;

	@Column(name="Central_Speech")						
	private String centralSpeech;

	@Column(name="Central_Reflexes")					
	private String centralReflexes;

	@Column(name="Central_Tremors")					
	private String centralTremors;

	@Column(name="Central_Self_Balancing") 				//Central Nervous System End --17 End
	private String centralSelfBalancing;

	@Column(name="Locomotor_System")				
	private String locomotorSystem;

	@Column(name="Spine")								
	private String spine;

	@Column(name="Hernia")								
	private String hernia;

	@Column(name="Hydrocele")							
	private String hydrocele;

	@Column(name="Hemorrhoids")							
	private String hemorrhoids;

	@Column(name="Breast")								//18 End
	private String breast;

	@Column(name="Gynecology_Menstrual_History")		
	private String gynecologyMenstrualHistory;

	@Temporal(TemporalType.DATE)
	@Column(name="Gynecology_LMP")						
	private Date gynecologyLMP;

	@Column(name="Gynecology_No_of_pregnancy")			
	private Integer gynecologyNoOfPregnancy;

	@Column(name="Gynecology_No_of_Abortions")			
	private Integer gynecologyNoOfAbortions;

	@Column(name="Gynecology_No_of_children")			
	private Integer gynecologyNoOfChildren;

	@Temporal(TemporalType.DATE)
	@Column(name="Gynecology_Last_Confinement_on")		
	private Date gynecologyLastConfinementOn;

	@Column(name="Gynecology_Vaginal_Discharge")		
	private String gynecologyVaginalDischarge;

	@Column(name="Gynecology_Prolapse")					
	private String gynecologyProlapse;

	@Column(name="Gynecology_USG_Abdomen")				// Gynecology Exam End-- 21 End
	private String gynecologyUSGAbdomen;

	@Column(name="Appointment_Id")                  	
	private Long appointmentId;

	@Column(name="Status")                       	
	private String status;

	@OneToOne(optional = false,fetch = FetchType.LAZY)
	@JoinColumn(name = "Appointment_Id" , insertable = false, updatable = false)
	private AppointmentRegister appointmetRegister;

	public SysExam() {

	}

}
