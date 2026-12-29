package in.iaf.database.awamss.entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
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
@Table(name="Menus")
@NamedQueries(value = {
		@NamedQuery(name = "FIND_MENUS",
				query = "select distinct p from Menus p" + 
				" JOIN fetch p.roleMenusList pc where p.status='Y' and pc.masRole.roleCode In(:roleCode) order by p.menuOrder ")
})
@Setter @Getter
public class Menus {
	
	@Id
	@Column(name="Id")
	@SequenceGenerator(name = "MenusSequence", sequenceName = "SEQ_MENUS", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MenusSequence")
	private Long id;
	
	@Column(name="Title", nullable = false, length = 40)
	private String title;
	
	@Column(name="RouterLink", nullable = true, length = 100)
    private String routerLink;
	
	@Column(name="href", nullable = true, length = 100)
    private String href;
	
	@Column(name="Icon", nullable = false, length = 50)
    private String icon;
	
	@Column(name="Target", nullable = true, length = 50)
    private String target;
	
	@Column(name="HasSubMenu", nullable = false, length = 1)
    private boolean hasSubMenu;
    
    @Column(name="ParentId", nullable = false, length = 10)
    private Integer parentId;
    
    @Column(name="Menu_Order", nullable = false, length = 10)
    private Integer menuOrder;
	
    @JsonIgnore
	@Column(name = "Status")
	private String status;
    
    @JsonIgnore
	@OneToMany(mappedBy="menus",targetEntity = RoleMenus.class, cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	private List<RoleMenus> roleMenusList;
	
}
