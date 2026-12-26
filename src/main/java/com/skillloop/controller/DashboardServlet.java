package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.DashboardService;
import com.skillloop.service.ProjectService;

@WebServlet(urlPatterns = {"/dashboard"})
public class DashboardServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final DashboardService dashboard = new DashboardService();
    private final ProjectService projects = new ProjectService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("stats", dashboard.stats(userId(request)));
        request.setAttribute("projects", projects.mine(userId(request)));
        view(request, response, "user/dashboard");
    }
}
