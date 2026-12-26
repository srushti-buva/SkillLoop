package com.skillloop.service;

import java.util.List;

import com.skillloop.dao.ProjectMemberDAO;
import com.skillloop.pojo.Project;
import com.skillloop.pojo.ProjectMember;
import com.skillloop.util.ValidationException;

/** Team membership and permissions. */
public class TeamService {
    private final ProjectMemberDAO memberDAO = new ProjectMemberDAO();
    private final ProjectService projects = new ProjectService();
    private final NotificationService notifications = new NotificationService();

    public List<ProjectMember> members(int projectId) {
        return memberDAO.findByProject(projectId);
    }

    public ProjectMember membership(int projectId, int userId) {
        return memberDAO.findOne(projectId, userId);
    }

    public void requireMember(int projectId, int userId) {
        ProjectMember m = membership(projectId, userId);
        if (m == null || !"APPROVED".equals(m.getStatus())) {
            throw new ValidationException("Only team members can do this.");
        }
    }

    public Project requireOwner(int projectId, int userId) {
        Project p = projects.get(projectId);
        if (p.getOwnerId() != userId) {
            throw new ValidationException("Only the project owner can do this.");
        }
        return p;
    }

    public void requestJoin(int projectId, int userId) {
        Project p = projects.get(projectId);
        if (!"OPEN".equals(p.getStatus()) || p.getMemberCount() >= p.getMaxMembers()) {
            throw new ValidationException("This project is not accepting members.");
        }
        if (membership(projectId, userId) != null) {
            throw new ValidationException("You already sent a request.");
        }
        memberDAO.requestJoin(projectId, userId);
        notifications.notify(p.getOwnerId(), "Join request", "Someone wants to join " + p.getTitle(),
                "/projects/team?id=" + projectId);
    }

    public void decide(int projectId, int ownerId, int memberId, boolean approve) {
        Project p = requireOwner(projectId, ownerId);
        if (approve && p.getMemberCount() >= p.getMaxMembers()) {
            throw new ValidationException("The team is full.");
        }
        memberDAO.updateStatus(memberId, projectId, approve ? "APPROVED" : "REJECTED");
    }

    public void remove(int projectId, int ownerId, int memberId) {
        requireOwner(projectId, ownerId);
        memberDAO.remove(memberId, projectId);
    }
}
