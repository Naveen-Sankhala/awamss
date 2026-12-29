package in.iaf.database.awamss.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Shubham Gupta
 *
 */

@ApiIgnore
@Entity
@Setter @Getter
@Table(name = "MAS_RESTRICTION")
public class MasRestriction {
	
	@Id
	@Column(name="RESTRICTION_ID")
	private Long restrictionId;
	
	@NotNull
	@Column(name = "RESTRICTION_NAME")
	private String restrictionName;
	
}
