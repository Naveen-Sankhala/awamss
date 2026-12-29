package in.iaf.medicalBoard.bo;

import java.util.Date;
import java.util.List;


import in.iaf.common.bo.PatientBo;
import in.iaf.database.awamss.entity.ArObservation;
import in.iaf.database.awamss.entity.MedicalBoardDocumentDetail;
import in.iaf.database.awamss.entity.PatientDisability;
import lombok.Getter;
import lombok.Setter;
@Setter @Getter
public class MedicalBoardBO {
  
	private Boolean isPermanent=false;
	private Integer disPeriodInWeeks;
	private Date medCatEffectiveFrom;
    private Long appointmentId;
	private PatientBo patientDetails;
	
	private Long categoryId;
	private String categoryName;
	
	//Patient Disability
	private List<PatientDisability> patientDisability;

	//MEDICAL_BOARD_DETAILS
	private String referredHospital;
	private String briefSummaryOfCase;
	private String presentCondition;
	private String referredSpecialist;
	private Date dateOfNextBoard;
	private String placeOfNextBoard;
	private String referralPurpose;
	private String medicalOfficerId;

    private List<MedicalBoardDocumentDetail> medicalBoardDocumentDetail;

    private List<ArObservation> arObservationDetails;
    private String actionFor;
    
}
