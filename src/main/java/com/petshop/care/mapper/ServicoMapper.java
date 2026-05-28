package com.petshop.care.mapper;

import com.petshop.care.dto.ServicoDto;
import com.petshop.care.model.ServicoEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ServicoMapper {

    ServicoEntity toEntity(ServicoDto servicoDto);

    ServicoDto toDto(ServicoEntity servicoEntity);

    @BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    void updateServicoFromDto(ServicoDto servicoDto, @MappingTarget ServicoEntity servicoEntity);

}

