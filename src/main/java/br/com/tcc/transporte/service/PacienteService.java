package br.com.tcc.transporte.service;

import br.com.tcc.transporte.dto.PacienteRequestDTO;
import br.com.tcc.transporte.entity.Paciente;
import br.com.tcc.transporte.exception.PacienteNotFoundException;
import br.com.tcc.transporte.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository repository;

    public PacienteService(PacienteRepository repository) {
        this.repository = repository;
    }

    public Paciente salvar(PacienteRequestDTO dto) {
        Paciente paciente = new Paciente();
        paciente.setNome(dto.getNome());
        paciente.setCpf(dto.getCpf());
        paciente.setTelefone(dto.getTelefone());
        paciente.setCidade(dto.getCidade());
        return repository.save(paciente);
    }

    public List<Paciente> listarTodos() {
        return repository.findAll();
    }

    public Paciente buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new PacienteNotFoundException(id));
    }

    public Paciente atualizar(Long id, PacienteRequestDTO dto) {
        Paciente paciente = buscarPorId(id);

        paciente.setNome(dto.getNome());
        paciente.setCpf(dto.getCpf());
        paciente.setTelefone(dto.getTelefone());
        paciente.setCidade(dto.getCidade());

        return repository.save(paciente);
    }

    public void deletar(Long id) {
        Paciente paciente = buscarPorId(id);
        repository.delete(paciente);
    }
}