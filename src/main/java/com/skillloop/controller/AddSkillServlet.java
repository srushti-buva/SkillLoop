package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.SkillService;
import com.skillloop.util.ValidationUtil;

@WebServlet(urlPatterns = {"/skills/add"})
public class AddSkillServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final SkillService skills = new SkillService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("allSkills", skills.all());
        view(request, response, "user/add-skill");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        skills.addToUser(userId(request), ValidationUtil.positiveInt(request.getParameter("skillId"), "Skill"),
                request.getParameter("skillType"), request.getParameter("proficiency"));
        success(request, response, "Skill added.", "/skills");
    }
}
