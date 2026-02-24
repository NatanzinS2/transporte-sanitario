package br.com.tcc.transporte.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class ConsultaRequestDTO {

    @NotNull(message = "Data e hora são obrigatórias")
    private LocalDateTime dataHora;

    @NotBlank(message = "Nome do médico é obrigatório")
    private String medico;

    private String observacao;

    @NotNull(message = "Paciente é obrigatório")
    private Long pacienteId;
}