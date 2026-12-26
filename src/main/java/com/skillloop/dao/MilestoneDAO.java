package com.skillloop.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.skillloop.pojo.Milestone;

public class MilestoneDAO extends BaseDAO<Milestone> {

    @Override
    protected Milestone map(ResultSet rs) throws SQLException {
        Milestone x = new Milestone();
        x.setId(rs.getInt("id"));
        x.setProjectId(rs.getInt("project_id"));
        x.setTitle(rs.getString("title"));
        x.setDescription(rs.getString("description"));
        x.setDueDate(rs.getObject("due_date", LocalDate.class));
        x.setStatus(rs.getString("status"));
        x.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
        return x;
    }

    public int create(Milestone m) {
        return insert("INSERT INTO milestones (project_id, title, description, due_date) VALUES (?, ?, ?, ?)",
                m.getProjectId(), m.getTitle(), m.getDescription(), m.getDueDate());
    }

    public boolean updateStatus(int id, int projectId, String status) {
        return update("UPDATE milestones SET status = ? WHERE id = ? AND project_id = ?", status, id, projectId);
    }

    public boolean delete(int id, int projectId) {
        return update("DELETE FROM milestones WHERE id = ? AND project_id = ?", id, projectId);
    }

    public List<Milestone> findByProject(int projectId) {
        return query("SELECT * FROM milestones WHERE project_id = ? ORDER BY due_date", projectId);
    }
}
