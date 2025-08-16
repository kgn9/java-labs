package com.kgn.ownerservice.service;

import com.kgn.ownerservice.dto.OwnerDto;
import com.kgn.ownerservice.entity.Owner;
import com.kgn.ownerservice.exception.OwnerNotFoundException;
import com.kgn.ownerservice.repository.OwnerRepository;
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
    public void listener(String message) {
        log.info("KafkaHandler [String] {}", message);
    }

    private Owner convertToEntity(OwnerDto ownerDto) {
        return modelMapper.map(ownerDto, Owner.class);
    }

    private OwnerDto convertToDto(Owner owner) {
        return modelMapper.map(owner, OwnerDto.class);
    }

    public Page<OwnerDto> findAll(Pageable pageable) {
        Page<Owner> owners = ownerRepository.findAll(pageable);
        ArrayList<OwnerDto> ownersDto = new ArrayList<>();

        for (Owner owner : owners) {
            ownersDto.add(convertToDto(owner));
        }

        return new PageImpl<>(ownersDto, owners.getPageable(), owners.getTotalElements());
    }

    public OwnerDto findById(Long id) {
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

    public void deleteById(Long id) {
        ownerRepository.deleteById(id);
    }
}
