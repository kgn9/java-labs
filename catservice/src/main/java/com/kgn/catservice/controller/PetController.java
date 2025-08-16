package com.kgn.catservice.controller;

import com.kgn.catservice.dto.PetDto;
import com.kgn.catservice.service.PetService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/pet")
@RequiredArgsConstructor
public class PetController {
    private final PetService petService;

    @GetMapping("/message")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<String> getMessage() {
        petService.sendMessage("topic1", "This is a kafka message from the PetService");
        return ResponseEntity.ok("This is a pet controller");
    }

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
    public PetDto add(@RequestBody PetDto petDto) {
        petDto.setOwnerId(UUID.fromString(petService.getToken().getClaim("sub")));
        return petService.add(petDto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('admin') or @petService.isOwner(petDto)")
    public PetDto update(@RequestBody PetDto petDto) {
        return petService.update(petDto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('admin') or @petService.isOwner(this.findById(#id))")
    public void deleteById(@PathVariable Long id) {
        petService.deleteById(id);
    }
}
