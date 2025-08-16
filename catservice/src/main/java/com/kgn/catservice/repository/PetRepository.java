package com.kgn.catservice.repository;

import com.kgn.catservice.entity.Pet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PetRepository extends JpaRepository<Pet, Long> {
    Optional<Pet> findByName(String name);
    Page<Pet> findByColor(String color, Pageable pageable);
}
