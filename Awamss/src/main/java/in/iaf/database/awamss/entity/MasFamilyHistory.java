package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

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
@Table(name="MAS_FAMILY_HISTORY")
@Setter @Getter
public class MasFamilyHistory implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6179854069891703593L;
	
	@Id
	@Column(name="id")
	private Long id;	
	
	@Column(name="FAMILY_HISTORY_CODE",length=8,nullable=false)
	private String familyHistoryCode;
	
	@Column(name="FAMILY_HISTORY_NAME",length=30,nullable=false)
	private String familyHistoryName;
	
	@JsonIgnore
	@Column(name="STATUS",length=1,nullable=false)
	private String status;
	
	@JsonIgnore
	@Column(name="LAST_CHG_BY",length=38,nullable=false)
	private Long lastChgBy;
	
	@JsonIgnore
	@UpdateTimestamp
	@Column(name="LAST_CHG_DATE")
	private LocalDateTime lastChgDate;

}
