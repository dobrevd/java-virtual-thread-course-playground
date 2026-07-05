package com.dobrev.sec09.security.threadlocal;

import com.dobrev.sec09.security.SecurityContext;
import com.dobrev.sec09.security.UserRole;

import java.util.Map;

public class AuthenticationService {

    public static final String VALID_PASSWORD = "password";
    public static final Map<Integer, UserRole> USER_ROLES = Map.of(
            1, UserRole.ADMIN,
            2, UserRole.EDITOR,
            3, UserRole.VIEWER,
            4, UserRole.ADMIN
    );

    public static void loginAndExecute(Integer userId, String password, Runnable runnable) {
        if (!VALID_PASSWORD.equals(password)) {
            throw new SecurityException("Incorrect password for user: " + userId);
        }
        try {
            var securityContext = new SecurityContext(userId, USER_ROLES.getOrDefault(userId, UserRole.ANONYMOUS));
            SecurityContextHolder.setContext(securityContext);
            runnable.run();
        } finally {
            SecurityContextHolder.clearContext();
        }
    }

}
