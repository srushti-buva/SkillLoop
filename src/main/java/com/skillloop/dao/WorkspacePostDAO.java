package com.skillloop.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.skillloop.pojo.WorkspacePost;

public class WorkspacePostDAO extends BaseDAO<WorkspacePost> {

    @Override
    protected WorkspacePost map(ResultSet rs) throws SQLException {
        WorkspacePost x = new WorkspacePost();
        x.setId(rs.getInt("id"));
        x.setProjectId(rs.getInt("project_id"));
        x.setUserId(rs.getInt("user_id"));
        x.setContent(rs.getString("content"));
        x.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
        x.setUserName(rs.getString("full_name"));
        return x;
    }

    public int create(WorkspacePost p) {
        return insert("INSERT INTO workspace_posts (project_id, user_id, content) VALUES (?, ?, ?)",
                p.getProjectId(), p.getUserId(), p.getContent());
    }

    public List<WorkspacePost> findByProject(int projectId) {
        return query("SELECT w.*, u.full_name FROM workspace_posts w JOIN users u ON u.id = w.user_id "
                + "WHERE w.project_id = ? ORDER BY w.id DESC", projectId);
    }

    public boolean delete(int id, int userId) {
        return update("DELETE FROM workspace_posts WHERE id = ? AND user_id = ?", id, userId);
    }
}
