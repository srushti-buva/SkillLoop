package com.skillloop.util;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

/** CSRF token stored in the session and sent back by each form. */
public final class CsrfUtil {
    public static final String NAME = "csrfToken";

    private CsrfUtil() {
    }

    public static void ensureToken(HttpServletRequest request) {
        HttpSession session = request.getSession();
        if (session.getAttribute(NAME) == null) {
            session.setAttribute(NAME, TokenUtil.randomToken());
        }
    }

    public static boolean isValid(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        String sent = request.getParameter(NAME);
        return session != null && sent != null && sent.equals(session.getAttribute(NAME));
    }
}
