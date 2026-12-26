package com.skillloop.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.skillloop.pojo.User;

public class UserDAO extends BaseDAO<User> {

    @Override
    protected User map(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getInt("id"));
        u.setFullName(rs.getString("full_name"));
        u.setEmail(rs.getString("email"));
        u.setPasswordHash(rs.getString("password_hash"));
        u.setRole(rs.getString("role"));
        u.setStatus(rs.getString("status"));
        u.setHeadline(rs.getString("headline"));
        u.setBio(rs.getString("bio"));
        u.setLocation(rs.getString("location"));
        u.setGithubUrl(rs.getString("github_url"));
        u.setLinkedinUrl(rs.getString("linkedin_url"));
        u.setProfileCompleted(rs.getBoolean("profile_completed"));
        u.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
        return u;
    }

    public int create(User u) {
        return insert("INSERT INTO users (full_name, email, password_hash) VALUES (?, ?, ?)",
                u.getFullName(), u.getEmail(), u.getPasswordHash());
    }

    public User findById(int id) {
        return one("SELECT * FROM users WHERE id = ?", id);
    }

    public User findByEmail(String email) {
        return one("SELECT * FROM users WHERE email = ?", email);
    }

    public boolean updateProfile(User u) {
        return update("UPDATE users SET full_name = ?, headline = ?, bio = ?, location = ?, github_url = ?, "
                + "linkedin_url = ?, profile_completed = TRUE WHERE id = ?",
                u.getFullName(), u.getHeadline(), u.getBio(), u.getLocation(),
                u.getGithubUrl(), u.getLinkedinUrl(), u.getId());
    }

    public boolean updatePassword(int id, String passwordHash) {
        return update("UPDATE users SET password_hash = ? WHERE id = ?", passwordHash, id);
    }

    public boolean updateStatus(int id, String status) {
        return update("UPDATE users SET status = ? WHERE id = ? AND role = 'USER'", status, id);
    }

    public List<User> search(String keyword, int limit, int offset) {
        String like = "%" + keyword + "%";
        return query("SELECT * FROM users WHERE full_name LIKE ? OR email LIKE ? ORDER BY id DESC LIMIT ? OFFSET ?",
                like, like, limit, offset);
    }

    public int countSearch(String keyword) {
        String like = "%" + keyword + "%";
        return count("SELECT COUNT(*) FROM users WHERE full_name LIKE ? OR email LIKE ?", like, like);
    }
}
