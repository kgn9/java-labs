package com.kgn.controller;

import com.kgn.dao.UserRepository;
import com.kgn.dto.PetDto;
import com.kgn.service.PetService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.context.ApplicationContext;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/pet")
public class PetController {
    private final PetService petService;
    private final UserRepository userRepository;

    @GetMapping
    public Page<PetDto> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return petService.findAll(pageable);
    }

    @GetMapping("/{id}")
    public PetDto findById(@PathVariable Long id) {
        return petService.findById(id);
    }

    @GetMapping("/name/{name}")
    public PetDto findByName(@PathVariable String name) {
        return petService.findByName(name);
    }

    @GetMapping("/color/{color}")
    public Page<PetDto> findByColor(
            @PathVariable String color,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return petService.findByColor(color, pageable);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public PetDto add(@RequestBody PetDto petDto) {
        return petService.add(petDto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or @petService.isOwner(#id, authentication.principal.getUsername())")
    public PetDto update(@RequestBody PetDto petDto) {
        return petService.update(petDto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or @petService.isOwner(#id, authentication.principal.getUsername())")
    public void deleteById(@PathVariable Long id) {
        petService.deleteById(id);
    }
}
