package com.kgn.dao;

import com.kgn.entities.Owner;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;

@Repository
public interface OwnerDao extends JpaRepository<Owner, Long> {
    Optional<Owner> findByName(String name);
    void deleteById(Long id);
    void deleteAll();
}