package com.dobrev.sec09.security.scopedvalue;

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

            var securityContext = new SecurityContext(userId, USER_ROLES.getOrDefault(userId, UserRole.ANONYMOUS));
           ScopedValue.where(SecurityContextHolder.getScopedValue(), securityContext)
                   .run(runnable);

    }

    public static void runAsAdmin(Runnable runnable) {
        var securityContext = SecurityContextHolder.getScopedValue()
                .orElseThrow(() -> new SecurityException("User must login"));

        var elevatedContext= new SecurityContext(securityContext.userId(), UserRole.ADMIN);

        ScopedValue.where(SecurityContextHolder.getScopedValue(), elevatedContext)
                .run(runnable);


    }

}
