package com.skillloop.controller;

import java.io.IOException;
import com.skillloop.pojo.Project;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.ProjectService;

@WebServlet(urlPatterns = {"/projects/create"})
public class CreateProjectServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final ProjectService projects = new ProjectService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        view(request, response, "project/create-project");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Project project = new Project();
        project.setOwnerId(userId(request));
        project.setTitle(request.getParameter("title"));
        project.setDescription(request.getParameter("description"));
        project.setCategory(request.getParameter("category"));
        project.setRequiredSkills(request.getParameter("requiredSkills"));
        project.setMaxMembers(number(request, "maxMembers"));
        project.setDeadline(date(request, "deadline"));
        int id = projects.create(project);
        success(request, response, "Project created.", "/projects/details?id=" + id);
    }
}
