package com.skillloop.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

import com.skillloop.pojo.PasswordResetToken;

public class PasswordResetTokenDAO extends BaseDAO<PasswordResetToken> {

    @Override
    protected PasswordResetToken map(ResultSet rs) throws SQLException {
        PasswordResetToken x = new PasswordResetToken();
        x.setId(rs.getInt("id"));
        x.setUserId(rs.getInt("user_id"));
        x.setTokenHash(rs.getString("token_hash"));
        x.setExpiresAt(rs.getObject("expires_at", LocalDateTime.class));
        x.setUsed(rs.getBoolean("used"));
        x.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
        return x;
    }

    /** The link is valid for 30 minutes, measured by the database clock. */
    public int create(int userId, String tokenHash) {
        return insert("INSERT INTO password_reset_tokens (user_id, token_hash, expires_at) "
                + "VALUES (?, ?, DATE_ADD(NOW(), INTERVAL 30 MINUTE))", userId, tokenHash);
    }

    public PasswordResetToken findValid(String tokenHash) {
        return one("SELECT * FROM password_reset_tokens WHERE token_hash = ? AND used = FALSE AND expires_at > NOW()",
                tokenHash);
    }

    public boolean markUsed(int id) {
        return update("UPDATE password_reset_tokens SET used = TRUE WHERE id = ? AND used = FALSE", id);
    }
}
