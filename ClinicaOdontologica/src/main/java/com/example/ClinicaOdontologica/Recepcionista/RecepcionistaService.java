package com.example.ClinicaOdontologica.Recepcionista;

import jakarta.transaction.Transactional;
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

    public Recepcionista criar(Recepcionista recepcionista) {
        return repository.save(recepcionista);
    }

    public List<Recepcionista> listar() {
        return repository.findAll();
    }

    public Recepcionista buscarPorId(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recepcionista não encontrada"));
    }

    @Transactional
    public Recepcionista atualizar(UUID id, Recepcionista dados) {
        Recepcionista existente = repository.findById(id).orElseThrow();

        if (!existente.getVersion().equals(dados.getVersion())) {
            throw new ObjectOptimisticLockingFailureException(Recepcionista.class, id);
        }

        existente.setNome(dados.getNome());
        existente.setTelefone(dados.getTelefone());
        return repository.saveAndFlush(existente);
    }

    public void deletar(UUID id) {
        repository.deleteById(id);
    }
}
