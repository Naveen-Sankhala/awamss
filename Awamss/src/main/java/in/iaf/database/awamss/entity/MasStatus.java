package in.iaf.database.awamss.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Shubham Gupta
 *
 */

@ApiIgnore
@Entity
@Table(name="Mas_Status")
@Setter @Getter
public class MasStatus {

	@Id
	@Column(name="Status_Id")
	@SequenceGenerator(name = "MasStatusSequence", sequenceName = "SEQ_MAS_STATUS", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MasStatusSequence")
	private Long statusId;

	@Column(name = "Status_Name")
	private String StatusName;

	@Column(name = "Status_Code")
	private String statusCode;

	@Column(name = "Status_Table")
	private String statusTable;

}
