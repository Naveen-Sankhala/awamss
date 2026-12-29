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
@Table(name="CATEGORY")
@Setter @Getter
public class CATEGORY {
	
	@Id
	@Column(name="CATEGORY_ID")
	private Long categoryId;
	
	@NotNull
	@Column(name="CATEGORY_NAME")
	private String categoryName;
	
}
