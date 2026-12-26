package com.skillloop.controller;

import java.io.IOException;
import com.skillloop.util.FileUploadUtil;
import com.skillloop.pojo.Submission;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.ProjectService;
import com.skillloop.service.SubmissionService;

@MultipartConfig(maxFileSize = 10 * 1024 * 1024, maxRequestSize = 11 * 1024 * 1024)
@WebServlet(urlPatterns = {"/projects/submission"})
public class SubmissionServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final ProjectService projects = new ProjectService();
    private final SubmissionService submissions = new SubmissionService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = number(request, "id");
        request.setAttribute("submissions", submissions.list(id, userId(request)));
        request.setAttribute("project", projects.get(id));
        view(request, response, "project/submission");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = number(request, "id");
        String action = request.getParameter("action");
        if ("submit".equals(action)) {
            Submission submission = new Submission();
            submission.setProjectId(id);
            submission.setSubmittedBy(userId(request));
            submission.setRepoUrl(request.getParameter("repoUrl"));
            submission.setNotes(request.getParameter("notes"));
            submission.setFilePath(FileUploadUtil.saveZip(request.getPart("file")));
            submissions.submit(submission);
        } else {
            submissions.review(number(request, "submissionId"), userId(request), "approve".equals(action));
        }
        success(request, response, "Submission saved.", "/projects/submission?id=" + id);
    }
}
