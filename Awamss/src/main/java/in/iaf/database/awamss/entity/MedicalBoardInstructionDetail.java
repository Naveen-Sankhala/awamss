package in.iaf.database.awamss.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Setter @Getter
@Table(name = "MEDICAL_BOARD_INSTRUCTION_DTL")
public class MedicalBoardInstructionDetail {
	
	@Id
	@SequenceGenerator(name = "MBInstructionDetail", sequenceName = "SEQ_MB_INSTRUCTION_DTL", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "MBInstructionDetail")
	private Integer id;
	
	/*
	@Column(name = "MEDICAL_BOARD_ID")
	private Integer medicalBoardId;
	*/
	
	@Column(name = "INSTRUCTION")
	private String instruction;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="MEDICAL_BOARD_ID",referencedColumnName ="id", nullable=true)
	private MedicalBoardDetail medicalBoardDetail;

}
