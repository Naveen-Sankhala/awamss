package in.iaf.admin.bo;

import java.util.ArrayList;

import javax.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

/**
 * @author Shubham Gupta
 *
 */

@Setter @Getter
public class InvTempBo {
	
	@NotNull
	private String templateName;
	
	@NotNull
	private ArrayList<Long> investigationIds; 

}
