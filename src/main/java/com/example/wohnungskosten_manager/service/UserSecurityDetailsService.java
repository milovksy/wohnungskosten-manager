package com.example.wohnungskosten_manager.service;

import com.example.wohnungskosten_manager.configuration.UserDetailsConfiguration;
import com.example.wohnungskosten_manager.model.User;
import com.example.wohnungskosten_manager.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserSecurityDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public UserSecurityDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        Optional<User> user = userRepository.findUserByLogin(login);
        return user.map(UserDetailsConfiguration::new)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + login));
    }
}
