package in.iaf.database.awamss.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.UpdateTimestamp;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Naveen Sankhala
 *
 */

@ApiIgnore
@Entity
@Table(name="mas_blood_group")
@Setter @Getter
public class MasBloodGroup implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name="Blood_Group_Id")
	private Long bloodGroupId;
	
	@Column(name="Blood_Group_Code")
	private String bloodGroupCode;
	
	@Column(name="Blood_Group_Name")
	private String bloodGroupName;
	
	@Column(name="Status")
	private String status;
	
	@Column(name="Last_Chg_BY")
	private String lastChgBy;
	
	@UpdateTimestamp
	@Column(name="Last_Chg_Date")
	private LocalDateTime lastChgDate;
	
	@Column(name="HIC_CODE")
	private String hisCode;
}
