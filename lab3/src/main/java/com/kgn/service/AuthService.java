package com.kgn.service;

import com.kgn.controller.UsernameAlreadyInUseException;
import com.kgn.dao.OwnerDao;
import com.kgn.dao.RoleRepository;
import com.kgn.dao.UserRepository;
import com.kgn.dto.UserDto;
import com.kgn.entities.User;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.http.parser.Authorization;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@RequiredArgsConstructor
@Service
public class AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final OwnerDao ownerDao;

    /*public void login(UserDto userDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        userDto.getName(),
                        userDto.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
    }*/

    public void registerUser(UserDto userDto) {
        User user = userRepository.findByName(userDto.getName()).orElse(null);

        if (user != null) {
            throw new UsernameAlreadyInUseException();
        }

        user = new User();
        user.setName(userDto.getName());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setRoles(Set.of(roleRepository.findByName("ROLE_USER").orElseThrow()));
        user.setOwner(ownerDao.findById(userDto.getOwnerId()).orElse(null));
        userRepository.save(user);
    }
}
