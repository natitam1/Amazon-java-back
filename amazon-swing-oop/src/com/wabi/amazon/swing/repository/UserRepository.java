package com.wabi.amazon.swing.repository;

import com.wabi.amazon.swing.model.User;
import java.util.Optional;

public class UserRepository extends InMemoryRepository<User> {
    @Override
    protected String prefix() {
        return "usr";
    }

    public Optional<User> findByEmail(String email) {
        if (email == null) {
            return Optional.empty();
        }
        String normalized = email.trim().toLowerCase();
        return snapshot().stream()
                .filter(user -> user.getEmail() != null && user.getEmail().toLowerCase().equals(normalized))
                .findFirst();
    }
}
