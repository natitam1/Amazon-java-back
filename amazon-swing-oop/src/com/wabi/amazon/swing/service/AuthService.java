package com.wabi.amazon.swing.service;

import com.wabi.amazon.swing.auth.Jwt;
import com.wabi.amazon.swing.auth.PasswordHasher;
import com.wabi.amazon.swing.auth.Session;
import com.wabi.amazon.swing.model.Role;
import com.wabi.amazon.swing.model.User;
import com.wabi.amazon.swing.repository.UserRepository;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

public class AuthService {
    private static final long TOKEN_TTL_SECONDS = 3600;

    private final UserRepository users;
    private final Jwt jwt;

    public AuthService(UserRepository users, Jwt jwt) {
        this.users = users;
        this.jwt = jwt;
    }

    public User register(String email, String firstName, String password, Role role) throws AuthException {
        String normalizedEmail = email == null ? "" : email.trim().toLowerCase();
        if (normalizedEmail.isEmpty() || !normalizedEmail.contains("@")) {
            throw new AuthException("a valid email is required");
        }
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new AuthException("first name is required");
        }
        if (password == null || password.length() < 6) {
            throw new AuthException("password must be at least 6 characters");
        }
        if (users.findByEmail(normalizedEmail).isPresent()) {
            throw new AuthException("email already registered");
        }
        User user = new User(null, normalizedEmail, firstName.trim(), PasswordHasher.hash(password), role, Instant.now());
        return users.save(user);
    }

    public Session login(String email, String password) throws AuthException {
        User user = users.findByEmail(email)
                .orElseThrow(() -> new AuthException("invalid email or password"));
        if (!PasswordHasher.verify(password, user.getPasswordHash())) {
            throw new AuthException("invalid email or password");
        }
        return new Session(user, issueToken(user));
    }

    public Map<String, String> authenticate(String token) {
        return jwt.verify(token);
    }

    private String issueToken(User user) {
        long now = System.currentTimeMillis() / 1000L;
        Map<String, Object> claims = new LinkedHashMap<>();
        claims.put("sub", user.getId());
        claims.put("email", user.getEmail());
        claims.put("role", user.getRole().name());
        claims.put("iat", now);
        claims.put("exp", now + TOKEN_TTL_SECONDS);
        return jwt.sign(claims);
    }
}
