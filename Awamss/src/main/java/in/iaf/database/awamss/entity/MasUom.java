package in.iaf.database.awamss.entity;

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
@Table(name="MAS_UOM")
@Setter @Getter
public class MasUom {

	@Id
	@Column(name="UOM_ID")
	private Long uomId;
	
	@Column(name = "UOM_CODE")
	private String uomCode;
	
	@Column(name = "UOM_NAME")
	private String uomName;
	
	@JsonIgnore
	@Column(name = "Status")
	private String status;
    
    @Column(name = "Last_Chg_By")
	private Long lastChgBy;
	
	@UpdateTimestamp
	@Column(name="LAST_CHG_DATE")
	private LocalDateTime lastChgDate;
	
}
