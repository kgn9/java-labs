package com.kgn.owner.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
public class OwnerDto {
    private UUID id;
    private String name;
    private LocalDate birthDate;
}