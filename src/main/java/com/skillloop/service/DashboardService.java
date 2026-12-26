package com.skillloop.service;

import com.skillloop.dao.NotificationDAO;
import com.skillloop.dao.ProjectDAO;
import com.skillloop.dao.SkillCreditDAO;
import com.skillloop.dao.SkillDAO;
import com.skillloop.dao.SkillRequestDAO;
import com.skillloop.dao.UserDAO;
import com.skillloop.pojo.DashboardStats;

/** Dashboard statistics. */
public class DashboardService {
    private final UserDAO userDAO = new UserDAO();
    private final SkillDAO skillDAO = new SkillDAO();
    private final ProjectDAO projectDAO = new ProjectDAO();
    private final SkillRequestDAO requestDAO = new SkillRequestDAO();
    private final NotificationDAO notificationDAO = new NotificationDAO();
    private final SkillCreditDAO creditDAO = new SkillCreditDAO();

    public DashboardStats stats(int userId) {
        DashboardStats s = new DashboardStats();
        s.setTotalUsers(userDAO.countSearch(""));
        s.setTotalSkills(skillDAO.countSearch("", ""));
        s.setTotalProjects(projectDAO.countSearch("", ""));
        s.setOpenProjects(projectDAO.countSearch("", "OPEN"));
        s.setPendingRequests((int) requestDAO.findByUser(userId).stream()
                .filter(r -> r.getReceiverId() == userId && "PENDING".equals(r.getStatus())).count());
        s.setUnreadNotifications(notificationDAO.countUnread(userId));
        s.setCreditBalance(creditDAO.balance(userId));
        return s;
    }
}
