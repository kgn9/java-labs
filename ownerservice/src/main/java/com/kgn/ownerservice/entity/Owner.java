package com.kgn.ownerservice.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Type;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "owners")
public class Owner {
    @Id
    // @GeneratedValue
    @Column(name = "owner_id")
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    private Collection<Long> petIds;

    // @Column(columnDefinition = "UUID")
    // private UUID userId;
}