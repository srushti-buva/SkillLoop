package com.skillloop.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.skillloop.pojo.Notification;

public class NotificationDAO extends BaseDAO<Notification> {

    @Override
    protected Notification map(ResultSet rs) throws SQLException {
        Notification x = new Notification();
        x.setId(rs.getInt("id"));
        x.setUserId(rs.getInt("user_id"));
        x.setTitle(rs.getString("title"));
        x.setMessage(rs.getString("message"));
        x.setLink(rs.getString("link"));
        x.setRead(rs.getBoolean("is_read"));
        x.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
        return x;
    }

    public int create(int userId, String title, String message, String link) {
        return insert("INSERT INTO notifications (user_id, title, message, link) VALUES (?, ?, ?, ?)",
                userId, title, message, link);
    }

    public List<Notification> findByUser(int userId, int limit, int offset) {
        return query("SELECT * FROM notifications WHERE user_id = ? ORDER BY id DESC LIMIT ? OFFSET ?",
                userId, limit, offset);
    }

    public int countByUser(int userId) {
        return count("SELECT COUNT(*) FROM notifications WHERE user_id = ?", userId);
    }

    public int countUnread(int userId) {
        return count("SELECT COUNT(*) FROM notifications WHERE user_id = ? AND is_read = FALSE", userId);
    }

    public boolean markAllRead(int userId) {
        return update("UPDATE notifications SET is_read = TRUE WHERE user_id = ?", userId);
    }
}
