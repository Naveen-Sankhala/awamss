package in.iaf.dashboard.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import in.iaf.dashboard.dao.IDashboardDao;
import in.iaf.database.awamss.entity.UserTodo;
import in.iaf.util.NotFoundException;

/**
 * @author Shubham Gupta
 *
 */

@Service
public class DashboardService implements IDashboardService{
	
	@Autowired
	private MessageSource messageSource; 
	
	@Autowired
	private IDashboardDao iDashboardDao;

	@Override
	public List<UserTodo> getTodo(Long userId) {
		 List<UserTodo> userTodoList=iDashboardDao.getTodo(userId);
		 if (userTodoList==null || userTodoList.isEmpty()) {
			 throw new NotFoundException(messageSource.getMessage("7", null, LocaleContextHolder.getLocale()));
		 }
		return userTodoList;
	}

	@Override
	public boolean saveTodo(UserTodo userTodo) {
		return iDashboardDao.saveTodo(userTodo);
	}

	@Override
	public boolean deleteTodo(long id) {
		return iDashboardDao.deleteTodo(id);
	}
}
