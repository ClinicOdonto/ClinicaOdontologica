package com.example.ClinicaOdontologica.Recepcionista;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/recepcionistas")
public class RecepcionistaController {

    private final RecepcionistaService service;

    public RecepcionistaController(RecepcionistaService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @CacheEvict(value = "recepcionistas", allEntries = true)
    public Recepcionista criar(@RequestBody Recepcionista recepcionista) {
        return service.criar(recepcionista);
    }

    @GetMapping
    @Cacheable(value = "recepcionistas", key = "'todos'")
    public List<Recepcionista> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Recepcionista buscarPorId(@PathVariable UUID id) {

        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @CacheEvict(value = "recepcionistas", allEntries = true)
    public Recepcionista atualizar(@PathVariable UUID id, @RequestBody Recepcionista recepcionista) {
        return service.atualizar(id, recepcionista);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @CacheEvict(value = "recepcionistas", allEntries = true)
    public void deletar(@PathVariable UUID id) {
        service.deletar(id);
    }



}