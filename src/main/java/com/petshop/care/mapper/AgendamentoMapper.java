package com.petshop.care.mapper;

import com.petshop.care.dto.AgendamentoDto;
import com.petshop.care.model.AgendamentoEntity;
import com.petshop.care.model.MedicamentoEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AgendamentoMapper {

    @Mapping(target = "pet", ignore = true)
    @Mapping(target = "servico", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "medicamentos", ignore = true)
    AgendamentoEntity toEntity(AgendamentoDto agendamentoDto);

    @Mapping(target = "petId", source = "pet.id")
    @Mapping(target = "servicoId", source = "servico.id")
    @Mapping(target = "usuarioId", source = "usuario.id")
    @Mapping(target = "medicamentosIds", source = "medicamentos")
    AgendamentoDto toDto(AgendamentoEntity agendamentoEntity);

    @BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "pet", ignore = true)
    @Mapping(target = "servico", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "medicamentos", ignore = true)
    void updateAgendamentoFromDto(AgendamentoDto agendamentoDto, @MappingTarget AgendamentoEntity agendamentoEntity);

    default Long map(MedicamentoEntity medicamentoEntity) {
        return medicamentoEntity == null ? null : medicamentoEntity.getId();
    }

    default List<Long> mapMedicamentos(List<MedicamentoEntity> medicamentos) {
        if (medicamentos == null) {
            return null;
        }
        return medicamentos.stream().map(this::map).toList();
    }
}
