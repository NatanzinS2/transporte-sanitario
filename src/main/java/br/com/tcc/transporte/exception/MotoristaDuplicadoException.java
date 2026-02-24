package br.com.tcc.transporte.exception;

public class MotoristaDuplicadoException extends RuntimeException {

    public MotoristaDuplicadoException(String cpf) {
        super("Já existe motorista com o CPF " + cpf);
    }
}