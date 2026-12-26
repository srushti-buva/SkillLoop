package com.skillloop.controller;

import java.io.IOException;
import com.skillloop.pojo.Review;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.ProjectService;
import com.skillloop.service.ReviewService;
import com.skillloop.service.TeamService;

@WebServlet(urlPatterns = {"/reviews"})
public class ReviewServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final ReviewService reviews = new ReviewService();
    private final ProjectService projects = new ProjectService();
    private final TeamService team = new TeamService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = userId(request);
        request.setAttribute("received", reviews.received(id));
        request.setAttribute("given", reviews.given(id));
        request.setAttribute("averageRating", reviews.average(id));
        request.setAttribute("projects", projects.mine(id));
        if (request.getParameter("projectId") != null) {
            int projectId = number(request, "projectId");
            team.requireMember(projectId, id);
            request.setAttribute("members", team.members(projectId));
        }
        view(request, response, "portfolio/reviews");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Review review = new Review();
        review.setProjectId(number(request, "projectId"));
        review.setReviewerId(userId(request));
        review.setRevieweeId(number(request, "revieweeId"));
        review.setRating(number(request, "rating"));
        review.setComment(request.getParameter("comment"));
        reviews.add(review);
        success(request, response, "Review added.", "/reviews");
    }
}
