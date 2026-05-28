package com.petshop.care.service;

import com.petshop.care.dto.ServicoDto;
import com.petshop.care.mapper.ServicoMapper;
import com.petshop.care.model.ServicoEntity;
import com.petshop.care.repository.IServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServicoService {

    private final IServicoRepository servicoRepository;
    private final ServicoMapper servicoMapper;

    public List<ServicoEntity> findAll() {
        return servicoRepository.findAll();
    }

    public ServicoEntity findById(Long id) {
        return servicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serviço com ID " + id + " não encontrado."));
    }

    public void save(ServicoDto servicoDto) {
        servicoRepository.save(servicoMapper.toEntity(servicoDto));
    }

    public ServicoEntity update(Long id, ServicoDto servicoDto) {
        ServicoEntity existingServico = findById(id);
        servicoMapper.updateServicoFromDto(servicoDto, existingServico);
        return servicoRepository.save(existingServico);
    }

    public void deleteById(Long id) {
        if (!servicoRepository.existsById(id)) {
            throw new RuntimeException("Serviço com ID " + id + " não encontrado.");
        }
        servicoRepository.deleteById(id);
    }
}

