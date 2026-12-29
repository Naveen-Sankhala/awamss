package in.iaf.dashboard.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.iaf.database.awamss.entity.UserTodo;

/**
 * @author Shubham Gupta
 *
 */

@Service
public interface IDashboardService {

	List<UserTodo> getTodo(Long userId);

	boolean saveTodo(UserTodo userTodo);

	boolean deleteTodo(long id);

}
