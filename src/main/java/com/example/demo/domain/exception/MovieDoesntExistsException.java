package com.example.demo.domain.exception;

public class MovieDoesntExistsException extends RuntimeException {
    public MovieDoesntExistsException(long id) {
        super("La pelicula con el id " + id + " no existe");
    }
}
