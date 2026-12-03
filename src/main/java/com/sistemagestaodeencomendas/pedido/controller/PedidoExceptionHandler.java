package com.sistemagestaodeencomendas.pedido.controller;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(basePackages = "com.sistemagestaodeencomendas")
public class PedidoExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ProblemDetail tratarNaoEncontrado(
            EntityNotFoundException exception) {

        return ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                exception.getMessage()
        );
    }

    @ExceptionHandler({
            IllegalArgumentException.class,
            MethodArgumentNotValidException.class,
            ConstraintViolationException.class
    })
    public ProblemDetail tratarDadosInvalidos(Exception exception) {

        String detalhe = exception.getMessage();

        if (exception instanceof MethodArgumentNotValidException validation) {

            FieldError erro = validation.getBindingResult().getFieldError();

            if (erro != null) {
                detalhe = erro.getField() + ": " + erro.getDefaultMessage();
            } else {
                detalhe = "Os dados informados são inválidos.";
            }
        }

        return ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                detalhe
        );
    }

    @ExceptionHandler(IllegalStateException.class)
    public ProblemDetail tratarConflito(
            IllegalStateException exception) {

        return ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                exception.getMessage()
        );
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail tratarIntegridadeDados(
            DataIntegrityViolationException exception) {

        return ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                "A operação viola uma restrição de integridade dos dados."
        );
    }
}