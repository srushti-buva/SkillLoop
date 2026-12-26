package com.skillloop.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

import com.skillloop.pojo.Admin;

public class AdminDAO extends BaseDAO<Admin> {

    @Override
    protected Admin map(ResultSet rs) throws SQLException {
        Admin a = new Admin();
        a.setId(rs.getInt("id"));
        a.setUserId(rs.getInt("user_id"));
        a.setDesignation(rs.getString("designation"));
        a.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
        return a;
    }

    public Admin findByUserId(int userId) {
        return one("SELECT * FROM admin WHERE user_id = ?", userId);
    }
}
