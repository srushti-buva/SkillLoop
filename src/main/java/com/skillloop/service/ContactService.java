package com.skillloop.service;

import java.util.List;

import com.skillloop.dao.ContactMessageDAO;
import com.skillloop.pojo.ContactMessage;
import com.skillloop.util.ValidationUtil;

/** Contact form. */
public class ContactService {
    private final ContactMessageDAO messageDAO = new ContactMessageDAO();

    public void submit(ContactMessage m) {
        m.setName(ValidationUtil.required(m.getName(), "Name", 100));
        m.setEmail(ValidationUtil.email(m.getEmail()));
        m.setSubject(ValidationUtil.required(m.getSubject(), "Subject", 150));
        m.setMessage(ValidationUtil.required(m.getMessage(), "Message", 2000));
        messageDAO.create(m);
    }

    public List<ContactMessage> recent() {
        return messageDAO.findRecent(20);
    }
}
