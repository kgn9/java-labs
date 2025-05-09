package com.kgn.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "Owners")
public class Owner {
    @Id
    @GeneratedValue
    @Column(name = "owner_id")
    private long id;

    private String name;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @OneToMany
    private Collection<Pet> pets;
}
