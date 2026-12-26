package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.SkillCreditService;
import com.skillloop.util.PageUtil;

@WebServlet(urlPatterns = {"/credits"})
public class CreditHistoryServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final SkillCreditService credits = new SkillCreditService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int page = PageUtil.page(request.getParameter("page"));
        request.setAttribute("balance", credits.balance(userId(request)));
        request.setAttribute("history", credits.history(userId(request), page));
        request.setAttribute("page", page);
        request.setAttribute("totalPages", PageUtil.totalPages(credits.count(userId(request))));
        view(request, response, "portfolio/credit-history");
    }
}
