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
@Table(name="MAS_OCCATION")
@Setter @Getter
public class MasOccation implements Serializable {  

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="OCCATION_ID")
	@SequenceGenerator(name = "MasOccationSequence", sequenceName = "SEQ_MAS_OCCATION", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MasOccationSequence")
	private Long occationId;

	@Column(name="OCCATION_NAME") 
	private String occationName;

	@Column(name="OCCATION_CODE") 
	private String occationCode;

	@JsonIgnore
	@Column(name="OCCATION_TYPE") 
	private String occationType;

	@JsonIgnore
	@Column(name="Periority") 
	private Integer periority;
	
	@JsonIgnore
	@Column(name = "Status")
	private String status;

	public MasOccation() {

	}

}
