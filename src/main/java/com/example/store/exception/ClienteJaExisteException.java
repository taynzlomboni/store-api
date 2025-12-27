package com.example.store.exception;

public class ClienteJaExisteException extends RuntimeException {
    public ClienteJaExisteException(String mensagem) {
        super(mensagem);
    }
}
