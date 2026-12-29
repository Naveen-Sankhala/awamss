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
@Table(name="Mas_Rank")
@Setter @Getter
public class MasRank implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="RANK_ID")
	@SequenceGenerator(name = "MasRankSequence", sequenceName = "SEQ_MAS_RANK", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MasRankSequence")
	private Long rankId;

	@Column(name="RANK_NAME") 
	private String rankName;

	@Column(name="RANK_CODE") 
	private String rankCode;

	@JsonIgnore
	@Column(name = "Status")
	private String status;

	@Column(name = "Periority")
	private Integer periority;
	
	@Column(name = "IafAc_RankId")
	private String iafAcRankId;
	
	@Column(name="SERVICE_ID") 
	private Long serviceId;

	public MasRank() {

	}

}
