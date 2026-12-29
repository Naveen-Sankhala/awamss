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
 * @author Anita
 *
 */

@ApiIgnore
@Entity
@Table(name="Mas_Field")
@Setter @Getter
public class MasField {
	
	@Id
	@Column(name="Field_Id")
	private Integer fieldId;
	
	@NotNull
	@Column(name="Field_Name")
	private String fieldName;
	
	@NotNull
	@Column(name="Field_Form")
	private String fieldForm;
	
	@Column(name="Status")
	private String status;

}
