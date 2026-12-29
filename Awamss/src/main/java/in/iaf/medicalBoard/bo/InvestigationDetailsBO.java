package in.iaf.medicalBoard.bo;

import java.util.ArrayList;
import java.util.List;

import in.iaf.common.bo.PatientBo;
import in.iaf.database.awamss.entity.InvestigationHeader;
import lombok.Getter;
import lombok.Setter;

/**
 * @author Shubham Gupta
 *
 */

@Setter @Getter
public class InvestigationDetailsBO {
	
	private Long appointmentId;
	private PatientBo patientDetails;
	
	private List<InvestigationHeader> investigationHeaderList;
	
	private ArrayList<Long> onLineInvestigationHis;
	private ArrayList<Long> onLineInvestigationMednet;
	private ArrayList<Long> offLineInvestigation;
	

}
