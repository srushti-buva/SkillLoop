package com.skillloop.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.skillloop.service.ContactService;
import com.skillloop.pojo.ContactMessage;

@WebServlet(urlPatterns = {"/contact"})
public class ContactServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final ContactService contacts = new ContactService();
    @Override
    protected void show(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        view(request, response, "public/contact");
    }
    @Override
    protected void submit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ContactMessage message = new ContactMessage();
        message.setName(request.getParameter("name"));
        message.setEmail(request.getParameter("email"));
        message.setSubject(request.getParameter("subject"));
        message.setMessage(request.getParameter("message"));
        contacts.submit(message);
        success(request, response, "Message sent.", "/contact");
    }
}
