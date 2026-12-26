package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.AuthService;
import com.skillloop.pojo.User;
import com.skillloop.util.SessionUtil;

@WebServlet(urlPatterns = {"/login"})
public class LoginServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final AuthService auth = new AuthService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        view(request, response, "auth/login");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User found = auth.login(request.getParameter("email"), request.getParameter("password"));
        SessionUtil.login(request, found);
        redirect(request, response, "ADMIN".equals(found.getRole()) ? "/admin/dashboard" : "/dashboard");
    }
}
