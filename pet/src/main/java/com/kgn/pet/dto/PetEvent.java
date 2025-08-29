package com.kgn.pet.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class PetEvent {
    private String eventType;
    private Long petId;
    private UUID ownerId;
}
