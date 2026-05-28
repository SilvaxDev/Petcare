package com.petshop.care.mapper;

import com.petshop.care.dto.ClienteDto;
import com.petshop.care.model.ClienteEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    @Mapping(target = "pets", ignore = true)
    ClienteEntity toEntity(ClienteDto clienteDto);

    ClienteDto toDto(ClienteEntity clienteEntity);

    @BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "pets", ignore = true)
    void updateClienteFromDto(ClienteDto clienteDto, @MappingTarget ClienteEntity clienteEntity);

}
