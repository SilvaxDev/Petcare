package com.petshop.care.service;

import com.petshop.care.dto.UsuarioDto;
import com.petshop.care.mapper.UsuarioMapper;
import com.petshop.care.model.UsuarioEntity;
import com.petshop.care.repository.IUsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final IUsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    public List<UsuarioEntity> findAll() {
        return usuarioRepository.findAll();
    }

    public UsuarioEntity findById(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário com ID " + id + " não encontrado."));
    }

    public void save(UsuarioDto usuarioDto) {
        usuarioRepository.save(usuarioMapper.toEntity(usuarioDto));
    }

    public UsuarioEntity update(Long id, UsuarioDto usuarioDto) {
        UsuarioEntity existingUsuario = findById(id);
        usuarioMapper.updateUsuarioFromDto(usuarioDto, existingUsuario);
        return usuarioRepository.save(existingUsuario);
    }

    public void deleteById(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuário com ID " + id + " não encontrado.");
        }
        usuarioRepository.deleteById(id);
    }
}

