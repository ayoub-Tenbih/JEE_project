package com.example.forum.model;

public enum UserRole {
    STUDENT,
    ADMIN;

    /** For EL access: ${user.role.name} */
    public String getName() {
        return name();
    }
}
