package com.marvin.user.controller;

import com.marvin.user.dto.UserDTO;
import com.marvin.user.model.AppUser;
import com.marvin.user.repository.UserRepository;
import com.marvin.user.security.JWTUtil;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {
    private final AuthenticationManager authenticationMngr;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTUtil jwtUtil;

    public AuthenticationController(AuthenticationManager authenticationMngr, UserRepository userRepository, PasswordEncoder passwordEncoder, JWTUtil jwtUtil) {
        this.authenticationMngr = authenticationMngr;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<UserDTO> register(@Valid @RequestBody AppUser user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        AppUser u = userRepository.save(user);
        UserDTO userDto = new UserDTO(u.getUsername(), u.getEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(userDto);
    }

    @PostMapping("/login")
    public String login(@Valid @RequestBody AppUser user){
        try {
            authenticationMngr.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
            );
            return jwtUtil.generateToken(user.getUsername());
        } catch (BadCredentialsException e){
            throw new RuntimeException("Invalid Credentials");
        }
    }
}
