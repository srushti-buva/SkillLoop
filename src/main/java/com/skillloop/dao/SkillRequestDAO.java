package com.skillloop.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.skillloop.pojo.SkillRequest;

public class SkillRequestDAO extends BaseDAO<SkillRequest> {
    private static final String SELECT = "SELECT r.*, a.full_name AS sender_name, b.full_name AS receiver_name, "
            + "s.name AS skill_name FROM skill_requests r JOIN users a ON a.id = r.sender_id "
            + "JOIN users b ON b.id = r.receiver_id JOIN skills s ON s.id = r.skill_id ";

    @Override
    protected SkillRequest map(ResultSet rs) throws SQLException {
        SkillRequest r = new SkillRequest();
        r.setId(rs.getInt("id"));
        r.setSenderId(rs.getInt("sender_id"));
        r.setReceiverId(rs.getInt("receiver_id"));
        r.setSkillId(rs.getInt("skill_id"));
        r.setMessage(rs.getString("message"));
        r.setStatus(rs.getString("status"));
        r.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
        r.setRespondedAt(rs.getObject("responded_at", LocalDateTime.class));
        r.setSenderName(rs.getString("sender_name"));
        r.setReceiverName(rs.getString("receiver_name"));
        r.setSkillName(rs.getString("skill_name"));
        return r;
    }

    public int create(SkillRequest r) {
        return insert("INSERT INTO skill_requests (sender_id, receiver_id, skill_id, message) VALUES (?, ?, ?, ?)",
                r.getSenderId(), r.getReceiverId(), r.getSkillId(), r.getMessage());
    }

    public SkillRequest findById(int id) {
        return one(SELECT + "WHERE r.id = ?", id);
    }

    public List<SkillRequest> findByUser(int userId) {
        return query(SELECT + "WHERE r.sender_id = ? OR r.receiver_id = ? ORDER BY r.created_at DESC",
                userId, userId);
    }

    /** Only the receiver can answer, and only once. */
    public boolean respond(Connection con, int id, int receiverId, String status) throws SQLException {
        return update(con, "UPDATE skill_requests SET status = ?, responded_at = CURRENT_TIMESTAMP "
                + "WHERE id = ? AND receiver_id = ? AND status = 'PENDING'", status, id, receiverId);
    }
}
