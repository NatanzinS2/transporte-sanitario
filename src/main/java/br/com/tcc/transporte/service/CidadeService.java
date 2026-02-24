package br.com.tcc.transporte.service;

import br.com.tcc.transporte.entity.Cidade;
import br.com.tcc.transporte.repository.CidadeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CidadeService {

    private final CidadeRepository repository;
    private final GeocodingService geocodingService;

    public CidadeService(CidadeRepository repository,
                         GeocodingService geocodingService) {
        this.repository = repository;
        this.geocodingService = geocodingService;
    }

    public Cidade salvar(br.com.tcc.transporte.dto.CidadeRequestDTO dto) {

        repository.findByNome(dto.getNome())
                .ifPresent(c -> {
                    throw new RuntimeException("Cidade já cadastrada");
                });

        double[] coordenadas = geocodingService.buscarCoordenadas(dto.getNome());

        Cidade cidade = new Cidade();
        cidade.setNome(dto.getNome());
        cidade.setEstado(dto.getEstado());
        cidade.setLatitude(coordenadas[0]);
        cidade.setLongitude(coordenadas[1]);

        return repository.save(cidade);
    }

    public List<Cidade> listarTodos() {
        return repository.findAll();
    }

    public Cidade buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cidade não encontrada"));
    }
}