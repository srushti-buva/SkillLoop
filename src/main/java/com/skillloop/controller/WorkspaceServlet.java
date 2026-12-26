package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.ProjectService;
import com.skillloop.service.WorkspaceService;

@WebServlet(urlPatterns = {"/projects/workspace"})
public class WorkspaceServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final ProjectService projects = new ProjectService();
    private final WorkspaceService workspace = new WorkspaceService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = number(request, "id");
        request.setAttribute("posts", workspace.posts(id, userId(request)));
        request.setAttribute("project", projects.get(id));
        view(request, response, "project/workspace");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = number(request, "id");
        if ("delete".equals(request.getParameter("action"))) {
            workspace.delete(number(request, "postId"), userId(request));
        } else {
            workspace.add(id, userId(request), request.getParameter("content"));
        }
        success(request, response, "Workspace updated.", "/projects/workspace?id=" + id);
    }
}
