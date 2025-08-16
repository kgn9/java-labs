package com.kgn.catservice.service;

import com.kgn.catservice.dto.PetDto;
import com.kgn.catservice.entity.Pet;
import com.kgn.catservice.exception.PetNotFoundException;
import com.kgn.catservice.repository.PetRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PetService {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final PetRepository petRepository;
    private final ModelMapper modelMapper;

    public void sendMessage(String topicName, String message) {
        kafkaTemplate.send(topicName, message);
    }

    @KafkaListener(topics = "topic1", groupId = "group1")
    public void listener(String message) {
        log.info("KafkaHandler [String] {}", message);
    }

    public Jwt getToken() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication instanceof JwtAuthenticationToken) {
            JwtAuthenticationToken jwtToken = (JwtAuthenticationToken) authentication;
            Jwt jwt = jwtToken.getToken();
            return jwt;
        }
        return null;
    }

    public boolean isOwner(PetDto petDto) {
        return UUID.fromString(getToken().getClaim("sub")).equals(petDto.getOwnerId());
    }

    private Pet convertToEntity(PetDto petDto) {
        return modelMapper.map(petDto, Pet.class);
    }

    private PetDto convertToDto(Pet pet) {
        return modelMapper.map(pet, PetDto.class);
    }

    public Page<PetDto> findAll(Pageable pageable) {
        Page<Pet> pets = petRepository.findAll(pageable);
        ArrayList<PetDto> petsDto = new ArrayList<>();

        for (Pet pet : pets) {
            petsDto.add(convertToDto(pet));
        }

        return new PageImpl<>(petsDto, pets.getPageable(), pets.getTotalElements());
    }

    public PetDto findById(Long id) {
        Pet pet = petRepository.findById(id).orElseThrow(PetNotFoundException::new);
        return convertToDto(pet);
    }

    public PetDto findByName(String name) {
        Pet pet = petRepository.findByName(name).orElseThrow(PetNotFoundException::new);
        return convertToDto(pet);
    }

    public Page<PetDto> findByColor(String color, Pageable pageable) {
        Page<Pet> pets = petRepository.findByColor(color, pageable);
        ArrayList<PetDto> petsDto = new ArrayList<>();

        for (Pet pet : pets) {
            petsDto.add(convertToDto(pet));
        }

        return new PageImpl<>(petsDto, pets.getPageable(), pets.getTotalElements());
    }

    public PetDto add(PetDto petDto) {
        Pet pet = petRepository.save(convertToEntity(petDto));
        sendMessage("topic1",
                String.format("Added PET(%d) with OWNER(%s)", petDto.getId(), petDto.getOwnerId()));

        return convertToDto(pet);
    }

    public PetDto update(PetDto petDto) {
        Pet pet = petRepository.save(convertToEntity(petDto));
        return convertToDto(pet);
    }

    public void deleteById(Long id) {
        Pet pet = petRepository.findById(id).orElseThrow(PetNotFoundException::new);
        sendMessage("topic1",
                String.format("Deleted PET(%s) with OWNER(%d)", pet.getOwnerId(), id));
        petRepository.deleteById(id);
    }
}
