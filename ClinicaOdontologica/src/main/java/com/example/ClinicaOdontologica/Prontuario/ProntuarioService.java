package com.example.ClinicaOdontologica.Prontuario;

import com.example.ClinicaOdontologica.Paciente.PacienteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class ProntuarioService {

    private final ProntuarioRepository repository;
    private final PacienteRepository pacienteRepository;

    public ProntuarioService(
            ProntuarioRepository repository,
            PacienteRepository pacienteRepository) {
        this.repository = repository;
        this.pacienteRepository = pacienteRepository;
    }

    public Prontuario criar(Prontuario prontuario) {

        UUID idPaciente = prontuario.getIdPaciente();

        if (!pacienteRepository.existsById(idPaciente)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Paciente não encontrado."
            );
        }

        return repository.save(prontuario);
    }

    public List<Prontuario> listar() {
        return repository.findAll();
    }

    public Prontuario buscarPorId(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prontuário não encontrado"));
    }
}