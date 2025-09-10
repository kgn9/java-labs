package com.kgn.controller;

import com.kgn.dto.OwnerDto;
import com.kgn.service.OwnerService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/owner")
@AllArgsConstructor
public class OwnerController {
    private final OwnerService ownerService;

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
        return ownerService.add(ownerDto);
    }

    @PutMapping("/add-pet")
    public void addPetToOwner(
            @RequestParam Long ownerId,
            @RequestParam Long petId) {
        ownerService.addPetToOwner(ownerId, petId);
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
