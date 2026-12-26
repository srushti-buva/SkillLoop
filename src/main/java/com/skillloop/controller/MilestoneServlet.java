package com.skillloop.controller;

import java.io.IOException;
import com.skillloop.pojo.Milestone;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.MilestoneService;
import com.skillloop.service.ProjectService;

@WebServlet(urlPatterns = {"/projects/milestones"})
public class MilestoneServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final ProjectService projects = new ProjectService();
    private final MilestoneService milestones = new MilestoneService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = number(request, "id");
        request.setAttribute("milestones", milestones.list(id, userId(request)));
        request.setAttribute("project", projects.get(id));
        view(request, response, "project/milestones");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = number(request, "id");
        String action = request.getParameter("action");
        if ("add".equals(action)) {
            Milestone milestone = new Milestone();
            milestone.setProjectId(id);
            milestone.setTitle(request.getParameter("title"));
            milestone.setDescription(request.getParameter("description"));
            milestone.setDueDate(date(request, "dueDate"));
            milestones.add(milestone, userId(request));
        } else if ("delete".equals(action)) {
            milestones.delete(number(request, "milestoneId"), id, userId(request));
        } else {
            milestones.updateStatus(number(request, "milestoneId"), id, userId(request), request.getParameter("status"));
        }
        success(request, response, "Milestones updated.", "/projects/milestones?id=" + id);
    }
}
