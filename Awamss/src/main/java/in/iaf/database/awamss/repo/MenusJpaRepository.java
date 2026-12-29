package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.Menus;

/**
 * @author Shubham Gupta
 *
 */

@Repository
public interface MenusJpaRepository extends JpaRepository<Menus, Long> {

	Page<Menus> findByHasSubMenuAndStatusAndTitleIgnoreCaseContaining(boolean HasSubMenu, String status, String title, Pageable paging);
	
	Page<Menus> findByHasSubMenuAndStatus(boolean HasSubMenu, String status, Pageable paging);

	@Query("Select max(menuOrder) from Menus")
	Integer getMaxOrderId();
	
	List<Menus> findByStatusOrderById(String status);

}