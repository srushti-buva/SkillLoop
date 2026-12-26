package com.skillloop.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.skillloop.pojo.ContactMessage;

public class ContactMessageDAO extends BaseDAO<ContactMessage> {

    @Override
    protected ContactMessage map(ResultSet rs) throws SQLException {
        ContactMessage x = new ContactMessage();
        x.setId(rs.getInt("id"));
        x.setName(rs.getString("name"));
        x.setEmail(rs.getString("email"));
        x.setSubject(rs.getString("subject"));
        x.setMessage(rs.getString("message"));
        x.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
        return x;
    }

    public int create(ContactMessage m) {
        return insert("INSERT INTO contact_messages (name, email, subject, message) VALUES (?, ?, ?, ?)",
                m.getName(), m.getEmail(), m.getSubject(), m.getMessage());
    }

    public List<ContactMessage> findRecent(int limit) {
        return query("SELECT * FROM contact_messages ORDER BY id DESC LIMIT ?", limit);
    }
}
