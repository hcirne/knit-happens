package com.knithappens.security;

import com.knithappens.repository.UserRepository;
import java.util.Locale;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/** Loads a user by email for the login. Spring hides "unknown email" behind "bad credentials". */
@Service
public class KnitUserDetailsService implements UserDetailsService {

    private final UserRepository users;

    public KnitUserDetailsService(UserRepository users) {
        this.users = users;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return users.findByEmail(email.trim().toLowerCase(Locale.ROOT))
                .map(KnitUserDetails::new)
                .orElseThrow(() -> new UsernameNotFoundException("No account for this email."));
    }
}
