package in.iaf.jwt.resource;

import javax.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

/**
 * @author Shubham Gupta
 *
 */

@Setter @Getter
public class MenuBo {
	
	@NotNull
	private String title;
	
	@NotNull
    private String routerLink;
	
    private String href;
	
    @NotNull
    private String icon;
	
    private String target;
	
    @NotNull
    private boolean hasSubMenu;
    
    @NotNull
    private long parentId;
    
    private Integer menuOrder;
    
    @NotNull
    private Integer[] roleIds;
	
    
}
