package in.iaf.database.awamss.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;

import lombok.Getter;
import lombok.Setter;
import springfox.documentation.annotations.ApiIgnore;

/**
 * @author Shubham Gupta
 *
 */

@ApiIgnore
@Entity
@Table(name="Role_Menus")
@Setter @Getter
public class RoleMenus {
	
	@Id
	@Column(name="Id")
	@SequenceGenerator(name = "RoleMenusSequence", sequenceName = "SEQ_ROLE_MENUS", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="RoleMenusSequence")
	private Long id;
	
	@Column(name="Role_Id", nullable = false, length = 10)
	private Long roleId;
	
	@ManyToOne
	@JoinColumn(name="Role_Id",insertable=false,updatable=false)
	private MasRole masRole;
	
	
	//@Column(name="Menu_Id", nullable = false, length = 10)
	//private Integer menuId;
	
	@ManyToOne
	@JoinColumn(name="Menu_Id",nullable = false)	
	private Menus menus;
	
	@Column(name="Status", nullable = false, length = 1)
	private String status;
	
	@Column(name="Created_By")
	private Long createdBy;
	
	@CreationTimestamp
	@Column(name="created_date")
	private LocalDateTime createdDate;
}
