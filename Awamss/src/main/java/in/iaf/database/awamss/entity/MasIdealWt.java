package in.iaf.database.awamss.entity;

import java.io.Serializable;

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
@Table(name = "IDEAL_WT")
@Setter @Getter
public class MasIdealWt implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@JsonIgnore
	@Id
	@Column(name="ID")
	@SequenceGenerator(name = "MasIdealWtSeq", sequenceName = "SEQ_IDEAL_WT", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MasIdealWtSeq")
	private Long id;
	
	@Column(name = "AGE")
	private Integer age;
	
	@Column(name = "HEIGHT_IN_CM")
	private Integer heightInCm;
	
	@Column(name = "IDEAL_WT")
	private Integer idealWt;
	
	@Column(name = "SD")
	private Double sd;
	

}
