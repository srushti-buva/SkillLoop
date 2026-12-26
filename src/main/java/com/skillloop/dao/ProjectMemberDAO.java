package com.skillloop.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.skillloop.pojo.ProjectMember;

public class ProjectMemberDAO extends BaseDAO<ProjectMember> {
    private static final String SELECT = "SELECT m.*, u.full_name, u.email FROM project_members m "
            + "JOIN users u ON u.id = m.user_id ";

    @Override
    protected ProjectMember map(ResultSet rs) throws SQLException {
        ProjectMember x = new ProjectMember();
        x.setId(rs.getInt("id"));
        x.setProjectId(rs.getInt("project_id"));
        x.setUserId(rs.getInt("user_id"));
        x.setMemberRole(rs.getString("member_role"));
        x.setStatus(rs.getString("status"));
        x.setJoinedAt(rs.getObject("joined_at", LocalDateTime.class));
        x.setUserName(rs.getString("full_name"));
        x.setEmail(rs.getString("email"));
        return x;
    }

    public boolean addOwner(Connection con, int projectId, int userId) throws SQLException {
        return update(con, "INSERT INTO project_members (project_id, user_id, member_role, status) "
                + "VALUES (?, ?, 'Owner', 'APPROVED')", projectId, userId);
    }

    public int requestJoin(int projectId, int userId) {
        return insert("INSERT INTO project_members (project_id, user_id) VALUES (?, ?)", projectId, userId);
    }

    public boolean updateStatus(int id, int projectId, String status) {
        return update("UPDATE project_members SET status = ? WHERE id = ? AND project_id = ? "
                + "AND member_role <> 'Owner'", status, id, projectId);
    }

    public boolean remove(int id, int projectId) {
        return update("DELETE FROM project_members WHERE id = ? AND project_id = ? AND member_role <> 'Owner'",
                id, projectId);
    }

    public List<ProjectMember> findByProject(int projectId) {
        return query(SELECT + "WHERE m.project_id = ? ORDER BY m.joined_at", projectId);
    }

    public ProjectMember findOne(int projectId, int userId) {
        return one(SELECT + "WHERE m.project_id = ? AND m.user_id = ?", projectId, userId);
    }
}
