package com.skillloop.service;

import java.util.List;

import com.skillloop.dao.ProjectDAO;
import com.skillloop.dao.UserDAO;
import com.skillloop.pojo.User;
import com.skillloop.util.PageUtil;
import com.skillloop.util.ValidationException;

/** Admin actions. The admin filter guards the URLs. */
public class AdminService {
    private final UserDAO userDAO = new UserDAO();
    private final ProjectDAO projectDAO = new ProjectDAO();

    public List<User> users(String keyword, int page) {
        List<User> list = userDAO.search(keyword == null ? "" : keyword.trim(), PageUtil.PAGE_SIZE, PageUtil.offset(page));
        list.forEach(u -> u.setPasswordHash(null));
        return list;
    }

    public int countUsers(String keyword) {
        return userDAO.countSearch(keyword == null ? "" : keyword.trim());
    }

    public void setBlocked(int userId, boolean blocked) {
        if (!userDAO.updateStatus(userId, blocked ? "BLOCKED" : "ACTIVE")) {
            throw new ValidationException("This account cannot be changed.");
        }
    }

    public void deleteProject(int projectId) {
        projectDAO.delete(projectId);
    }
}
