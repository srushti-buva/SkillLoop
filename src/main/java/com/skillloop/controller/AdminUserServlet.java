package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.AdminService;
import com.skillloop.util.PageUtil;

@WebServlet(urlPatterns = {"/admin/users"})
public class AdminUserServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final AdminService admin = new AdminService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        int page = PageUtil.page(request.getParameter("page"));
        request.setAttribute("users", admin.users(keyword, page));
        request.setAttribute("page", page);
        request.setAttribute("totalPages", PageUtil.totalPages(admin.countUsers(keyword)));
        view(request, response, "admin/manage-users");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        admin.setBlocked(number(request, "userId"), "block".equals(request.getParameter("action")));
        success(request, response, "User updated.", "/admin/users");
    }
}
