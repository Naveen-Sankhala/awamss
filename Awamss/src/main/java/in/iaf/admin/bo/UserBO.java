package in.iaf.admin.bo;

import java.util.List;

import javax.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

/**
 * @author Anita
 *
 */

@Setter @Getter
public class UserBO {

	@NotNull
	private String userName;

	@NotNull
	private String loginName;

	@NotNull
	private String emailAddress;

	@NotNull
	private Long patientId;
	
	@NotNull
	private List<HospitalRoleBO> rolesHospitalList;

}

