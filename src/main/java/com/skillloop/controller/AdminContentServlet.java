package com.skillloop.controller;

import java.io.IOException;
import com.skillloop.pojo.Skill;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.AdminService;
import com.skillloop.service.ProjectService;
import com.skillloop.service.SkillService;
import com.skillloop.util.PageUtil;

@WebServlet(urlPatterns = {"/admin/content"})
public class AdminContentServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final AdminService admin = new AdminService();
    private final SkillService skills = new SkillService();
    private final ProjectService projects = new ProjectService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int page = PageUtil.page(request.getParameter("page"));
        request.setAttribute("skills", skills.all());
        request.setAttribute("projects", projects.search("", "", page));
        request.setAttribute("page", page);
        request.setAttribute("totalPages", PageUtil.totalPages(projects.count("", "")));
        view(request, response, "admin/manage-content");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("deleteSkill".equals(action)) {
            skills.delete(number(request, "skillId"));
        } else if ("deleteProject".equals(action)) {
            admin.deleteProject(number(request, "projectId"));
        } else {
            Skill skill = new Skill();
            String id = request.getParameter("skillId");
            skill.setId(id == null || id.isBlank() ? 0 : number(request, "skillId"));
            skill.setName(request.getParameter("name"));
            skill.setCategory(request.getParameter("category"));
            skill.setDescription(request.getParameter("description"));
            skills.save(skill);
        }
        success(request, response, "Content updated.", "/admin/content");
    }
}
