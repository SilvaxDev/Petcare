package com.petshop.care.mapper;

import com.petshop.care.dto.UsuarioDto;
import com.petshop.care.model.UsuarioEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    UsuarioEntity toEntity(UsuarioDto usuarioDto);

    UsuarioDto toDto(UsuarioEntity usuarioEntity);

    @BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    void updateUsuarioFromDto(UsuarioDto usuarioDto, @MappingTarget UsuarioEntity usuarioEntity);

}

