package in.iaf.medicalExam.bo;

import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class RaiseInvestigationDetail {

	private Integer appointmentId ;
	private boolean forwardToDentalMO=false;
	private String[] onLineInvestigation;
	private String[] offLineInvestigation;

	public RaiseInvestigationDetail(){

	}

}
