package br.com.tcc.transporte.service;

import br.com.tcc.transporte.dto.MotoristaRequestDTO;
import br.com.tcc.transporte.entity.Motorista;
import br.com.tcc.transporte.exception.MotoristaDuplicadoException;
import br.com.tcc.transporte.repository.MotoristaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MotoristaService {

    private final MotoristaRepository repository;

    public MotoristaService(MotoristaRepository repository) {
        this.repository = repository;
    }

    public Motorista salvar(MotoristaRequestDTO dto) {

        repository.findByCpf(dto.getCpf())
                .ifPresent(m -> {
                    throw new MotoristaDuplicadoException(dto.getCpf());
                });

        Motorista motorista = new Motorista();
        motorista.setNome(dto.getNome());
        motorista.setCpf(dto.getCpf());
        motorista.setTelefone(dto.getTelefone());
        motorista.setNumeroCnh(dto.getNumeroCnh());

        return repository.save(motorista);
    }

    public List<Motorista> listarTodos() {
        return repository.findAll();
    }

    public Motorista buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Motorista não encontrado"));
    }

    public Motorista atualizar(Long id, MotoristaRequestDTO dto) {
        Motorista motorista = buscarPorId(id);

        motorista.setNome(dto.getNome());
        motorista.setCpf(dto.getCpf());
        motorista.setTelefone(dto.getTelefone());
        motorista.setNumeroCnh(dto.getNumeroCnh());

        return repository.save(motorista);
    }

    public void deletar(Long id) {
        Motorista motorista = buscarPorId(id);
        repository.delete(motorista);
    }
}