package in.iaf.medicalExam.bo;

import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class ApproverUserBO {

	private String userId;
	private String loginName;
	
	public ApproverUserBO() {
		
	}
	
	public ApproverUserBO(String userId, String loginName) {
		this.userId = userId;
		this.loginName = loginName;
	}
	
}
