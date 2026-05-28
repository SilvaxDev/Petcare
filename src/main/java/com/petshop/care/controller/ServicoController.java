package com.petshop.care.controller;

import com.petshop.care.dto.ServicoDto;
import com.petshop.care.model.ServicoEntity;
import com.petshop.care.service.ServicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/servico")
@Validated
public class ServicoController {

    private final ServicoService servicoService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ServicoEntity> findAll() {
        return servicoService.findAll();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ServicoEntity findById(@PathVariable Long id) {
        return servicoService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void saveServico(@Valid @RequestBody ServicoDto servicoDto) {
        servicoService.save(servicoDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateServico(@PathVariable Long id, @Valid @RequestBody ServicoDto servicoDto) {
        servicoService.update(id, servicoDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteServico(@PathVariable Long id) {
        servicoService.deleteById(id);
    }
}

