package com.skillloop.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import com.skillloop.util.DBConnection;
import com.skillloop.pojo.Submission;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.SubmissionService;

@WebServlet(urlPatterns = {"/projects/download"})
public class FileDownloadServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final SubmissionService submissions = new SubmissionService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Submission submission = submissions.get(number(request, "id"), userId(request));
        if (submission.getFilePath() == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        Path file = Path.of(DBConnection.getProperty("upload.dir"), submission.getFilePath());
        if (!Files.exists(file)) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        response.setContentType("application/zip");
        response.setHeader("Content-Disposition", "attachment; filename=\"submission-" + submission.getId() + ".zip\"");
        Files.copy(file, response.getOutputStream());
    }
}
