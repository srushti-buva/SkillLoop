package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.UserService;
import com.skillloop.pojo.User;

@WebServlet(urlPatterns = {"/profile/setup"})
public class ProfileSetupServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final UserService users = new UserService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("profile", users.get(userId(request)));
        view(request, response, "auth/profile-setup");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User profile = users.get(userId(request));
        profile.setFullName(request.getParameter("fullName"));
        profile.setHeadline(request.getParameter("headline"));
        profile.setBio(request.getParameter("bio"));
        profile.setLocation(request.getParameter("location"));
        profile.setGithubUrl(request.getParameter("githubUrl"));
        profile.setLinkedinUrl(request.getParameter("linkedinUrl"));
        users.updateProfile(profile);
        user(request).setFullName(profile.getFullName());
        success(request, response, "Profile saved.", "/dashboard");
    }
}
