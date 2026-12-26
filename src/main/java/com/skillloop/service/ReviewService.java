package com.skillloop.service;

import java.util.List;

import com.skillloop.dao.ReviewDAO;
import com.skillloop.pojo.Review;
import com.skillloop.util.ValidationException;
import com.skillloop.util.ValidationUtil;

/** Reviews and ratings. */
public class ReviewService {
    private final ReviewDAO reviewDAO = new ReviewDAO();
    private final ProjectService projects = new ProjectService();
    private final TeamService team = new TeamService();

    public void add(Review r) {
        if (r.getReviewerId() == r.getRevieweeId()) {
            throw new ValidationException("You cannot review yourself.");
        }
        team.requireMember(r.getProjectId(), r.getReviewerId());
        team.requireMember(r.getProjectId(), r.getRevieweeId());
        if (!"COMPLETED".equals(projects.get(r.getProjectId()).getStatus())) {
            throw new ValidationException("Reviews open when the project is completed.");
        }
        if (r.getRating() < 1 || r.getRating() > 5) {
            throw new ValidationException("Rating must be 1 to 5.");
        }
        boolean done = given(r.getReviewerId()).stream().anyMatch(
                x -> x.getProjectId() == r.getProjectId() && x.getRevieweeId() == r.getRevieweeId());
        if (done) {
            throw new ValidationException("You already reviewed this member.");
        }
        r.setComment(ValidationUtil.required(r.getComment(), "Comment", 500));
        reviewDAO.create(r);
    }

    public List<Review> received(int userId) {
        return reviewDAO.findByReviewee(userId);
    }

    public List<Review> given(int userId) {
        return reviewDAO.findByReviewer(userId);
    }

    public double average(int userId) {
        return received(userId).stream().mapToInt(Review::getRating).average().orElse(0);
    }
}
