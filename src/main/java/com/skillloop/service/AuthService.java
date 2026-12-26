package com.skillloop.service;

import com.skillloop.dao.PasswordResetTokenDAO;
import com.skillloop.dao.SkillCreditDAO;
import com.skillloop.dao.UserDAO;
import com.skillloop.pojo.PasswordResetToken;
import com.skillloop.pojo.User;
import com.skillloop.util.PasswordUtil;
import com.skillloop.util.TokenUtil;
import com.skillloop.util.Transaction;
import com.skillloop.util.ValidationException;
import com.skillloop.util.ValidationUtil;

/** Registration, login and password reset. */
public class AuthService {
    private static final int WELCOME_CREDITS = 50;
    private final UserDAO userDAO = new UserDAO();
    private final SkillCreditDAO creditDAO = new SkillCreditDAO();
    private final PasswordResetTokenDAO tokenDAO = new PasswordResetTokenDAO();

    public User register(String name, String email, String password) {
        User user = new User();
        user.setFullName(ValidationUtil.required(name, "Name", 100));
        user.setEmail(ValidationUtil.email(email));
        user.setPasswordHash(PasswordUtil.hash(ValidationUtil.password(password)));
        if (userDAO.findByEmail(user.getEmail()) != null) {
            throw new ValidationException("This email is already registered.");
        }
        int id = userDAO.create(user);
        Transaction.run(con -> creditDAO.add(con, id, WELCOME_CREDITS, "EARN", "Welcome bonus"));
        return userDAO.findById(id);
    }

    public User login(String email, String password) {
        User user = userDAO.findByEmail(ValidationUtil.email(email));
        if (user == null || !PasswordUtil.matches(password, user.getPasswordHash())) {
            throw new ValidationException("Invalid email or password.");
        }
        if ("BLOCKED".equals(user.getStatus())) {
            throw new ValidationException("Your account is blocked. Contact the admin.");
        }
        return user;
    }

    /** Returns the raw token, or null if the email is unknown. Never show it in the browser. */
    public String createResetToken(String email) {
        User user = userDAO.findByEmail(ValidationUtil.email(email));
        if (user == null) {
            return null;
        }
        String token = TokenUtil.randomToken();
        tokenDAO.create(user.getId(), TokenUtil.sha256(token));
        return token;
    }

    public void resetPassword(String token, String newPassword) {
        String password = ValidationUtil.password(newPassword);
        PasswordResetToken found = token == null ? null : tokenDAO.findValid(TokenUtil.sha256(token));
        if (found == null || !tokenDAO.markUsed(found.getId())) {
            throw new ValidationException("This reset link is invalid or expired.");
        }
        userDAO.updatePassword(found.getUserId(), PasswordUtil.hash(password));
    }
}
