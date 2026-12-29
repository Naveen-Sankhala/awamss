package in.iaf.database.awamss.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Table(name = "investigation_setting")
@Setter @Getter
public class InvestigationSetting {

	@Id
	@Column(name = "InveSetting_Id")
	@SequenceGenerator(name = "investigationSettingSeq", sequenceName = "SEQ_INVESTIGATION_SETTING", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="investigationSettingSeq")
	private Long id;

	@Column(name="Investigated_By")
	private String investigatedBy;

	@Column(name = "Hospital_Id")
	private Long hospital_Id;

	@ManyToOne
	@JoinColumn(name = "Hospital_Id",insertable=false,updatable=false)
	private MasHospital masHospital;

}
