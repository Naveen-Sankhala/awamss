package in.iaf.medicalExam.bo;

import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class HinNoDetailsBo {
	private Long patientId;
	private String nameAndHinNo;
	public HinNoDetailsBo(Long patientId,String nameAndHinNo){
		this.patientId=patientId;
		this.nameAndHinNo=nameAndHinNo;
	}

}
