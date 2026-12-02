package com.sistemagestaodeencomendas.funcionario.exception;

public class CpfDuplicadoException extends RuntimeException {

    public CpfDuplicadoException(String mensagem) {
        super(mensagem);
    }
}
