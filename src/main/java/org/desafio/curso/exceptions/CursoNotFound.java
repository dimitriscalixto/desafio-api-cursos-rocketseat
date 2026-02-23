package org.desafio.curso.exceptions;

public class CursoNotFound extends RuntimeException {
    public CursoNotFound(String message) {
        super(message);
    }
}
