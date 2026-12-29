package in.iaf.admin.bo;

import java.util.List;

import javax.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class HospitalRoleBO {
	
	@NotNull
	private Long hospitalId;
	
	@NotNull
	private List<Long> userRoleList;

	public HospitalRoleBO(Long hospitalId, List<Long> userRoleList) {
		this.hospitalId = hospitalId;
		this.userRoleList = userRoleList;
	}
	
	
}
