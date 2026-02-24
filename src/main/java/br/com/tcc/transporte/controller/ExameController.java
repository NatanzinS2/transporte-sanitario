package br.com.tcc.transporte.controller;

import br.com.tcc.transporte.dto.ExameRequestDTO;
import br.com.tcc.transporte.dto.ExameResponseDTO;
import br.com.tcc.transporte.entity.Exame;
import br.com.tcc.transporte.service.ExameService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/exames")
public class ExameController {

    private final ExameService service;

    public ExameController(ExameService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ExameResponseDTO> criar(
            @Valid @RequestBody ExameRequestDTO dto) {

        Exame exame = service.salvar(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ExameResponseDTO(exame));
    }

    @GetMapping
    public ResponseEntity<List<ExameResponseDTO>> listar() {

        List<ExameResponseDTO> lista = service.listarTodos()
                .stream()
                .map(ExameResponseDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(lista);
    }
}