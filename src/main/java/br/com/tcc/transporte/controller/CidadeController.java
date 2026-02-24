package br.com.tcc.transporte.controller;

import br.com.tcc.transporte.dto.CidadeRequestDTO;
import br.com.tcc.transporte.dto.CidadeResponseDTO;
import br.com.tcc.transporte.entity.Cidade;
import br.com.tcc.transporte.service.CidadeService;
import br.com.tcc.transporte.service.RouteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/cidades")
public class CidadeController {

    private final CidadeService service;
    private final RouteService routeService;

    public CidadeController(CidadeService service,
                            RouteService routeService) {
        this.service = service;
        this.routeService = routeService;
    }

    @PostMapping
    public ResponseEntity<CidadeResponseDTO> criar(
            @Valid @RequestBody CidadeRequestDTO dto) {

        Cidade cidade = service.salvar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new CidadeResponseDTO(cidade));
    }

    @GetMapping
    public ResponseEntity<List<CidadeResponseDTO>> listar() {

        List<CidadeResponseDTO> lista = service.listarTodos()
                .stream()
                .map(CidadeResponseDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CidadeResponseDTO> buscar(@PathVariable Long id) {

        Cidade cidade = service.buscarPorId(id);

        return ResponseEntity.ok(new CidadeResponseDTO(cidade));
    }

    // Endpoint temporário para testar cálculo de rota
    @GetMapping("/rota/{origemId}/{destinoId}")
    public ResponseEntity<double[]> calcularRota(
            @PathVariable Long origemId,
            @PathVariable Long destinoId) {

        Cidade origem = service.buscarPorId(origemId);
        Cidade destino = service.buscarPorId(destinoId);

        double[] resultado = routeService.calcularRota(origem, destino);

        return ResponseEntity.ok(resultado);
    }
}