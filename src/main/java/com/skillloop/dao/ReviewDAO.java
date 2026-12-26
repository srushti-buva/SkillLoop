package com.skillloop.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.skillloop.pojo.Review;

public class ReviewDAO extends BaseDAO<Review> {
    private static final String SELECT = "SELECT r.*, a.full_name AS reviewer_name, b.full_name AS reviewee_name, "
            + "p.title AS project_title FROM reviews r JOIN users a ON a.id = r.reviewer_id "
            + "JOIN users b ON b.id = r.reviewee_id JOIN projects p ON p.id = r.project_id ";

    @Override
    protected Review map(ResultSet rs) throws SQLException {
        Review x = new Review();
        x.setId(rs.getInt("id"));
        x.setProjectId(rs.getInt("project_id"));
        x.setReviewerId(rs.getInt("reviewer_id"));
        x.setRevieweeId(rs.getInt("reviewee_id"));
        x.setRating(rs.getInt("rating"));
        x.setComment(rs.getString("comment"));
        x.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
        x.setReviewerName(rs.getString("reviewer_name"));
        x.setRevieweeName(rs.getString("reviewee_name"));
        x.setProjectTitle(rs.getString("project_title"));
        return x;
    }

    public int create(Review r) {
        return insert("INSERT INTO reviews (project_id, reviewer_id, reviewee_id, rating, comment) VALUES (?, ?, ?, ?, ?)",
                r.getProjectId(), r.getReviewerId(), r.getRevieweeId(), r.getRating(), r.getComment());
    }

    public List<Review> findByReviewee(int userId) {
        return query(SELECT + "WHERE r.reviewee_id = ? ORDER BY r.created_at DESC", userId);
    }

    public List<Review> findByReviewer(int userId) {
        return query(SELECT + "WHERE r.reviewer_id = ? ORDER BY r.created_at DESC", userId);
    }
}
