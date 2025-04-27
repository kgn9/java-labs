package com.kgn.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "Pets")
public class Pet {
    @Id
    @GeneratedValue
    @Column(name = "pet_id")
    private long id;

    private String name;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    private String breed;

    private String color;

    @OneToOne
    @JoinColumn(name = "owner_id", referencedColumnName = "owner_id")
    private Owner owner;

    @ManyToMany
    private Collection<Pet> friends;
}
