package com.skillloop.util;

import org.mindrot.jbcrypt.BCrypt;

/** BCrypt password hashing. */
public final class PasswordUtil {
    private PasswordUtil() {
    }

    public static String hash(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt(10));
    }

    public static boolean matches(String password, String hash) {
        return password != null && hash != null && BCrypt.checkpw(password, hash);
    }
}
