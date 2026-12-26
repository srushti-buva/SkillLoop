package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.SkillService;
import com.skillloop.util.PageUtil;

@WebServlet(urlPatterns = {"/explore-skills"})
public class ExploreSkillsServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final SkillService skills = new SkillService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        String category = request.getParameter("category");
        int page = PageUtil.page(request.getParameter("page"));
        request.setAttribute("skills", skills.search(keyword, category, page));
        request.setAttribute("allSkills", skills.all());
        request.setAttribute("page", page);
        request.setAttribute("totalPages", PageUtil.totalPages(skills.count(keyword, category)));
        view(request, response, "public/explore-skills");
    }
}
