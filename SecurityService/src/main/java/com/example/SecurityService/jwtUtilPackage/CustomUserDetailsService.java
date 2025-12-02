package com.example.SecurityService.jwtUtilPackage;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final Map<String, UserDetails> users = new HashMap<>();

    public CustomUserDetailsService() {
        users.put("indra", User.withUsername("indra")
                .password("{noop}password")
                .roles("USER")
                .build());

        users.put("admin", User.withUsername("admin")
                .password("{noop}admin123")
                .roles("ADMIN")
                .build());
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        if (!users.containsKey(username)) {
            throw new UsernameNotFoundException("User not found: " + username);
        }

        return users.get(username);
    }
}
