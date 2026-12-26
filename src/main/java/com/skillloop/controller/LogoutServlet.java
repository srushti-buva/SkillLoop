package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.util.SessionUtil;

@WebServlet(urlPatterns = {"/logout"})
public class LogoutServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        SessionUtil.logout(request);
        success(request, response, "You are logged out.", "/login");
    }
}
