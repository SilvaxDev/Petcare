package com.petshop.care.controller;

import com.petshop.care.dto.ClienteDto;
import com.petshop.care.model.ClienteEntity;
import com.petshop.care.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/cliente")
@Validated
public class ClienteController {

    private final ClienteService clienteService;


    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ClienteEntity> findAll() {
        return clienteService.findAll();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ClienteEntity findById(@PathVariable Long id) {
        return clienteService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void saveCliente(@Valid @RequestBody ClienteDto clienteDto) {
        clienteService.save(clienteDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateCliente(@PathVariable Long id, @Valid @RequestBody ClienteDto clienteDto) {
        clienteService.update(id, clienteDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCliente(@PathVariable Long id) {
        clienteService.deleteById(id);}
}


