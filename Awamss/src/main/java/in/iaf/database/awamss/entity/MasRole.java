package in.iaf.database.awamss.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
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
@Table(name="Mas_Role")
@Setter @Getter
public class MasRole {

	@Id
	@Column(name="Role_Id")
	@SequenceGenerator(name = "MasRoleSequence", sequenceName = "SEQ_MAS_ROLE", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MasRoleSequence")
	private Long roleId;

	@Column(name="Role_Name")
	private String roleName;

	@Column(name="Role_Code")
	private String roleCode;

	@JsonIgnore
	@Column(name = "Status")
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

	public MasRole() {

	}

}
