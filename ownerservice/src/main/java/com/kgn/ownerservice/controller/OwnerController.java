package com.kgn.ownerservice.controller;

import com.kgn.ownerservice.dto.OwnerDto;
import com.kgn.ownerservice.service.OwnerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.OidcIdToken;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/owner")
@RequiredArgsConstructor
@Slf4j
public class OwnerController {
    private final OwnerService ownerService;

    @GetMapping("/message")
    public ResponseEntity<String> getMessage() {
        ownerService.sendMessage("topic1", "This is a kafka message from the OwnerService");
        return ResponseEntity.ok("This is an owner controller");
    }

    @GetMapping("/token")
    public Jwt getToken() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication instanceof JwtAuthenticationToken) {
            JwtAuthenticationToken jwtToken = (JwtAuthenticationToken) authentication;
            Jwt jwt = jwtToken.getToken();
            return jwt;
        }
        return null;
    }

    @GetMapping("/auth-type")
    public String checkAuthType() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            return "No authentication object found";
        }
        return "Authentication type: " + authentication.getClass().getName();
    }

    @GetMapping("/access-token")
    public OidcIdToken getAccessToken(@AuthenticationPrincipal OidcUser oidcUser) {
        return oidcUser.getIdToken();
    }


    @GetMapping
    public Page<OwnerDto> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return ownerService.findAll(pageable);
    }

    @GetMapping("/{id}")
    public OwnerDto findById(@PathVariable Long id) {
        return ownerService.findById(id);
    }

    @GetMapping("/name/{name}")
    public OwnerDto findByName(@PathVariable String name) {
        return ownerService.findByName(name);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OwnerDto add(@RequestBody OwnerDto ownerDto) {
        ownerDto.setId(UUID.fromString(getToken().getClaim("sub")));
        return ownerService.add(ownerDto);
    }

    @PutMapping("/{id}")
    public OwnerDto update(@RequestBody OwnerDto ownerDto) {
        return ownerService.update(ownerDto);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        ownerService.deleteById(id);
    }
}