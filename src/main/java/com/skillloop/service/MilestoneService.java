package com.skillloop.service;

import java.util.List;

import com.skillloop.dao.MilestoneDAO;
import com.skillloop.pojo.Milestone;
import com.skillloop.util.ValidationException;
import com.skillloop.util.ValidationUtil;

/** Project milestones. */
public class MilestoneService {
    private final MilestoneDAO milestoneDAO = new MilestoneDAO();
    private final TeamService team = new TeamService();

    public List<Milestone> list(int projectId, int userId) {
        team.requireMember(projectId, userId);
        return milestoneDAO.findByProject(projectId);
    }

    public void add(Milestone m, int userId) {
        team.requireOwner(m.getProjectId(), userId);
        m.setTitle(ValidationUtil.required(m.getTitle(), "Title", 150));
        if (m.getDueDate() == null) {
            throw new ValidationException("Due date is required.");
        }
        milestoneDAO.create(m);
    }

    public void updateStatus(int id, int projectId, int userId, String status) {
        team.requireMember(projectId, userId);
        if (status == null || !status.matches("PENDING|IN_PROGRESS|COMPLETED")) {
            throw new ValidationException("Invalid status.");
        }
        milestoneDAO.updateStatus(id, projectId, status);
    }

    public void delete(int id, int projectId, int userId) {
        team.requireOwner(projectId, userId);
        milestoneDAO.delete(id, projectId);
    }
}
