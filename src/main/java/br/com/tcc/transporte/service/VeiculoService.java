package br.com.tcc.transporte.service;

import br.com.tcc.transporte.dto.VeiculoRequestDTO;
import br.com.tcc.transporte.entity.Motorista;
import br.com.tcc.transporte.entity.Veiculo;
import br.com.tcc.transporte.repository.VeiculoRepository;
import org.springframework.stereotype.Service;
import br.com.tcc.transporte.exception.VeiculoDuplicadoException;
import java.util.List;

@Service
public class VeiculoService {

    private final VeiculoRepository repository;
    private final MotoristaService motoristaService;

    public VeiculoService(VeiculoRepository repository,
                          MotoristaService motoristaService) {
        this.repository = repository;
        this.motoristaService = motoristaService;
    }

    public Veiculo salvar(VeiculoRequestDTO dto) {

        repository.findByPlaca(dto.getPlaca())
                .ifPresent(v -> {
                    throw new VeiculoDuplicadoException(dto.getPlaca());
                });

        Motorista motorista = motoristaService.buscarPorId(dto.getMotoristaId());

        Veiculo veiculo = new Veiculo();
        veiculo.setPlaca(dto.getPlaca());
        veiculo.setModelo(dto.getModelo());
        veiculo.setAno(dto.getAno());
        veiculo.setIsolado(dto.getIsolado());
        veiculo.setMotorista(motorista);

        return repository.save(veiculo);
    }

    public List<Veiculo> listarTodos() {
        return repository.findAll();
    }
}