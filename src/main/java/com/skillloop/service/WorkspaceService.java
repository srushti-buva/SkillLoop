package com.skillloop.service;

import java.util.List;

import com.skillloop.dao.WorkspacePostDAO;
import com.skillloop.pojo.WorkspacePost;
import com.skillloop.util.ValidationUtil;

/** Team discussion board. */
public class WorkspaceService {
    private final WorkspacePostDAO postDAO = new WorkspacePostDAO();
    private final TeamService team = new TeamService();

    public List<WorkspacePost> posts(int projectId, int userId) {
        team.requireMember(projectId, userId);
        return postDAO.findByProject(projectId);
    }

    public void add(int projectId, int userId, String content) {
        team.requireMember(projectId, userId);
        WorkspacePost post = new WorkspacePost();
        post.setProjectId(projectId);
        post.setUserId(userId);
        post.setContent(ValidationUtil.required(content, "Message", 2000));
        postDAO.create(post);
    }

    public void delete(int id, int userId) {
        postDAO.delete(id, userId);
    }
}
