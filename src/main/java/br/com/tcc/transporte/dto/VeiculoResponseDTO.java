package br.com.tcc.transporte.dto;

import br.com.tcc.transporte.entity.Veiculo;
import lombok.Getter;

@Getter
public class VeiculoResponseDTO {

    private final Long id;
    private final String placa;
    private final String modelo;
    private final String ano;
    private final Boolean isolado;
    private final Long motoristaId;
    private final String motoristaNome;

    public VeiculoResponseDTO(Veiculo veiculo) {
        this.id = veiculo.getId();
        this.placa = veiculo.getPlaca();
        this.modelo = veiculo.getModelo();
        this.ano = veiculo.getAno();
        this.isolado = veiculo.getIsolado();
        this.motoristaId = veiculo.getMotorista().getId();
        this.motoristaNome = veiculo.getMotorista().getNome();
    }
}