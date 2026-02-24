package br.com.tcc.transporte.service;

import br.com.tcc.transporte.entity.Consulta;
import br.com.tcc.transporte.entity.Paciente;
import br.com.tcc.transporte.repository.ConsultaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultaService {

    private final ConsultaRepository repository;
    private final PacienteService pacienteService;

    public ConsultaService(ConsultaRepository repository,
                           PacienteService pacienteService) {
        this.repository = repository;
        this.pacienteService = pacienteService;
    }

    public Consulta salvar(br.com.tcc.transporte.dto.ConsultaRequestDTO dto) {

        Paciente paciente = pacienteService.buscarPorId(dto.getPacienteId());

        Consulta consulta = new Consulta();
        consulta.setDataHora(dto.getDataHora());
        consulta.setMedico(dto.getMedico());
        consulta.setObservacao(dto.getObservacao());
        consulta.setPaciente(paciente);

        return repository.save(consulta);
    }

    public List<Consulta> listarTodos() {
        return repository.findAll();
    }

    public Consulta buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consulta não encontrada"));
    }
}