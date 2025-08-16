package com.kgn.catservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
public class PetDto {
    private Long id;
    private String name;
    private LocalDate birthDate;
    private String breed;
    private String color;
    private UUID ownerId;
}