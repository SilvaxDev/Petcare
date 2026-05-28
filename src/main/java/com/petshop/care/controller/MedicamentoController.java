package com.petshop.care.controller;

import com.petshop.care.dto.MedicamentoDto;
import com.petshop.care.model.MedicamentoEntity;
import com.petshop.care.service.MedicamentoService;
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
@RequestMapping("/v1/medicamento")
@Validated
public class MedicamentoController {

    private final MedicamentoService medicamentoService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<MedicamentoEntity> findAll() {
        return medicamentoService.findAll();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public MedicamentoEntity findById(@PathVariable Long id) {
        return medicamentoService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void saveMedicamento(@Valid @RequestBody MedicamentoDto medicamentoDto) {
        medicamentoService.save(medicamentoDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateMedicamento(@PathVariable Long id, @Valid @RequestBody MedicamentoDto medicamentoDto) {
        medicamentoService.update(id, medicamentoDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMedicamento(@PathVariable Long id) {
        medicamentoService.deleteById(id);
    }
}

