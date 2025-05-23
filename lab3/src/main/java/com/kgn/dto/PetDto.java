package com.kgn.dto;

import com.kgn.entities.Owner;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class PetDto {
    private Long id;
    private String name;
    private LocalDate birthDate;
    private String breed;
    private String color;
    private OwnerDto owner;
}
