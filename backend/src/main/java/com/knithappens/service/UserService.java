package com.knithappens.service;

import com.knithappens.exception.EmailAlreadyUsedException;
import com.knithappens.exception.UsernameAlreadyUsedException;
import com.knithappens.model.User;
import com.knithappens.repository.UserRepository;
import java.util.Locale;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Business rules for accounts (UC1). Format checks happen earlier, in RegisterRequest. */
@Service
public class UserService {

    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository users, PasswordEncoder passwordEncoder) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User register(String email, String username, String rawPassword) {
        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
        String cleanUsername = username.trim();
        if (users.existsByEmail(normalizedEmail)) {
            throw new EmailAlreadyUsedException();
        }
        if (users.existsByUsername(cleanUsername)) {
            throw new UsernameAlreadyUsedException();
        }
        return users.save(new User(cleanUsername, normalizedEmail, passwordEncoder.encode(rawPassword)));
    }
}
