package com.kgn.service;

import com.kgn.controller.PetNotFoundException;
import com.kgn.dao.PetDao;
import com.kgn.entities.Pet;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PetService {
    private final PetDao petDao;

    public Page<Pet> findAll(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return petDao.findAll(pageable);
    }

    public Pet findById(Long id) {
        return petDao.findById(id).orElseThrow(PetNotFoundException::new);
    }

    public Pet findByName(String name) {
        return petDao.findByName(name).orElseThrow(PetNotFoundException::new);
    }

    public Pet add(Pet pet) {
        return petDao.save(pet);
    }

    public Pet update(Pet pet) {
        return petDao.save(pet);
    }
}
