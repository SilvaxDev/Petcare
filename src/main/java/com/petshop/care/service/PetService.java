package com.petshop.care.service;

import com.petshop.care.dto.PetDto;
import com.petshop.care.mapper.PetMapper;
import com.petshop.care.model.ClienteEntity;
import com.petshop.care.model.PetEntity;
import com.petshop.care.repository.IClienteRepository;
import com.petshop.care.repository.IPetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PetService {

    private final IPetRepository petRepository;
    private final IClienteRepository clienteRepository;
    private final PetMapper petMapper;

    public void deleteById(Long id) {
        if (!petRepository.existsById(id)) {
            throw new RuntimeException("Pet com ID " + id + " não encontrado.");
        }
        petRepository.deleteById(id);
    }

    public List<PetEntity> findAll() {
        return petRepository.findAll();
    }

    public PetEntity findById(Long id) {
        return petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet com ID " + id + " não encontrado."));
    }

    public void save(PetDto petDto) {
        PetEntity petEntity = petMapper.toEntity(petDto);
        petEntity.setCliente(findClienteById(petDto.getClienteId()));
        petRepository.save(petEntity);
    }

    public PetEntity update(Long id, PetDto petDto) {
        PetEntity existingPet = findById(id);
        petMapper.updatePetFromDto(petDto, existingPet);
        existingPet.setCliente(findClienteById(petDto.getClienteId()));
        return petRepository.save(existingPet);
    }

    private ClienteEntity findClienteById(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente com ID " + id + " não encontrado."));
    }
}