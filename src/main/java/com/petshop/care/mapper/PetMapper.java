package com.petshop.care.mapper;

import com.petshop.care.dto.PetDto;
import com.petshop.care.model.PetEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PetMapper {

    @Mapping(target = "cliente", ignore = true)
    PetEntity toEntity(PetDto petDto);

    @Mapping(target = "clienteId", source = "cliente.id")
    PetDto toDto(PetEntity petEntity);

    @BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "cliente", ignore = true)
    void updatePetFromDto(PetDto petDto, @MappingTarget PetEntity petEntity);

}
