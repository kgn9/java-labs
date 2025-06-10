package com.kgn.dao;

import com.kgn.entities.Pet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PetDao extends JpaRepository<Pet, Long> {
    Optional<Pet> findByName(String name);
    Page<Pet> findByColor(String color, Pageable pageable);
}