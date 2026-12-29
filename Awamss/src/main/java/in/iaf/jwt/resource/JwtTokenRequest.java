package in.iaf.jwt.resource;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * @author Shubham Gupta
 *
 */

@Setter @Getter
@ApiModel(description="All details about login request. ")
public class  JwtTokenRequest implements Serializable {

	private static final long serialVersionUID = -5616176897013108345L;

	@ApiModelProperty(notes="Enter Correct Service No", required = true)
	@NotNull(message = "is required")
	//@Pattern(regexp = "^[a-zA-Z0-9]", message="Enter Correct Service No.")
	private String username;

	@ApiModelProperty(notes="Password Can't be Blank.", required = true)
	@NotNull(message = "is required")
	private String password;
	
	@ApiModelProperty(notes="Hospital Id Can't be Blank.", required = true)
	@NotNull(message = "is required")
	private long hospitalId;

	public JwtTokenRequest() {
		super();
	}

	public JwtTokenRequest(String username, String password, int hospitalId) {
		this.setUsername(username);
		this.setPassword(password);
		this.setHospitalId(hospitalId);
	}

}

