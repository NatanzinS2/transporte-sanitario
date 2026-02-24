package br.com.tcc.transporte.dto;

import br.com.tcc.transporte.entity.Motorista;
import lombok.Getter;

@Getter
public class MotoristaResponseDTO {

    private final Long id;
    private final String nome;
    private final String cpf;
    private final String telefone;
    private final String numeroCnh;

    public MotoristaResponseDTO(Motorista motorista) {
        this.id = motorista.getId();
        this.nome = motorista.getNome();
        this.cpf = motorista.getCpf();
        this.telefone = motorista.getTelefone();
        this.numeroCnh = motorista.getNumeroCnh();
    }
}