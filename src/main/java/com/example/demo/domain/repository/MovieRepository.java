package com.example.demo.domain.repository;

import com.example.demo.domain.dto.MovieDto;
import com.example.demo.domain.dto.UpdateMovieDto;

import java.util.List;

public interface MovieRepository
{
    List<MovieDto> getAll();
    MovieDto getById(long id);
    MovieDto save(MovieDto movieDto);
    MovieDto update(long id, UpdateMovieDto updateMovieDto);
    MovieDto delete(long id);
}
