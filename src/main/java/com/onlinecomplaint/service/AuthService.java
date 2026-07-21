package com.onlinecomplaint.service;

import com.onlinecomplaint.dto.AuthResponse;
import com.onlinecomplaint.dto.LoginRequest;
import com.onlinecomplaint.dto.RegisterRequest;
import com.onlinecomplaint.entity.Role;
import com.onlinecomplaint.entity.User;
import com.onlinecomplaint.exception.BadRequestException;
import com.onlinecomplaint.repository.UserRepository;
import com.onlinecomplaint.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@Transactional
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new BadRequestException("Email is already registered");
        }

        User user = new User();
        user.setFullName(request.fullName());
        user.setEmail(request.email().toLowerCase());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRoles(resolveRoles(request.roles()));
        user.touchTimestamps();

        User saved = userRepository.save(user);
        String token = jwtService.generateToken(saved);
        return buildResponse(saved, token);
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email().toLowerCase(), request.password())
        );
        User user = userRepository.findByEmail(request.email().toLowerCase())
                .orElseThrow(() -> new BadRequestException("Invalid login credentials"));
        return buildResponse(user, jwtService.generateToken(user));
    }

    private Set<Role> resolveRoles(Set<String> roleNames) {
        Set<Role> roles = new HashSet<>();
        if (roleNames == null || roleNames.isEmpty()) {
            roles.add(Role.USER);
            return roles;
        }
        for (String roleName : roleNames) {
            roles.add(Role.valueOf(roleName.trim().toUpperCase()));
        }
        return roles;
    }

    private AuthResponse buildResponse(User user, String token) {
        String primaryRole = user.getRoles().stream().findFirst().map(Enum::name).orElse(Role.USER.name());
        return new AuthResponse(token, "Bearer", primaryRole, user.getFullName(), user.getEmail());
    }
}
