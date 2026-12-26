package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.ProjectService;
import com.skillloop.service.TeamService;

@WebServlet(urlPatterns = {"/projects/team"})
public class TeamServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final ProjectService projects = new ProjectService();
    private final TeamService team = new TeamService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = number(request, "id");
        team.requireMember(id, userId(request));
        request.setAttribute("project", projects.get(id));
        request.setAttribute("members", team.members(id));
        view(request, response, "project/team-members");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = number(request, "id");
        String action = request.getParameter("action");
        if ("remove".equals(action)) {
            team.remove(id, userId(request), number(request, "memberId"));
        } else {
            team.decide(id, userId(request), number(request, "memberId"), "approve".equals(action));
        }
        success(request, response, "Team updated.", "/projects/team?id=" + id);
    }
}
