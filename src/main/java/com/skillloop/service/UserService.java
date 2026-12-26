package com.skillloop.service;

import com.skillloop.dao.UserDAO;
import com.skillloop.pojo.User;
import com.skillloop.util.ValidationException;
import com.skillloop.util.ValidationUtil;

/** User profile. */
public class UserService {
    private final UserDAO userDAO = new UserDAO();

    public User get(int id) {
        User user = userDAO.findById(id);
        if (user == null) {
            throw new ValidationException("User not found.");
        }
        user.setPasswordHash(null);
        return user;
    }

    public void updateProfile(User user) {
        user.setFullName(ValidationUtil.required(user.getFullName(), "Name", 100));
        user.setHeadline(ValidationUtil.required(user.getHeadline(), "Headline", 150));
        checkUrl(user.getGithubUrl());
        checkUrl(user.getLinkedinUrl());
        userDAO.updateProfile(user);
    }

    private void checkUrl(String url) {
        if (url != null && !url.isBlank() && !url.startsWith("https://")) {
            throw new ValidationException("Links must start with https://");
        }
    }
}
