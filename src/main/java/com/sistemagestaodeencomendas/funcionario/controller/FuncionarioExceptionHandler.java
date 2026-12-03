package com.sistemagestaodeencomendas.funcionario.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = FuncionarioController.class)
public class FuncionarioExceptionHandler {

    @ExceptionHandler(FuncionarioNaoEncontradoException.class)
    public ProblemDetail tratarFuncionarioNaoEncontrado(
            FuncionarioNaoEncontradoException exception) {

        return ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                exception.getMessage()
        );
    }

    @ExceptionHandler(CpfDuplicadoException.class)
    public ProblemDetail tratarCpfDuplicado(
            CpfDuplicadoException exception) {

        return ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                exception.getMessage()
        );
    }
}