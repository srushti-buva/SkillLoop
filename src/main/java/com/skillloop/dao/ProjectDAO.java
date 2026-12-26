package com.skillloop.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.skillloop.pojo.Project;

public class ProjectDAO extends BaseDAO<Project> {
    private static final String SELECT = "SELECT p.*, u.full_name AS owner_name, (SELECT COUNT(*) FROM project_members m "
            + "WHERE m.project_id = p.id AND m.status = 'APPROVED') AS member_count "
            + "FROM projects p JOIN users u ON u.id = p.owner_id ";

    @Override
    protected Project map(ResultSet rs) throws SQLException {
        Project x = new Project();
        x.setId(rs.getInt("id"));
        x.setOwnerId(rs.getInt("owner_id"));
        x.setTitle(rs.getString("title"));
        x.setDescription(rs.getString("description"));
        x.setCategory(rs.getString("category"));
        x.setRequiredSkills(rs.getString("required_skills"));
        x.setMaxMembers(rs.getInt("max_members"));
        x.setStatus(rs.getString("status"));
        x.setDeadline(rs.getObject("deadline", LocalDate.class));
        x.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
        x.setOwnerName(rs.getString("owner_name"));
        x.setMemberCount(rs.getInt("member_count"));
        return x;
    }

    /** Part of a transaction: the service also adds the owner as a member. */
    public int create(Connection con, Project p) throws SQLException {
        String sql = "INSERT INTO projects (owner_id, title, description, category, required_skills, max_members, deadline) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            Object[] values = {p.getOwnerId(), p.getTitle(), p.getDescription(), p.getCategory(),
                    p.getRequiredSkills(), p.getMaxMembers(), p.getDeadline()};
            for (int i = 0; i < values.length; i++) {
                ps.setObject(i + 1, values[i]);
            }
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : 0;
            }
        }
    }

    public boolean update(Project p) {
        return update("UPDATE projects SET title = ?, description = ?, category = ?, required_skills = ?, "
                + "max_members = ?, deadline = ?, status = ? WHERE id = ? AND owner_id = ?",
                p.getTitle(), p.getDescription(), p.getCategory(), p.getRequiredSkills(),
                p.getMaxMembers(), p.getDeadline(), p.getStatus(), p.getId(), p.getOwnerId());
    }

    public boolean delete(int id) {
        return update("DELETE FROM projects WHERE id = ?", id);
    }

    public Project findById(int id) {
        return one(SELECT + "WHERE p.id = ?", id);
    }

    public List<Project> findByMember(int userId) {
        return query(SELECT + "WHERE p.id IN (SELECT project_id FROM project_members "
                + "WHERE user_id = ? AND status = 'APPROVED') ORDER BY p.id DESC", userId);
    }

    public List<Project> search(String keyword, String status, int limit, int offset) {
        String like = "%" + keyword + "%";
        return query(SELECT + "WHERE p.title LIKE ? AND (? = '' OR p.status = ?) ORDER BY p.id DESC LIMIT ? OFFSET ?",
                like, status, status, limit, offset);
    }

    public int countSearch(String keyword, String status) {
        return count("SELECT COUNT(*) FROM projects WHERE title LIKE ? AND (? = '' OR status = ?)",
                "%" + keyword + "%", status, status);
    }
}
