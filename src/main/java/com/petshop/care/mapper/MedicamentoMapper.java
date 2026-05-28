package com.petshop.care.mapper;

import com.petshop.care.dto.MedicamentoDto;
import com.petshop.care.model.MedicamentoEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface MedicamentoMapper {

    MedicamentoEntity toEntity(MedicamentoDto medicamentoDto);

    MedicamentoDto toDto(MedicamentoEntity medicamentoEntity);

    @BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    void updateMedicamentoFromDto(MedicamentoDto medicamentoDto, @MappingTarget MedicamentoEntity medicamentoEntity);

}

