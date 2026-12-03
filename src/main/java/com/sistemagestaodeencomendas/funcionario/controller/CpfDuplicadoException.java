package com.sistemagestaodeencomendas.funcionario.controller;

public class CpfDuplicadoException extends RuntimeException {

    public CpfDuplicadoException(String mensagem) {
        super(mensagem);
    }
}
