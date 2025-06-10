package com.kgn.service;

import com.kgn.controller.PetNotFoundException;
import com.kgn.dao.PetDao;
import com.kgn.dto.PetDto;
import com.kgn.entities.Pet;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class PetService {
    private final PetDao petDao;
    private final ModelMapper modelMapper;

    private Pet convertToEntity(PetDto petDto) {
        return modelMapper.map(petDto, Pet.class);
    }

    private PetDto convertToDto(Pet pet) {
        return modelMapper.map(pet, PetDto.class);
    }

    public Page<PetDto> findAll(Pageable pageable) {
        Page<Pet> pets = petDao.findAll(pageable);
        ArrayList<PetDto> petsDto = new ArrayList<PetDto>();

        for (Pet pet : pets) {
            petsDto.add(convertToDto(pet));
        }

        return new PageImpl<>(petsDto, pets.getPageable(), pets.getTotalElements());
    }

    public PetDto findById(Long id) {
        Pet pet = petDao.findById(id).orElseThrow(PetNotFoundException::new);
        return convertToDto(pet);
    }

    public PetDto findByName(String name) {
        Pet pet = petDao.findByName(name).orElseThrow(PetNotFoundException::new);
        return convertToDto(pet);
    }

    public Page<PetDto> findByColor(String color, Pageable pageable) {
        Page<Pet> pets = petDao.findByColor(color, pageable);
        ArrayList<PetDto> petsDto = new ArrayList<PetDto>();

        for (Pet pet : pets) {
            petsDto.add(convertToDto(pet));
        }

        return new PageImpl<>(petsDto, pets.getPageable(), pets.getTotalElements());
    }

    public PetDto add(PetDto petDto) {
        Pet pet = petDao.save(convertToEntity(petDto));
        return convertToDto(pet);
    }

    public PetDto update(PetDto petDto) {
        Pet pet = petDao.save(convertToEntity(petDto));
        return convertToDto(pet);
    }

    public void deleteById(Long id) {
        petDao.deleteById(id);
    }
}
