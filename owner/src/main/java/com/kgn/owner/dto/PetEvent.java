package com.kgn.owner.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class PetEvent {
    private String eventType;
    private Long petId;
    private UUID ownerId;

    public PetEvent() {

    }
}
