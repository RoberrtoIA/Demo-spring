package com.example.demo.domain.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;

import java.math.BigDecimal;
import java.time.LocalDate;

public record UpdateMovieDto(

        @NotBlank(message = "Titulo es obligatorio")
        String title,

        @PastOrPresent(message = "Fecha debe ser menor o igual a la actual")
        LocalDate releaseDate,

        @Min(value = 0, message = "Rating debe ser mayor a 0")
        @Max(value = 10, message = "Rating debe ser menor a 10")
        BigDecimal classification
) {
}