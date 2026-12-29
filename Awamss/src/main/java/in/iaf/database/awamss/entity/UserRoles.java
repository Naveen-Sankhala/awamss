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

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Shubham Gupta
 *
 */

@ApiIgnore
@Entity
@Table(name="USER_ROLES")
@Setter @Getter
public class UserRoles  {
	
	@Id
	@Column(name="USERROLE_ID")
	@SequenceGenerator(name = "UserRolesSequence", sequenceName = "SEQ_USER_ROLES", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="UserRolesSequence")
	private Long userRoleId;
	
	@Column(name = "ROLE_ID")
	private Long roleId;
	
	@OneToOne
	@JoinColumn(name="ROLE_ID",insertable=false,updatable=false)
	private MasRole masRole;
	
	@Column(name = "HOSPITAL_ID")
	private Long hospitalId;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="HOSPITAL_ID",insertable=false,updatable=false)
	private MasHospital masHospital;
	
	//@JsonBackReference 
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="USER_ID",nullable = false)	
	private Users users;
	
	@Column(name = "Status")
	private String status;
	
	@Column(name = "CREATED_BY")
	private Long createdBy;

	@CreationTimestamp
	@Column(name="Created_Date")
	private LocalDateTime createdDate;

	@Column(name = "LAST_CHG_BY")
	private Long lastChangedBy;

	@UpdateTimestamp
	@Column(name="last_chg_date")
	private LocalDateTime lastChgDate;

}
