package com.kgn.owner.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kgn.owner.dto.OwnerDto;
import com.kgn.owner.dto.PetEvent;
import com.kgn.owner.entity.Owner;
import com.kgn.owner.exception.OwnerNotFoundException;
import com.kgn.owner.repository.OwnerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class OwnerService {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final OwnerRepository ownerRepository;
    private final ModelMapper modelMapper;

    public void sendMessage(String topicName, String message) {
        kafkaTemplate.send(topicName, message);
    }

    @KafkaListener(topics = "topic1", groupId = "group1")
    public void listener(String message) throws JsonProcessingException {
        log.info("KafkaHandler [String] {}", message);

        var mapper = new ObjectMapper();
        PetEvent event = mapper.readValue(message, PetEvent.class);

        switch (event.getEventType()) {
            case "add" -> addPet(event.getPetId(), event.getOwnerId());
            case "delete" -> deletePet(event.getPetId(), event.getOwnerId());
            default -> log.info("KafkaHandler Unknown event type");
        }
    }

    private Owner convertToEntity(OwnerDto ownerDto) {
        return modelMapper.map(ownerDto, Owner.class);
    }

    private OwnerDto convertToDto(Owner owner) {
        return modelMapper.map(owner, OwnerDto.class);
    }

    private void addPet(Long petId, UUID ownerId) {
        Owner owner = ownerRepository.findById(ownerId).orElseThrow();
        owner.getPetIds().add(petId);
        ownerRepository.save(owner);
    }

    private void deletePet(Long petId, UUID ownerId) {
        Owner owner = ownerRepository.findById(ownerId).orElseThrow();
        owner.getPetIds().remove(petId);
        ownerRepository.save(owner);
    }

    public Page<OwnerDto> findAll(Pageable pageable) {
        Page<Owner> owners = ownerRepository.findAll(pageable);
        ArrayList<OwnerDto> ownersDto = new ArrayList<>();

        for (Owner owner : owners) {
            ownersDto.add(convertToDto(owner));
        }

        return new PageImpl<>(ownersDto, owners.getPageable(), owners.getTotalElements());
    }

    public OwnerDto findById(UUID id) {
        Owner owner = ownerRepository.findById(id).orElseThrow(OwnerNotFoundException::new);
        return convertToDto(owner);
    }

    public OwnerDto findByName(String name) {
        Owner owner = ownerRepository.findByName(name).orElseThrow(OwnerNotFoundException::new);
        return convertToDto(owner);
    }

    public OwnerDto add(OwnerDto ownerDto) {
        Owner owner = ownerRepository.save(convertToEntity(ownerDto));
        return convertToDto(owner);
    }

    public OwnerDto update(OwnerDto ownerDto) {
        Owner owner = ownerRepository.save(convertToEntity(ownerDto));
        return convertToDto(owner);
    }

    public void deleteById(UUID id) {
        ownerRepository.deleteById(id);
    }
}
