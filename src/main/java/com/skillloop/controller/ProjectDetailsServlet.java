package com.skillloop.controller;

import java.io.IOException;
import com.skillloop.pojo.Project;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.ProjectService;
import com.skillloop.service.TeamService;

@WebServlet(urlPatterns = {"/projects/details"})
public class ProjectDetailsServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final ProjectService projects = new ProjectService();
    private final TeamService team = new TeamService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = number(request, "id");
        request.setAttribute("project", projects.get(id));
        request.setAttribute("membership", team.membership(id, userId(request)));
        view(request, response, "project/project-details");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = number(request, "id");
        if ("join".equals(request.getParameter("action"))) {
            team.requestJoin(id, userId(request));
            success(request, response, "Join request sent.", "/projects/details?id=" + id);
            return;
        }
        Project project = new Project();
        project.setId(id);
        project.setOwnerId(userId(request));
        project.setTitle(request.getParameter("title"));
        project.setDescription(request.getParameter("description"));
        project.setCategory(request.getParameter("category"));
        project.setRequiredSkills(request.getParameter("requiredSkills"));
        project.setMaxMembers(number(request, "maxMembers"));
        project.setDeadline(date(request, "deadline"));
        project.setStatus(request.getParameter("status"));
        projects.update(project);
        success(request, response, "Project updated.", "/projects/details?id=" + id);
    }
}
