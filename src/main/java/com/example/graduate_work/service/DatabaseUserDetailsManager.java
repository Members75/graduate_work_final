package com.example.graduate_work.service;

import com.example.graduate_work.constant.SecurityConstants;
import com.example.graduate_work.model.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DatabaseUserDetailsManager implements UserDetailsManager, UserDetailsService {
    private static final String SELECT_USER =
            "SELECT login, password_hash, role FROM users WHERE login = ?";
    private static final String INSERT_USER =
            "INSERT INTO users (login, password_hash, role) VALUES (?, ?, ?)";
    private static final String UPDATE_USER =
            "UPDATE users SET password_hash = ?, role = ? WHERE login = ?";
    private static final String DELETE_USER =
            "DELETE FROM users WHERE login = ?";
    private static final String EXISTS_USER =
            "SELECT COUNT(*) FROM users WHERE login = ?";
    private static final String UPDATE_PASSWORD =
            "UPDATE users SET password_hash = ? WHERE login = ?";

    private final JdbcTemplate jdbcTemplate;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return jdbcTemplate.query(SELECT_USER, (resultSet, rowNum) ->
                        org.springframework.security.core.userdetails.User.withUsername(resultSet.getString("login"))
                                .password(resultSet.getString("password_hash"))
                                .authorities(toAuthority(resultSet.getString("role")))
                                .build(), username)
                .stream()
                .findFirst()
                .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));
    }

    @Override
    public void createUser(UserDetails userDetails) {
        if (userExists(userDetails.getUsername())) {
            throw new IllegalArgumentException("Пользователь уже существует");
        }
        jdbcTemplate.update(
                INSERT_USER,
                userDetails.getUsername(),
                userDetails.getPassword(),
                extractRole(userDetails)
        );
    }

    @Override
    public void updateUser(UserDetails userDetails) {
        if (!userExists(userDetails.getUsername())) {
            throw new UsernameNotFoundException("Пользователь не найден");
        }
        jdbcTemplate.update(
                UPDATE_USER,
                userDetails.getPassword(),
                extractRole(userDetails),
                userDetails.getUsername()
        );
    }

    @Override
    public void deleteUser(String username) {
        if (!userExists(username)) {
            throw new UsernameNotFoundException("Пользователь не найден");
        }
        jdbcTemplate.update(DELETE_USER, username);
    }

    @Override
    public void changePassword(String oldPassword, String newPassword) {
        if (SecurityContextHolder.getContext().getAuthentication() == null) {
            throw new BadCredentialsException("Пользователь не авторизован");
        }
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserDetails user = loadUserByUsername(username);
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new BadCredentialsException("Неверный текущий пароль");
        }
        jdbcTemplate.update(UPDATE_PASSWORD, passwordEncoder.encode(newPassword), username);
    }

    @Override
    public boolean userExists(String username) {
        Integer count = jdbcTemplate.queryForObject(EXISTS_USER, Integer.class, username);
        return count != null && count > 0;
    }

    private String toAuthority(String role) {
        return Role.ADMIN.name().equals(role)
                ? SecurityConstants.ROLE_ADMIN
                : SecurityConstants.ROLE_USER;
    }

    private String extractRole(UserDetails userDetails) {
        return userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(authority -> authority.startsWith("ROLE_"))
                .map(authority -> authority.substring("ROLE_".length()))
                .filter(role -> role.equals(Role.USER.name()) || role.equals(Role.ADMIN.name()))
                .findFirst()
                .orElse(Role.USER.name());
    }
}
