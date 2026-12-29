/**
 * 
 */
package in.iaf.jwt.resource;

import java.io.Serializable;
import java.util.List;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * @author Shubham Gupta
 *
 */

@Setter @Getter @Builder
public class ClaimsData implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Long UserId;
	private String UserName;
	private String LoginName;
	private Long HospitalId;
	private String HospitalName;
	private List<String> Roles;
	private String HospitalType;
	

}
