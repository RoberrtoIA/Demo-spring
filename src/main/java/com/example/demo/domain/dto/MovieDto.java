package com.example.demo.domain.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MovieDto(
        Long id,

        @NotBlank(message = "La pelicula debe tener un titulo que no sea vacio.")
        String title,

        @Positive(message = "El valor de la duracion debe ser un numero positivo")
        Integer duration,
        String genre,

        @PastOrPresent(message = "La fecha de lanzamiento debe ser anterior o igual a la actual")
        LocalDate releaseDate,

        @Min(value = 0, message = "El valor minimo de calificacion debe ser cero")
        @Max(value = 5, message = "El valor maximo de la calificacion debe ser cinco")
        BigDecimal classification,
        String state
) {
}