package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.AuthService;
import com.skillloop.pojo.User;
import com.skillloop.util.SessionUtil;

@WebServlet(urlPatterns = {"/register"})
public class RegisterServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final AuthService auth = new AuthService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        view(request, response, "auth/register");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String password = request.getParameter("password");
        if (password == null || !password.equals(request.getParameter("confirmPassword"))) {
            throw new com.skillloop.util.ValidationException("Passwords do not match.");
        }
        User created = auth.register(request.getParameter("fullName"), request.getParameter("email"), password);
        SessionUtil.login(request, created);
        success(request, response, "Welcome to SkillLoop!", "/profile/setup");
    }
}
