package com.example.wohnungskosten_manager.configuration;

import org.springframework.security.core.GrantedAuthority;
import com.example.wohnungskosten_manager.model.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class UserDetailsConfiguration implements UserDetails {

    private final transient User user;

    public UserDetailsConfiguration(User user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getLogin();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}
