package com.example.demo.web.exception;

import com.example.demo.domain.exception.MovieAlreadyExistsException;
import com.example.demo.domain.exception.MovieDoesntExistsException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(MovieAlreadyExistsException.class)
    public ResponseEntity<Error> handleException(MovieAlreadyExistsException exception){
        Error error =  new Error("movie-already-exists", exception.getMessage());

//        return ResponseEntity.badRequest().body(error);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(MovieDoesntExistsException.class)
    public ResponseEntity<Error> handleException(MovieDoesntExistsException exception){
        Error error =  new Error("movie-doesnt-exists", exception.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<Error>> handleException(MethodArgumentNotValidException exception){
        List<Error> errors = new ArrayList<>();

        exception.getBindingResult().getAllErrors().forEach((error) -> {
            errors.add(new Error(error.getDefaultMessage(), error.getCode()));
        });

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Error> handleException(Exception exception){
        Error error =  new Error("error desconocido", exception.getMessage());
//        exception.printStackTrace();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
