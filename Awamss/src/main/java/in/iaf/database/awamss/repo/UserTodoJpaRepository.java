package in.iaf.database.awamss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.iaf.database.awamss.entity.UserTodo;

@Repository
public interface UserTodoJpaRepository extends JpaRepository<UserTodo, Long> {

	List<UserTodo> findByUserId(Long userId);

}
