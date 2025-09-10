package com.kgn.controller;

import com.kgn.dao.RoleRepository;
import com.kgn.dao.UserRepository;
import com.kgn.dto.UserDto;
import com.kgn.entities.User;
import com.kgn.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public void registerUser(@RequestBody UserDto userDto) {
        authService.registerUser(userDto);
    }

    /*@PostMapping("/login")
    public void login(@RequestBody UserDto userDto) {
        authService.login(userDto);
    }*/
}
