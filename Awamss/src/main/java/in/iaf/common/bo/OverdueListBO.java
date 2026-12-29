package in.iaf.common.bo;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Getter;
import lombok.Setter;

/**
 * @author Shubham Gupta
 *
 */

@Setter @Getter
public class OverdueListBO {

	private String patientRealation;
	private String patientServiceNo;
	private String rankName;
	private String patientName;
	private String patientUnitName;	
	private String diagnosis;	
	private String category;	

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
	private Date lastExamDate;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
	private Date dueOnDate;
	
	private int dayDiffrence; 
	
	private String currentStatus;	

}
