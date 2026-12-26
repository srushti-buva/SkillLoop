package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.NotificationService;
import com.skillloop.util.PageUtil;

@WebServlet(urlPatterns = {"/notifications"})
public class NotificationServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final NotificationService notifications = new NotificationService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int page = PageUtil.page(request.getParameter("page"));
        request.setAttribute("notifications", notifications.list(userId(request), page));
        request.setAttribute("page", page);
        request.setAttribute("totalPages", PageUtil.totalPages(notifications.count(userId(request))));
        view(request, response, "user/notifications");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        notifications.markAllRead(userId(request));
        success(request, response, "All marked as read.", "/notifications");
    }
}
