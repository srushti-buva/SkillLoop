package com.skillloop.service;

import java.util.List;

import com.skillloop.dao.ProjectDAO;
import com.skillloop.dao.SkillCreditDAO;
import com.skillloop.dao.SubmissionDAO;
import com.skillloop.pojo.Project;
import com.skillloop.pojo.ProjectMember;
import com.skillloop.pojo.Submission;
import com.skillloop.util.Transaction;
import com.skillloop.util.ValidationException;
import com.skillloop.util.ValidationUtil;

/** Project submission and approval. */
public class SubmissionService {
    private static final int COMPLETION_CREDITS = 20;
    private static final Object APPROVAL_LOCK = new Object();
    private final SubmissionDAO submissionDAO = new SubmissionDAO();
    private final ProjectDAO projectDAO = new ProjectDAO();
    private final SkillCreditDAO creditDAO = new SkillCreditDAO();
    private final TeamService team = new TeamService();
    private final NotificationService notifications = new NotificationService();

    public List<Submission> list(int projectId, int userId) {
        team.requireMember(projectId, userId);
        return submissionDAO.findByProject(projectId);
    }

    public Submission get(int id, int userId) {
        Submission s = submissionDAO.findById(id);
        if (s == null) {
            throw new ValidationException("Submission not found.");
        }
        team.requireMember(s.getProjectId(), userId);
        return s;
    }

    public void submit(Submission s) {
        team.requireMember(s.getProjectId(), s.getSubmittedBy());
        s.setRepoUrl(ValidationUtil.required(s.getRepoUrl(), "Repository URL", 255));
        if (!s.getRepoUrl().startsWith("https://")) {
            throw new ValidationException("Repository URL must start with https://");
        }
        submissionDAO.create(s);
    }

    /** First approval completes the project and rewards the members. */
    public void review(int submissionId, int ownerId, boolean approve) {
        Submission s = get(submissionId, ownerId);
        synchronized (APPROVAL_LOCK) {
            Project p = team.requireOwner(s.getProjectId(), ownerId);
            boolean reward = approve && !"COMPLETED".equals(p.getStatus());
            Transaction.run(con -> {
                if (!submissionDAO.updateStatus(con, submissionId, approve ? "APPROVED" : "REJECTED")) {
                    throw new ValidationException("This submission was already reviewed.");
                }
                if (reward) {
                    for (ProjectMember m : team.members(p.getId())) {
                        if ("APPROVED".equals(m.getStatus()) && m.getUserId() != ownerId) {
                            creditDAO.add(con, m.getUserId(), COMPLETION_CREDITS, "EARN", "Project: " + p.getTitle());
                        }
                    }
                }
            });
            if (reward) {
                p.setStatus("COMPLETED");
                projectDAO.update(p);
            }
        }
        notifications.notify(s.getSubmittedBy(), "Submission reviewed",
                "Your submission was " + (approve ? "approved." : "rejected."),
                "/projects/submission?id=" + s.getProjectId());
    }
}
