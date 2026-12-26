package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.ContactService;
import com.skillloop.service.DashboardService;

@WebServlet(urlPatterns = {"/admin/dashboard"})
public class AdminDashboardServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final DashboardService dashboard = new DashboardService();
    private final ContactService contacts = new ContactService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("stats", dashboard.stats(userId(request)));
        request.setAttribute("messages", contacts.recent());
        view(request, response, "admin/admin-dashboard");
    }
}
