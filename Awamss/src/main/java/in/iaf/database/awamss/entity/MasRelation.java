package in.iaf.database.awamss.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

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
@Table(name="MAS_RELATION")
@Setter @Getter
public class MasRelation {

	@Id
	@Column(name="Relation_Id")
	@SequenceGenerator(name = "MasRelationSequence", sequenceName = "SEQ_MAS_RELATION", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MasRelationSequence")
	private Long relationId;

	@Column(name = "Relation_Name")
	private String relationName;

	@Column(name = "Relation_Code")
	private String relationCode;

	@JsonIgnore
	@Column(name = "Status")
	private String status;

	public MasRelation() {

	}

}
