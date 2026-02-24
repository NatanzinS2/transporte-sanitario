package br.com.tcc.transporte.service;

import br.com.tcc.transporte.dto.ExameRequestDTO;
import br.com.tcc.transporte.entity.Exame;
import br.com.tcc.transporte.repository.ExameRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExameService {

    private final ExameRepository repository;

    public ExameService(ExameRepository repository) {
        this.repository = repository;
    }

    public Exame salvar(ExameRequestDTO dto) {

        // Regra de negócio: não permitir exame com nome duplicado
        repository.findByNome(dto.getNome())
                .ifPresent(e -> {
                    throw new RuntimeException("Já existe exame com esse nome");
                });

        Exame exame = new Exame();
        exame.setNome(dto.getNome());
        exame.setExigeIsolamento(dto.getExigeIsolamento());

        return repository.save(exame);
    }

    public List<Exame> listarTodos() {
        return repository.findAll();
    }

    public Exame buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exame não encontrado"));
    }
}