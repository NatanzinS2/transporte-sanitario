package br.com.tcc.transporte.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class VeiculoRequestDTO {

    @NotBlank(message = "Placa é obrigatória")
    private String placa;

    @NotBlank(message = "Modelo é obrigatório")
    private String modelo;

    @NotBlank(message = "Ano é obrigatório")
    private String ano;

    @NotNull(message = "Informar se o veículo é isolado")
    private Boolean isolado;

    @NotNull(message = "Motorista é obrigatório")
    private Long motoristaId;
}