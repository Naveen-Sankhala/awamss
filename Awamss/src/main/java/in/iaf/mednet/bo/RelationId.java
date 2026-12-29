package in.iaf.mednet.bo;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class RelationId implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String relCode;
	
	private String relName;

}
