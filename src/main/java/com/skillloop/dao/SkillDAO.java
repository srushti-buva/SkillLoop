package com.skillloop.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.skillloop.pojo.Skill;

public class SkillDAO extends BaseDAO<Skill> {
    private static final String WHERE = " FROM skills WHERE name LIKE ? AND (? = '' OR category = ?)";

    @Override
    protected Skill map(ResultSet rs) throws SQLException {
        Skill s = new Skill();
        s.setId(rs.getInt("id"));
        s.setName(rs.getString("name"));
        s.setCategory(rs.getString("category"));
        s.setDescription(rs.getString("description"));
        s.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
        return s;
    }

    public int create(Skill s) {
        return insert("INSERT INTO skills (name, category, description) VALUES (?, ?, ?)",
                s.getName(), s.getCategory(), s.getDescription());
    }

    public boolean update(Skill s) {
        return update("UPDATE skills SET name = ?, category = ?, description = ? WHERE id = ?",
                s.getName(), s.getCategory(), s.getDescription(), s.getId());
    }

    public boolean delete(int id) {
        return update("DELETE FROM skills WHERE id = ?", id);
    }

    public Skill findById(int id) {
        return one("SELECT * FROM skills WHERE id = ?", id);
    }

    public List<Skill> findAll() {
        return query("SELECT * FROM skills ORDER BY name");
    }

    public List<Skill> search(String keyword, String category, int limit, int offset) {
        return query("SELECT *" + WHERE + " ORDER BY name LIMIT ? OFFSET ?",
                "%" + keyword + "%", category, category, limit, offset);
    }

    public int countSearch(String keyword, String category) {
        return count("SELECT COUNT(*)" + WHERE, "%" + keyword + "%", category, category);
    }
}
