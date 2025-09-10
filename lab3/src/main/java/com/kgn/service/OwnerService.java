package com.kgn.service;

import com.kgn.controller.OwnerNotFoundException;
import com.kgn.dao.OwnerDao;
import com.kgn.dao.PetDao;
import com.kgn.dto.OwnerDto;
import com.kgn.entities.Owner;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Set;

@Service
@AllArgsConstructor
public class OwnerService {
    private final OwnerDao ownerDao;
    private final PetDao petDao;
    private final ModelMapper modelMapper;

    private Owner convertToEntity(OwnerDto ownerDto) {
        return modelMapper.map(ownerDto, Owner.class);
    }

    private OwnerDto convertToDto(Owner owner) {
        return modelMapper.map(owner, OwnerDto.class);
    }

    public Page<OwnerDto> findAll(Pageable pageable) {
        Page<Owner> owners = ownerDao.findAll(pageable);
        ArrayList<OwnerDto> ownersDto = new ArrayList<>();

        for (Owner owner : owners) {
            ownersDto.add(convertToDto(owner));
        }

        return new PageImpl<>(ownersDto, owners.getPageable(), owners.getTotalElements());
    }

    public OwnerDto findById(Long id) {
        Owner owner = ownerDao.findById(id).orElseThrow(OwnerNotFoundException::new);
        return convertToDto(owner);
    }

    public OwnerDto findByName(String name) {
        Owner owner = ownerDao.findByName(name).orElseThrow(OwnerNotFoundException::new);
        return convertToDto(owner);
    }

    public OwnerDto add(OwnerDto ownerDto) {
        Owner owner = ownerDao.save(convertToEntity(ownerDto));
        return convertToDto(owner);
    }

    public OwnerDto update(OwnerDto ownerDto) {
        Owner owner = ownerDao.save(convertToEntity(ownerDto));
        return convertToDto(owner);
    }

    public void deleteById(Long id) {
        ownerDao.deleteById(id);
    }

    public void addPetToOwner(Long ownerId, Long petId) {
        Owner owner = ownerDao.findById(ownerId).orElseThrow(OwnerNotFoundException::new);

        if (owner.getPets() == null) {
            owner.setPets(Set.of(petDao.findById(petId).orElseThrow()));
        }
        else {
            owner.getPets().add(petDao.findById(petId).orElseThrow());
        }

        ownerDao.save(owner);
    }
}
