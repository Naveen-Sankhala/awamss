package in.iaf.dashboard.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.iaf.database.awamss.entity.UserTodo;
import in.iaf.database.awamss.repo.UserTodoJpaRepository;

/**
 * @author Shubham Gupta
 *
 */

@Service
public class DashboardDao implements IDashboardDao{
	
	@Autowired
	private UserTodoJpaRepository userTodoJpaRepo;

	@Override
	public List<UserTodo> getTodo(Long userId) {
		return userTodoJpaRepo.findByUserId(userId);
		
	}

	@Override
	public boolean saveTodo(UserTodo userTodo) {
		return userTodoJpaRepo.save(userTodo)!=null;
	}

	@Override
	public boolean deleteTodo(long id) {
		userTodoJpaRepo.deleteById(id);
		return true;
	}

}
