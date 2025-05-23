package com.kgn.controller;

import com.kgn.dto.OwnerDto;
import com.kgn.dto.PetDto;
import com.kgn.entities.Owner;
import com.kgn.entities.Pet;
import com.kgn.service.PetService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/pet")
public class PetController {
    private final PetService petService;
    private final ModelMapper modelMapper;

    private Pet convertToEntity(PetDto petDto) {
        return modelMapper.map(petDto, Pet.class);
    }

    private PetDto convertToDto(Pet pet) {
        return modelMapper.map(pet, PetDto.class);
    }

    @GetMapping
    public Page<PetDto> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy) {
        Page<Pet> pets = petService.findAll(page, size, sortBy);
        ArrayList<PetDto> petsDto = new ArrayList<PetDto>();

        for (Pet pet : pets) {
            petsDto.add(convertToDto(pet));
        }

        return new PageImpl<>(petsDto, pets.getPageable(), pets.getTotalElements());
    }

    @GetMapping("/{id}")
    public PetDto findById(@PathVariable Long id) {
        Pet pet = petService.findById(id);
        return convertToDto(pet);
    }

    @GetMapping("/name/{name}")
    public PetDto findByName(@PathVariable String name) {
        Pet pet = petService.findByName(name);
        return convertToDto(pet);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PetDto add(@RequestBody PetDto petDto) {
        return convertToDto(petService.add(convertToEntity(petDto)));
    }

    @PutMapping
    public PetDto update(@RequestBody PetDto petDto) {
        return convertToDto(petService.update(convertToEntity(petDto)));
    }
}
