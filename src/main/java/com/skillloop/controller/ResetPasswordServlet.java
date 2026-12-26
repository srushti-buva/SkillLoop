package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.AuthService;

@WebServlet(urlPatterns = {"/reset-password"})
public class ResetPasswordServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final AuthService auth = new AuthService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("token", request.getParameter("token"));
        view(request, response, "auth/reset-password");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String password = request.getParameter("password");
        if (password == null || !password.equals(request.getParameter("confirmPassword"))) {
            throw new com.skillloop.util.ValidationException("Passwords do not match.");
        }
        auth.resetPassword(request.getParameter("token"), password);
        success(request, response, "Password changed. Please log in.", "/login");
    }
}
