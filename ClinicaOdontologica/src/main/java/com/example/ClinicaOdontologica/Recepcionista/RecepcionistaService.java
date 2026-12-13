
package com.example.ClinicaOdontologica.Recepcionista;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RecepcionistaService {

    private final RecepcionistaRepository repository;

    public RecepcionistaService(RecepcionistaRepository repository) {
        this.repository = repository;
    }

    @CacheEvict(
            value = "recepcionistas",
            allEntries = true,
            cacheManager = "recepcionistaCacheManager"
    )
    public Recepcionista criar(Recepcionista recepcionista) {
        return repository.save(recepcionista);
    }

    @Cacheable(
            value = "recepcionistas",
            key = "'lista'",
            cacheManager = "recepcionistaCacheManager"
    )
    public List<Recepcionista> listar() {
        return repository.findAll();
    }

    @Cacheable(
            value = "recepcionistas",
            key = "#id",
            cacheManager = "recepcionistaCacheManager"
    )
    public Recepcionista buscarPorId(UUID id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Recepcionista não encontrada"));
    }
}
