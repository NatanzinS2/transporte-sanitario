package br.com.tcc.transporte.controller;

import br.com.tcc.transporte.dto.MotoristaRequestDTO;
import br.com.tcc.transporte.dto.MotoristaResponseDTO;
import br.com.tcc.transporte.entity.Motorista;
import br.com.tcc.transporte.service.MotoristaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/motoristas")
public class MotoristaController {

    private final MotoristaService service;

    public MotoristaController(MotoristaService service) {
        this.service = service;
    }

    @PostMapping
    public MotoristaResponseDTO criar(@Valid @RequestBody MotoristaRequestDTO dto) {
        Motorista motorista = service.salvar(dto);
        return new MotoristaResponseDTO(motorista);
    }

    @GetMapping
    public List<MotoristaResponseDTO> listar() {
        return service.listarTodos()
                .stream()
                .map(MotoristaResponseDTO::new)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public MotoristaResponseDTO buscar(@PathVariable Long id) {
        return new MotoristaResponseDTO(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public MotoristaResponseDTO atualizar(@PathVariable Long id,
                                          @Valid @RequestBody MotoristaRequestDTO dto) {
        return new MotoristaResponseDTO(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}