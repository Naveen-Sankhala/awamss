package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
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
@Table(name="InvTemplate_Header")
@Setter @Getter
public class InvTemplateHeader implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name="Header_Id")
	@SequenceGenerator(name = "InvTemplateHeaderSequence", sequenceName = "SEQ_InvTemplate_Header", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="InvTemplateHeaderSequence")
	private Long headerId;

	@Column(name = "Template_Name")
	private String templateName;

	@JsonIgnore
	@Column(name = "hospital_Id")
	private Long hospitalId;      	

	@JsonIgnore
	@Column(name="Status" )
	private String status;

	@JsonIgnore
	@Column(name = "CREATED_BY")
	private Long createdBy;

	@JsonIgnore
	@CreationTimestamp
	@Column(name="Created_Date")
	private LocalDateTime createdDate;

	@JsonIgnore
	@Column(name = "LAST_CHG_BY")
	private Long lastChangedBy;

	@JsonIgnore
	@UpdateTimestamp
	@Column(name="last_chg_date")
	private LocalDateTime lastChgDate;

	@JsonIgnore
	@OneToMany(mappedBy="invTemplateHeader", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<InvTemplateDetail> invTemplateDetailList;
	

}
