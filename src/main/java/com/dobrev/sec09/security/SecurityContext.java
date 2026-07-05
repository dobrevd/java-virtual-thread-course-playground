package com.dobrev.sec09.security;

public record SecurityContext(Integer userId,
                              UserRole role) {

    public boolean hasPermission(UserRole requiredRole) {
        return role.ordinal() <= requiredRole.ordinal();
    }
}
