package com.skillloop.filter;

import java.io.IOException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Set;
import com.skillloop.pojo.User;
import com.skillloop.service.UserService;
import com.skillloop.util.SessionUtil;

public class AuthenticationFilter implements Filter {
    private static final Set<String> PUBLIC = Set.of("", "/", "/home", "/about", "/how-it-works", "/explore-skills",
            "/contact", "/register", "/login", "/forgot-password", "/reset-password", "/error.html");
    private final UserService users = new UserService();

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        String path = request.getRequestURI().substring(request.getContextPath().length());
        if (!PUBLIC.contains(path) && !path.startsWith("/assets/")) {
            User user = SessionUtil.currentUser(request);
            // A blocked account loses access at once.
            if (user != null && "BLOCKED".equals(users.get(user.getId()).getStatus())) {
                SessionUtil.logout(request);
                user = null;
            }
            if (user == null) {
                response.sendRedirect(request.getContextPath() + "/login");
                return;
            }
            response.setHeader("Cache-Control", "no-store");
        }
        chain.doFilter(req, res);
    }
}
