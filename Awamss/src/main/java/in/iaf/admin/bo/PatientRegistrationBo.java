package in.iaf.admin.bo;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class PatientRegistrationBo {
	private Long 	patientId;
	private String 	patientName;
	private String 	patientServiceNo;
	private Long 	rankId;
	private Long 	relationId;
	private String 	patientHINNO;	
	private Date  	patientDOB ;
	private String  patientGender;
	private String  patientAddress ;
	private Date  	patientDOC;
	private String  patientContactNo ;
	private String 	typeOfComm;
	private long 	unitId;
	private long 	serviceId;
	private long 	btId;
	private long 	serviceStatusId;
	private Long 	bloodGroupId;
	private Boolean isAirCrew;
	
	
}
