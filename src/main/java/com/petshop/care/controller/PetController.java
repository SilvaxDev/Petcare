package com.petshop.care.controller;

import com.petshop.care.dto.PetDto;
import com.petshop.care.model.PetEntity;
import com.petshop.care.service.PetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/pet")
@RequiredArgsConstructor
@Validated
public class PetController {

    private final PetService petService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<PetEntity> findAll() {
        return petService.findAll();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public PetEntity findById(@PathVariable Long id) {
        return petService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void savePet(@Valid @RequestBody PetDto petDto) {
        petService.save(petDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updatePet(@PathVariable Long id, @Valid @RequestBody PetDto petDto) {
        petService.update(id, petDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePet(@PathVariable Long id) {
        petService.deleteById(id);
    }
}