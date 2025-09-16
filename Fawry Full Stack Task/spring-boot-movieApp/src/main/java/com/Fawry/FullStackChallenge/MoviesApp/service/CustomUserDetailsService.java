package com.Fawry.FullStackChallenge.MoviesApp.service;

import com.Fawry.FullStackChallenge.MoviesApp.entity.Users;
import com.Fawry.FullStackChallenge.MoviesApp.service.UsersService;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsersService usersService;

    public CustomUserDetailsService(UsersService usersService) {
        this.usersService = usersService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users u = usersService.findByUsername(username);
        if (u == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }

        // plain-text password + role
        String role = u.getRole().toUpperCase(); // ADMIN أو USER
        GrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + role);

        return User.builder()
                .username(u.getUsername())
                .password("{noop}" + u.getPassword())
                .authorities(List.of(authority))
                .build();
    }
}
