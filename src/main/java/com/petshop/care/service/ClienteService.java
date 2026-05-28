package com.petshop.care.service;

import com.petshop.care.dto.ClienteDto;
import com.petshop.care.mapper.ClienteMapper;
import com.petshop.care.model.ClienteEntity;
import com.petshop.care.repository.IClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final IClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public List<ClienteEntity> findAll() {
        return clienteRepository.findAll();
    }

    public ClienteEntity findById(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente nao encontrado"));
    }

    public void save(ClienteDto clienteDto) {
        clienteRepository.save(clienteMapper.toEntity(clienteDto));
    }

    public void deleteById(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("Cliente nao encontrado");
        }
        clienteRepository.deleteById(id);
    }

    public ClienteEntity update(Long id, ClienteDto clienteDto) {
        ClienteEntity existingCliente = findById(id);
        clienteMapper.updateClienteFromDto(clienteDto, existingCliente);
        return clienteRepository.save(existingCliente);
    }

}
