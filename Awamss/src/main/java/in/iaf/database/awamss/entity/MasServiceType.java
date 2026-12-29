package in.iaf.database.awamss.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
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
@Table(name="MAS_SERVICE_TYPE")
@Setter @Getter
public class MasServiceType {
	
	@Id
	@Column(name="SERVICE_STATUS_ID")
	private Long serviceStatusId;
	
	@Column(name="SERVICE_STATUS_CODE", nullable=false, length=8)
	private String serviceStatusCode;
	
	@Column(name="SERVICE_STATUS_NAME", nullable=false, length=30)
	private String serviceStatusName;
	
	@Column(name="STATUS", nullable=false, length=1)
	private String status;
	
	@Column(name="LAST_CHG_BY", nullable=false, length=12)
	private String lastChgBy;
	
	@Column(name="LAST_CHG_DATE")
	private Date lastChgDate;
	
	@Column(name="LAST_CHG_TIME", nullable=false, length=10)
	private String lastChgTime;
	
	

}
