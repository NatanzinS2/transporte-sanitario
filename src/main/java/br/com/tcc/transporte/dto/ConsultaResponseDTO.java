package br.com.tcc.transporte.dto;

import br.com.tcc.transporte.entity.Consulta;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ConsultaResponseDTO {

    private final Long id;
    private final LocalDateTime dataHora;
    private final String medico;
    private final String observacao;
    private final Long pacienteId;
    private final String pacienteNome;

    public ConsultaResponseDTO(Consulta consulta) {
        this.id = consulta.getId();
        this.dataHora = consulta.getDataHora();
        this.medico = consulta.getMedico();
        this.observacao = consulta.getObservacao();
        this.pacienteId = consulta.getPaciente().getId();
        this.pacienteNome = consulta.getPaciente().getNome();
    }
}