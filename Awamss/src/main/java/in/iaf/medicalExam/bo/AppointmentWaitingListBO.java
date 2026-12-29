package in.iaf.medicalExam.bo;

import java.util.Date;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class AppointmentWaitingListBO {
	
	private Integer appointmentId;
	
	@Temporal(TemporalType.DATE)
	private Date appointmentDate;
	private String patientName;
	private String patientServiceNo;
	private String rankName;
	private String patientUnitName;	
	private String patientRealation;
	private String occationName;
	private String appointmentStatus;
	private String patientHINNO;
	private Integer dentalId;
	private String statusCode;
	private Integer patientId;
	private Boolean isOpinion;
	
	private String dOB;
	private String presentMedCat;
	private String bloodHB;
	private String bloodSugarF;
	private String bloodSugarPP;
	private String ecgResult;
	private double phyCapHeight;
	private double phyCapWeight;
	private double phyCapWHR;
	private double phyCapBMI;
	private Integer phyCapIdealWeight;
	private String phyCapOverWeight;
	private Integer cardioPulse;
	private String cardioBP;
	
}
