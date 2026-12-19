package com.desafio.produtos.infrastructure.exceptions;

public class NegocioException extends RuntimeException {

    public NegocioException(String mensagem) {
        super(mensagem);
    }

    public NegocioException(String mensagem, Throwable throwable) {

        super(mensagem, throwable);
    }
}
