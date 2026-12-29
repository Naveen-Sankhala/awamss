package in.iaf.database.awamss.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Shubham Gupta
 *
 */

@ApiIgnore
@Entity
@Table(name="Mas_Documents")
@Setter @Getter
public class MasDocuments {

	@Id
	@Column(name="Doc_Id")
	private Long docId;
	
	@NotNull
	@Column(name="Doc_Name")
	private String docName;
	
	@JsonIgnore
	@NotNull
	@Column(name="Status")
	private String status;
}

