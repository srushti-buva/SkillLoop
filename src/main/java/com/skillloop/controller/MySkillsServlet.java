package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.SkillService;
import com.skillloop.util.ValidationUtil;

@WebServlet(urlPatterns = {"/skills"})
public class MySkillsServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final SkillService skills = new SkillService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("mySkills", skills.mySkills(userId(request)));
        view(request, response, "user/my-skills");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = ValidationUtil.positiveInt(request.getParameter("id"), "Skill");
        if ("delete".equals(request.getParameter("action"))) {
            skills.removeFromUser(id, userId(request));
        } else {
            skills.updateLevel(id, userId(request), request.getParameter("proficiency"));
        }
        success(request, response, "Skills updated.", "/skills");
    }
}
