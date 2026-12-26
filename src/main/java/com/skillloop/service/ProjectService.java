package com.skillloop.service;

import java.util.List;
import java.time.LocalDate;

import com.skillloop.dao.ProjectDAO;
import com.skillloop.dao.ProjectMemberDAO;
import com.skillloop.pojo.Project;
import com.skillloop.util.PageUtil;
import com.skillloop.util.Transaction;
import com.skillloop.util.ValidationException;
import com.skillloop.util.ValidationUtil;

/** Project creation and management. */
public class ProjectService {
    private final ProjectDAO projectDAO = new ProjectDAO();
    private final ProjectMemberDAO memberDAO = new ProjectMemberDAO();

    public int create(Project p) {
        check(p);
        return Transaction.call(con -> {
            int id = projectDAO.create(con, p);
            memberDAO.addOwner(con, id, p.getOwnerId());
            return id;
        });
    }

    public void update(Project p) {
        check(p);
        Project old = get(p.getId());
        if (old.getOwnerId() != p.getOwnerId()) {
            throw new ValidationException("Only the owner can edit this project.");
        }
        if ("COMPLETED".equals(old.getStatus())) {
            throw new ValidationException("A completed project cannot be changed.");
        }
        if (!"OPEN".equals(p.getStatus()) && !"IN_PROGRESS".equals(p.getStatus())) {
            throw new ValidationException("Choose open or in progress.");
        }
        projectDAO.update(p);
    }

    public Project get(int id) {
        Project p = projectDAO.findById(id);
        if (p == null) {
            throw new ValidationException("Project not found.");
        }
        return p;
    }

    public List<Project> mine(int userId) {
        return projectDAO.findByMember(userId);
    }

    public List<Project> search(String keyword, String status, int page) {
        return projectDAO.search(keyword == null ? "" : keyword.trim(), status == null ? "" : status,
                PageUtil.PAGE_SIZE, PageUtil.offset(page));
    }

    public int count(String keyword, String status) {
        return projectDAO.countSearch(keyword == null ? "" : keyword.trim(), status == null ? "" : status);
    }

    private void check(Project p) {
        p.setTitle(ValidationUtil.required(p.getTitle(), "Title", 150));
        p.setDescription(ValidationUtil.required(p.getDescription(), "Description", 5000));
        p.setCategory(ValidationUtil.required(p.getCategory(), "Category", 100));
        if (p.getMaxMembers() < 2 || p.getMaxMembers() > 20) {
            throw new ValidationException("Team size must be 2 to 20.");
        }
        if (p.getDeadline() != null && p.getDeadline().isBefore(LocalDate.now())) {
            throw new ValidationException("Deadline cannot be in the past.");
        }
    }
}
