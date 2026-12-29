package in.iaf.medicalExam.bo;

import java.util.ArrayList;

import javax.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class BulkApproveBo {

	@NotNull
	private Long approverId;
	@NotNull
	private ArrayList<Long> appointmentIds; 
}
