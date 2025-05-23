package com.kgn.dao;

import com.kgn.entities.Owner;
import com.kgn.entities.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Optional;

public interface PetDao extends JpaRepository<Pet, Long> {
    Optional<Pet> findByName(String name);
}