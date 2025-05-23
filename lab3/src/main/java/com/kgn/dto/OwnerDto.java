package com.kgn.dto;

import jakarta.annotation.Nullable;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class OwnerDto {
    private Long id;
    private String name;
    private LocalDate birthDate;
}
