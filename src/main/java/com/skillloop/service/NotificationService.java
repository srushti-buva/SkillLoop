package com.skillloop.service;

import java.util.List;

import com.skillloop.dao.NotificationDAO;
import com.skillloop.pojo.Notification;
import com.skillloop.util.PageUtil;

/** In-app notifications. */
public class NotificationService {
    private final NotificationDAO notificationDAO = new NotificationDAO();

    public void notify(int userId, String title, String message, String link) {
        notificationDAO.create(userId, title, message, link);
    }

    public List<Notification> list(int userId, int page) {
        return notificationDAO.findByUser(userId, PageUtil.PAGE_SIZE, PageUtil.offset(page));
    }

    public int count(int userId) {
        return notificationDAO.countByUser(userId);
    }

    public int unread(int userId) {
        return notificationDAO.countUnread(userId);
    }

    public void markAllRead(int userId) {
        notificationDAO.markAllRead(userId);
    }
}
