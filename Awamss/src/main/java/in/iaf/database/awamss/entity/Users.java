package in.iaf.database.awamss.entity;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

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
@Table(name="Users")
/*@NamedQueries(value = {
		@NamedQuery(name = "FIND_BY_USERNAME_AND_USERROLLS_HOSPITAL",
				query = "select distinct p from Users p" + 
				" JOIN fetch p.userRoleList pc where p.username=:username and pc.hospitalId=:hospitalId")
})*/
@Setter @Getter
public class Users {
	
	@Id
	@Column(name="user_id")
	@SequenceGenerator(name = "UsersSequence", sequenceName = "SEQ_USERS", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="UsersSequence")
	private Long userId;
	
	@Column(name="login_name", nullable = false, length = 50)
	private String loginName;
	
	@Column(name="user_name", nullable = false, unique = true, length = 20)
	private String username;
	
	@Column(name="email_address")
	private String emailAddress;
	
	@Column(name ="PATIENT_ID")
	private Long patientId;
	
	@Column(name ="created_by")
	private Long createdBy;
	
	@CreationTimestamp
	@Column(name="created_date")
	private LocalDateTime createdDate;

	@Column(name = "Status", nullable = false, length = 1)
	private String status;
	
	@Column(name="last_chg_by")
	private Long lastChgBy;
	
	@UpdateTimestamp
	@Column(name="last_chg_date")
	private LocalDateTime lastChgDate;

	@JsonIgnore
	//@JsonManagedReference
	@OneToMany(mappedBy="users",cascade = CascadeType.ALL ,fetch = FetchType.LAZY)
	private Set<UserRoles> userRoleList;
	
	@JsonIgnore
	@OneToMany(mappedBy="users",cascade = CascadeType.ALL ,fetch = FetchType.LAZY)
	private Set<UserHospitals> userHospitals =new HashSet<>();

	public Users() {
		
	}
}
