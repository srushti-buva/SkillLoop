package com.skillloop.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.skillloop.pojo.Submission;

public class SubmissionDAO extends BaseDAO<Submission> {
    private static final String SELECT = "SELECT s.*, u.full_name AS submitter_name, p.title AS project_title "
            + "FROM submissions s JOIN users u ON u.id = s.submitted_by JOIN projects p ON p.id = s.project_id ";

    @Override
    protected Submission map(ResultSet rs) throws SQLException {
        Submission x = new Submission();
        x.setId(rs.getInt("id"));
        x.setProjectId(rs.getInt("project_id"));
        x.setSubmittedBy(rs.getInt("submitted_by"));
        x.setRepoUrl(rs.getString("repo_url"));
        x.setFilePath(rs.getString("file_path"));
        x.setNotes(rs.getString("notes"));
        x.setStatus(rs.getString("status"));
        x.setSubmittedAt(rs.getObject("submitted_at", LocalDateTime.class));
        x.setSubmitterName(rs.getString("submitter_name"));
        x.setProjectTitle(rs.getString("project_title"));
        return x;
    }

    public int create(Submission s) {
        return insert("INSERT INTO submissions (project_id, submitted_by, repo_url, file_path, notes) VALUES (?, ?, ?, ?, ?)",
                s.getProjectId(), s.getSubmittedBy(), s.getRepoUrl(), s.getFilePath(), s.getNotes());
    }

    public boolean updateStatus(Connection con, int id, String status) throws SQLException {
        return update(con, "UPDATE submissions SET status = ? WHERE id = ? AND status = 'SUBMITTED'", status, id);
    }

    public Submission findById(int id) {
        return one(SELECT + "WHERE s.id = ?", id);
    }

    public List<Submission> findByProject(int projectId) {
        return query(SELECT + "WHERE s.project_id = ? ORDER BY s.submitted_at DESC", projectId);
    }
}
