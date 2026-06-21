package com.wabi.amazon.swing.auth;

import com.wabi.amazon.swing.model.Role;
import com.wabi.amazon.swing.model.User;

public class Session {
    private final User user;
    private final String token;

    public Session(User user, String token) {
        this.user = user;
        this.token = token;
    }

    public User getUser() {
        return user;
    }

    public String getToken() {
        return token;
    }

    public boolean isAdmin() {
        return user.getRole() == Role.ADMIN;
    }
}
