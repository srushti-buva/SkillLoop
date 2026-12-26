package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.PortfolioService;

@WebServlet(urlPatterns = {"/portfolio"})
public class PortfolioServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final PortfolioService portfolios = new PortfolioService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        portfolios.portfolio(userId(request)).forEach(request::setAttribute);
        view(request, response, "portfolio/my-portfolio");
    }
}
