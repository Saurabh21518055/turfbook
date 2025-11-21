package com.turfbook.config;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collections;

public class JwtAuthentication extends AbstractAuthenticationToken {

    private final String username;

    // Constructor to set the username and authorities
    public JwtAuthentication(String username) {
        super(Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER")));  // Granting a role to the user
        this.username = username;
        setAuthenticated(true);  // Mark the user as authenticated
    }

    // Get the username (email in this case)
    @Override
    public Object getCredentials() {
        return null;  // Since we're using stateless authentication, there's no credentials object.
    }

    // Get the username (email in this case)
    @Override
    public Object getPrincipal() {
        return username;
    }
}
