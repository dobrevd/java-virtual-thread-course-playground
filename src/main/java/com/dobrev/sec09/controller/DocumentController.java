package com.dobrev.sec09.controller;

import com.dobrev.sec09.security.SecurityContext;
import com.dobrev.sec09.security.UserRole;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.function.Supplier;

@Slf4j
@RequiredArgsConstructor
public class DocumentController {

    private final Supplier<SecurityContext> securityContextSupplier;

    public void read() {
       validateUserRole(UserRole.VIEWER);
       log.info("Reading...");
    }

    public void edit() {
        validateUserRole(UserRole.EDITOR);
        log.info("Editing...");
    }

    public void delete() {
        validateUserRole(UserRole.ADMIN);
        log.info("Deleting...");
    }

    private void validateUserRole(UserRole requiredRole) {
        var securityContext = securityContextSupplier.get();
        if (!securityContext.hasPermission(requiredRole)) {
            log.error("User {} does not have permission {} to perform this operation", securityContext.userId(), requiredRole);
            throw new SecurityException("Unauthorized access. Required role: " + requiredRole);
        }
    }
}
