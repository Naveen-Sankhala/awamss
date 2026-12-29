package in.iaf.database.awamss.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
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
@Table(name="INVESTIGATION_DETAILS")
@Setter @Getter
public class InvestigationDetails {
	

	@Id
	@Column(name="DETAIL_ID")
	@SequenceGenerator(name = "InvestigationDetailsSequence", sequenceName = "SEQ_INVESTIGATION_DETAILS", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="InvestigationDetailsSequence")
	private Long detailId;
	
	@Column(name="INVESTIGATION_ID" )
	private Long investigationId;
	
	@JsonIgnore
	@OneToOne
	@JoinColumn(name = "INVESTIGATION_ID",insertable=false,updatable=false)
	private MasInvestigation masInvestigation;
	
	@Column(name="Sub_Investigation_Id" )
	private Long subInvestigationId;
	
	@OneToOne
	@JoinColumn(name = "Sub_Investigation_Id",insertable=false,updatable=false)
	private MasSubInvestigation masSubInvestigation;
	
	@Column(name="RESULT")
	private String result;
	
	@Column(name="Status_Id" )
	private Long statusId;
	
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "Status_Id",insertable=false,updatable=false)
	private MasStatus masStatus;
	
	@Column(name="LAST_CHG_DATE")
	private LocalDateTime lastChgDate;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="HEADER_ID", nullable = false)
	private InvestigationHeader investigationHeader;

	//getter method to retrieve the parent id in the child entity
	public Long getInvestigationHeader_headerId(){
		return investigationHeader.getHeaderId();
	}
	
}
