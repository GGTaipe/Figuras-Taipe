package com.example.restservice.figuras.api;

public class RegistroNoAutorizadoException extends RuntimeException {

    public RegistroNoAutorizadoException(String mensaje) {
        super(mensaje);
    }
}
