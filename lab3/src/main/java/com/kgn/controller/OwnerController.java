package com.kgn.controller;

import com.kgn.dto.OwnerDto;
import com.kgn.entities.Owner;
import com.kgn.service.OwnerService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/api/owner")
@AllArgsConstructor
public class OwnerController {
    private final OwnerService ownerService;
    private final ModelMapper modelMapper;

    private Owner convertToEntity(OwnerDto ownerDto) {
        return modelMapper.map(ownerDto, Owner.class);
    }

    private OwnerDto convertToDto(Owner owner) {
        return modelMapper.map(owner, OwnerDto.class);
    }

    @GetMapping
    public Page<OwnerDto> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy) {
        Page<Owner> owners = ownerService.findAll(page, size, sortBy);
        ArrayList<OwnerDto> ownersDto = new ArrayList<OwnerDto>();

        for (Owner owner : owners) {
            ownersDto.add(convertToDto(owner));
        }

        return new PageImpl<>(ownersDto, owners.getPageable(), owners.getTotalElements());
    }

    @GetMapping("/{id}")
    public OwnerDto findById(@PathVariable Long id) {
        Owner owner = ownerService.findById(id);
        return convertToDto(owner);
    }

    @GetMapping("/name/{name}")
    public OwnerDto findByName(@PathVariable String name) {
        Owner owner = ownerService.findByName(name);
        return convertToDto(owner);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OwnerDto add(@RequestBody OwnerDto ownerDto) {
        return convertToDto(ownerService.add(convertToEntity(ownerDto)));
    }

    @PutMapping
    public OwnerDto update(@RequestBody OwnerDto ownerDto) {
        return convertToDto(ownerService.update(convertToEntity(ownerDto)));
    }
}
