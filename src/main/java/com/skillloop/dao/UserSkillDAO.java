package com.skillloop.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.skillloop.pojo.UserSkill;

public class UserSkillDAO extends BaseDAO<UserSkill> {
    private static final String SELECT = "SELECT us.*, s.name AS skill_name, s.category, u.full_name AS user_name "
            + "FROM user_skills us JOIN skills s ON s.id = us.skill_id JOIN users u ON u.id = us.user_id ";

    @Override
    protected UserSkill map(ResultSet rs) throws SQLException {
        UserSkill us = new UserSkill();
        us.setId(rs.getInt("id"));
        us.setUserId(rs.getInt("user_id"));
        us.setSkillId(rs.getInt("skill_id"));
        us.setSkillType(rs.getString("skill_type"));
        us.setProficiency(rs.getString("proficiency"));
        us.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
        us.setSkillName(rs.getString("skill_name"));
        us.setCategory(rs.getString("category"));
        us.setUserName(rs.getString("user_name"));
        return us;
    }

    public int create(UserSkill us) {
        return insert("INSERT INTO user_skills (user_id, skill_id, skill_type, proficiency) VALUES (?, ?, ?, ?)",
                us.getUserId(), us.getSkillId(), us.getSkillType(), us.getProficiency());
    }

    public boolean updateProficiency(int id, int userId, String proficiency) {
        return update("UPDATE user_skills SET proficiency = ? WHERE id = ? AND user_id = ?", proficiency, id, userId);
    }

    public boolean delete(int id, int userId) {
        return update("DELETE FROM user_skills WHERE id = ? AND user_id = ?", id, userId);
    }

    public List<UserSkill> findByUser(int userId) {
        return query(SELECT + "WHERE us.user_id = ? ORDER BY us.skill_type, s.name", userId);
    }

    /** People who offer a skill that this user wants. */
    public List<UserSkill> recommend(int userId) {
        return query(SELECT + "WHERE us.skill_type = 'OFFER' AND us.user_id <> ? AND u.status = 'ACTIVE' "
                + "AND us.skill_id IN (SELECT skill_id FROM user_skills WHERE user_id = ? AND skill_type = 'WANT') "
                + "ORDER BY s.name", userId, userId);
    }
}
