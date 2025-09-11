package com.studynest.demo.security;

import com.studynest.demo.model.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

/**
 * Custom implementation of Spring Security's UserDetails to integrate our User
 * entity with Spring Security.
 */
public class CustomUserDetails implements UserDetails {

    private final User user;

    public CustomUserDetails(User user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Ensure roles are prefixed with "ROLE_" for Spring Security
        return Collections.singleton(
                new SimpleGrantedAuthority("ROLE_" + user.getRole().toUpperCase())
        );
    }

    @Override
    public String getPassword() {
        return user.getPassword();  // from User entity
    }

    @Override
    public String getUsername() {
        return user.getEnrollmentNumber(); // login with enrollment number
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // no expiry logic for now
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // no lock logic for now
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // no credential expiry
    }

    @Override
    public boolean isEnabled() {
        return true; // user is always enabled for now
    }

    public User getUser() {
        return user;
    }
    
    public String getFirstName() {
        return user.getName().split(" ")[0];
    }
}
