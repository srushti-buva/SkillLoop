package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.ProjectService;
import com.skillloop.util.PageUtil;

@WebServlet(urlPatterns = {"/projects"})
public class ExploreProjectsServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final ProjectService projects = new ProjectService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        String status = request.getParameter("status");
        int page = PageUtil.page(request.getParameter("page"));
        request.setAttribute("projects", projects.search(keyword, status, page));
        request.setAttribute("page", page);
        request.setAttribute("totalPages", PageUtil.totalPages(projects.count(keyword, status)));
        view(request, response, "project/explore-projects");
    }
}
