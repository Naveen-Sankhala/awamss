package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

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
import javax.persistence.Transient;

import org.hibernate.annotations.UpdateTimestamp;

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
@Table(name="InvTemplate_Detail")
@Setter @Getter
public class InvTemplateDetail implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@JsonIgnore
	@Id
	@Column(name="Detail_Id")
	@SequenceGenerator(name = "InvTemplateDetailSequence", sequenceName = "SEQ_InvTemplate_Detail", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="InvTemplateDetailSequence")
	private Long detailId;

	@Column(name="INVESTIGATION_ID" )
	private Long investigationId;
	
	/*@OneToOne
	@JoinColumn(name="INVESTIGATION_ID" ,insertable=false,updatable=false)
	private MasInvestigation masInvestigation;*/

	@JsonIgnore
	@Column(name="Status" )
	private String status;

	@Transient
	private Integer headerId;
	
	@JsonIgnore
	@UpdateTimestamp
	@Column(name="last_chg_date")
	private LocalDateTime lastChgDate;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "Header_Id", nullable = false )
	private InvTemplateHeader invTemplateHeader;
	
	public InvTemplateDetail() {
		
	}

	public InvTemplateDetail(Long investigationId, String status, InvTemplateHeader invTemplateHeader) {
		this.investigationId = investigationId;
		this.status = status;
		this.invTemplateHeader = invTemplateHeader;
	}
	
	

}
