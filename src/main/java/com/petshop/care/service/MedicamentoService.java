package com.petshop.care.service;

import com.petshop.care.dto.MedicamentoDto;
import com.petshop.care.mapper.MedicamentoMapper;
import com.petshop.care.model.MedicamentoEntity;
import com.petshop.care.repository.IMedicamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicamentoService {

    private final IMedicamentoRepository medicamentoRepository;
    private final MedicamentoMapper medicamentoMapper;

    public List<MedicamentoEntity> findAll() {
        return medicamentoRepository.findAll();
    }

    public MedicamentoEntity findById(Long id) {
        return medicamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicamento com ID " + id + " não encontrado."));
    }

    public void save(MedicamentoDto medicamentoDto) {
        medicamentoRepository.save(medicamentoMapper.toEntity(medicamentoDto));
    }

    public MedicamentoEntity update(Long id, MedicamentoDto medicamentoDto) {
        MedicamentoEntity existingMedicamento = findById(id);
        medicamentoMapper.updateMedicamentoFromDto(medicamentoDto, existingMedicamento);
        return medicamentoRepository.save(existingMedicamento);
    }

    public void deleteById(Long id) {
        if (!medicamentoRepository.existsById(id)) {
            throw new RuntimeException("Medicamento com ID " + id + " não encontrado.");
        }
        medicamentoRepository.deleteById(id);
    }
}

