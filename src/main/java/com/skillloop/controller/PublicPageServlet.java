package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"", "/home", "/about", "/how-it-works"})
public class PublicPageServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        String page = "/about".equals(path) ? "about" : "/how-it-works".equals(path) ? "how-it-works" : "home";
        view(request, response, "public/" + page);
    }
}
