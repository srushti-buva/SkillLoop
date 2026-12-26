package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.RecommendationService;

@WebServlet(urlPatterns = {"/recommendations"})
public class RecommendationServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final RecommendationService recommendations = new RecommendationService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("matches", recommendations.forUser(userId(request)));
        view(request, response, "user/recommendations");
    }
}
