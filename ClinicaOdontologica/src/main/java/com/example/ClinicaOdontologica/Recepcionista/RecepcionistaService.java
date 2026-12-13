
package com.example.ClinicaOdontologica.Recepcionista;

import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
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

    @Transactional
    @CacheEvict(
            value = "recepcionistas",
            allEntries = true,
            cacheManager = "recepcionistaCacheManager"
    )
    public Recepcionista atualizar(UUID id, Recepcionista dados) {
        Recepcionista existente = repository.findById(id).orElseThrow();

        if (!existente.getVersion().equals(dados.getVersion())) {
            throw new ObjectOptimisticLockingFailureException(
                    Recepcionista.class, id);
        }

        existente.setNome(dados.getNome());
        existente.setTelefone(dados.getTelefone());

        return repository.saveAndFlush(existente);
    }

    @CacheEvict(
            value = "recepcionistas",
            allEntries = true,
            cacheManager = "recepcionistaCacheManager"
    )
    public void deletar(UUID id) {
        repository.deleteById(id);
    }
}
