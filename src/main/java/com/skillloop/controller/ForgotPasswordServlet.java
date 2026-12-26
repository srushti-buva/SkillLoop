package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.AuthService;

@WebServlet(urlPatterns = {"/forgot-password"})
public class ForgotPasswordServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final AuthService auth = new AuthService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        view(request, response, "auth/forgot-password");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String token = auth.createResetToken(request.getParameter("email"));
        if (token != null) {
            // No email server: the link appears in the Eclipse console.
            log("Password reset link: " + request.getContextPath() + "/reset-password?token=" + token);
        }
        success(request, response, "If the email exists, a reset link was created.", "/forgot-password");
    }
}
