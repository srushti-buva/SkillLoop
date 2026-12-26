package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.SkillRequestService;
import com.skillloop.util.ValidationUtil;

@WebServlet(urlPatterns = {"/requests"})
public class SkillRequestServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final SkillRequestService requests = new SkillRequestService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("requests", requests.list(userId(request)));
        view(request, response, "user/skill-requests");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("send".equals(action)) {
            requests.send(userId(request),
                    ValidationUtil.positiveInt(request.getParameter("receiverId"), "User"),
                    ValidationUtil.positiveInt(request.getParameter("skillId"), "Skill"),
                    request.getParameter("message"));
        } else {
            requests.respond(ValidationUtil.positiveInt(request.getParameter("requestId"), "Request"),
                    userId(request), "accept".equals(action));
        }
        success(request, response, "Request saved.", "/requests");
    }
}
