package com.skillloop.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import com.skillloop.pojo.User;
import com.skillloop.util.SessionUtil;
import com.skillloop.util.ValidationException;
import com.skillloop.util.ValidationUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/** Common forwarding, redirects, messages and error handling. */
public abstract class BaseServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void show(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
    }

    protected void submit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            show(request, response);
        } catch (ValidationException e) {
            flash(request, "flashError", e.getMessage());
            redirect(request, response, SessionUtil.currentUser(request) == null ? "/home" : "/dashboard");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            submit(request, response);
        } catch (ValidationException e) {
            flash(request, "flashError", e.getMessage());
            String query = request.getQueryString();
            redirect(request, response, request.getServletPath() + (query == null ? "" : "?" + query));
        }
    }

    protected void view(HttpServletRequest request, HttpServletResponse response, String page)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            for (String key : new String[] {"flashSuccess", "flashError"}) {
                Object message = session.getAttribute(key);
                if (message != null) {
                    request.setAttribute(key, message);
                    session.removeAttribute(key);
                }
            }
        }
        request.getRequestDispatcher("/WEB-INF/views/" + page + ".jsp").forward(request, response);
    }

    protected void redirect(HttpServletRequest request, HttpServletResponse response, String path)
            throws IOException {
        response.sendRedirect(request.getContextPath() + path);
    }

    protected void success(HttpServletRequest request, HttpServletResponse response, String message, String path)
            throws IOException {
        flash(request, "flashSuccess", message);
        redirect(request, response, path);
    }

    private void flash(HttpServletRequest request, String key, String message) {
        request.getSession().setAttribute(key, message);
    }

    protected User user(HttpServletRequest request) {
        return SessionUtil.currentUser(request);
    }

    protected int userId(HttpServletRequest request) {
        return user(request).getId();
    }

    protected int number(HttpServletRequest request, String name) {
        return ValidationUtil.positiveInt(request.getParameter(name), name);
    }

    /** Returns null for an empty date field. */
    protected LocalDate date(HttpServletRequest request, String name) {
        String value = request.getParameter(name);
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(value);
        } catch (DateTimeParseException e) {
            throw new ValidationException("Enter a valid date.");
        }
    }
}
