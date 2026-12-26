package com.skillloop.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.skillloop.pojo.SkillCredit;

public class SkillCreditDAO extends BaseDAO<SkillCredit> {

    @Override
    protected SkillCredit map(ResultSet rs) throws SQLException {
        SkillCredit x = new SkillCredit();
        x.setId(rs.getInt("id"));
        x.setUserId(rs.getInt("user_id"));
        x.setAmount(rs.getInt("amount"));
        x.setTransactionType(rs.getString("transaction_type"));
        x.setDescription(rs.getString("description"));
        x.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
        return x;
    }

    /** amount is always positive; transactionType says EARN or SPEND. */
    public boolean add(Connection con, int userId, int amount, String type, String description) throws SQLException {
        return update(con, "INSERT INTO skill_credits (user_id, amount, transaction_type, description) VALUES (?, ?, ?, ?)",
                userId, amount, type, description);
    }

    public List<SkillCredit> findByUser(int userId, int limit, int offset) {
        return query("SELECT * FROM skill_credits WHERE user_id = ? ORDER BY id DESC LIMIT ? OFFSET ?",
                userId, limit, offset);
    }

    public int countByUser(int userId) {
        return count("SELECT COUNT(*) FROM skill_credits WHERE user_id = ?", userId);
    }

    public int balance(int userId) {
        return count("SELECT COALESCE(SUM(CASE WHEN transaction_type = 'EARN' THEN amount ELSE -amount END), 0) "
                + "FROM skill_credits WHERE user_id = ?", userId);
    }
}
