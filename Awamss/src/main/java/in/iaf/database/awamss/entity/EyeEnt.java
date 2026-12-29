package in.iaf.database.awamss.entity;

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
import javax.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Shubham Gupta
 *
 */

@ApiIgnore
@Entity
@Table(name="EyeEnt")
@Setter @Getter
public class EyeEnt{

	@Id
	@Column(name="EyeEnt_Id")
	@SequenceGenerator(name = "EyeEntSequence", sequenceName = "SEQ_EYEENT", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="EyeEntSequence")
	private Long eyeEntId;
	
	@Column(name="Vision_Dist_Vsn_without_Gls_R")
	private String visionDistVsnwithoutGlsR;
	
	@Column(name="Vision_Dist_Vsn_without_Gls_L")
	private String visionDistVsnWithoutGlsL;
	
	@Column(name="Vision_Dist_Vsn_with_Gls_R")
	private String visionDistVsnWithGlsR;
	
	@Column(name="Vision_Dist_Vsn_with_Gls_L")
	private String visionDistVsnWithGlsL;
	
	@Column(name="Vision_Near_Vsn_Without_Gls_R")
	private String visionNearVsnWithoutGlsR;
	
	@Column(name="Vision_Near_Vsn_Without_Gls_L")
	private String visionNearVsnWithoutGlsL;
	
	@Column(name="Vision_Near_Vsn_With_Gls_R")
	private String visionNearVsnWithGlsR;
	
	@Column(name="Vision_Near_Vsn_With_Gls_L")
	private String visionNearVsnWithGlsL;
	
	@Column(name="VISION_COLOUR_PERCAPTION")
	private String visionColourPercaption;
	
	@NotNull
	@Column(name="Hearing_FWR")
	private Integer hearingFWR;
	
	@NotNull
	@Column(name="Hearing_FWL")
	private Integer hearingFWL;
	
	@NotNull
	@Column(name="Hearing_FW_Both")
	private Integer hearingFWBoth;
	
	@NotNull
	@Column(name="Hearing_RCV")
	private Integer hearingRCV;
	
	@NotNull
	@Column(name="Hearing_LCV")
	private Integer hearingLCV;
	
	@NotNull
	@Column(name="Hearing_CV_Both")
	private Integer hearingCVBoth;
	
	@Column(name="Hearing_Tymp_Membrane_Left")
	private String hearingTympMembraneLeft;
	
	@Column(name="Hearing_Tymp_Membrane_Right")
	private String hearingTympMembraneRight;
	
	@NotNull
	@Column(name="Hearing_Mobility_R")
	private String hearingMobilityR;
	
	@NotNull
	@Column(name="Hearing_Mobility_L")
	private String hearingMobilityL;
	
	@NotNull
	@Column(name="Hearing_Nose_Throat_Sinuses")
	private String hearingNoseThroatSinuses;
	
	@NotNull
	@Column(name="Hearing_Audiometry_Record")
	private String hearingAudiometryRecord;
	
	@Column(name="Appointment_Id")
	private Long appointmentId;
	
	@Column(name="Status")
	private String status;
	
	@OneToOne(optional = false,fetch = FetchType.LAZY)
	@JoinColumn(name = "Appointment_Id", insertable = false, updatable = false)
	private AppointmentRegister appointmetRegister;

	
}
