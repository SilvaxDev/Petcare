package com.petshop.care.service;

import com.petshop.care.dto.AgendamentoDto;
import com.petshop.care.mapper.AgendamentoMapper;
import com.petshop.care.model.AgendamentoEntity;
import com.petshop.care.model.MedicamentoEntity;
import com.petshop.care.model.PetEntity;
import com.petshop.care.model.ServicoEntity;
import com.petshop.care.model.UsuarioEntity;
import com.petshop.care.repository.IAgendamentoRepository;
import com.petshop.care.repository.IMedicamentoRepository;
import com.petshop.care.repository.IPetRepository;
import com.petshop.care.repository.IServicoRepository;
import com.petshop.care.repository.IUsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final IAgendamentoRepository agendamentoRepository;
    private final IPetRepository petRepository;
    private final IServicoRepository servicoRepository;
    private final IUsuarioRepository usuarioRepository;
    private final IMedicamentoRepository medicamentoRepository;
    private final AgendamentoMapper agendamentoMapper;

    public List<AgendamentoEntity> findAll() {
        return agendamentoRepository.findAll();
    }

    public AgendamentoEntity findById(Long id) {
        return agendamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento com ID " + id + " não encontrado."));
    }

    public void save(AgendamentoDto agendamentoDto) {
        agendamentoRepository.save(buildEntity(agendamentoDto));
    }

    public void update(Long id, AgendamentoDto agendamentoDto) {
        AgendamentoEntity existingEntity = findById(id);
        agendamentoMapper.updateAgendamentoFromDto(agendamentoDto, existingEntity);
        applyRelations(existingEntity, agendamentoDto);
        existingEntity.setStatus(AgendamentoEntity.Status.valueOf(agendamentoDto.getStatus()));
        agendamentoRepository.save(existingEntity);
    }

    public void deleteById(Long id) {
        if (!agendamentoRepository.existsById(id)) {
            throw new RuntimeException("Agendamento com ID " + id + " não encontrado.");
        }
        agendamentoRepository.deleteById(id);
    }

    private AgendamentoEntity buildEntity(AgendamentoDto agendamentoDto) {
        AgendamentoEntity entity = agendamentoMapper.toEntity(agendamentoDto);
        entity.setStatus(AgendamentoEntity.Status.valueOf(agendamentoDto.getStatus()));
        applyRelations(entity, agendamentoDto);
        return entity;
    }

    private void applyRelations(AgendamentoEntity entity, AgendamentoDto agendamentoDto) {
        entity.setPet(findPetById(agendamentoDto.getPetId()));
        entity.setServico(findServicoById(agendamentoDto.getServicoId()));
        entity.setUsuario(findUsuarioById(agendamentoDto.getUsuarioId()));
        entity.setMedicamentos(resolveMedicamentos(agendamentoDto.getMedicamentosIds()));
    }

    private PetEntity findPetById(Long id) {
        return petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet com ID " + id + " não encontrado."));
    }

    private ServicoEntity findServicoById(Long id) {
        return servicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serviço com ID " + id + " não encontrado."));
    }

    private UsuarioEntity findUsuarioById(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário com ID " + id + " não encontrado."));
    }

    private List<MedicamentoEntity> resolveMedicamentos(List<Long> medicamentosIds) {
        if (medicamentosIds == null || medicamentosIds.isEmpty()) {
            return new ArrayList<>();
        }
        return medicamentosIds.stream()
                .map(this::findMedicamentoById)
                .toList();
    }

    private MedicamentoEntity findMedicamentoById(Long id) {
        return medicamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicamento com ID " + id + " não encontrado."));
    }
}