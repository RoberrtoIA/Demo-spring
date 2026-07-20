package com.example.demo.web.controller;

import com.example.demo.domain.dto.MovieDto;
import com.example.demo.domain.dto.SuggestRequestDto;
import com.example.demo.domain.dto.UpdateMovieDto;
import com.example.demo.domain.service.MovieService;
import com.example.demo.domain.service.PlatziPlayAIService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/movies")
@Tag(name = "Movies", description = "Operations about movies of IMDB")
public class MovieController {

    private final MovieService movieService;
    private final PlatziPlayAIService platziPlayAIService;

    public MovieController(MovieService movieService, PlatziPlayAIService platziPlayAIService) {
        this.movieService = movieService;
        this.platziPlayAIService = platziPlayAIService;
    }

    @GetMapping()
    public ResponseEntity<List<MovieDto>> getAll() {

        return ResponseEntity.ok(movieService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a movie by ID", description = "Return a movie by its id sent", responses = {
            @ApiResponse(responseCode = "200", description = "Movie found"),
            @ApiResponse(responseCode = "404", description = "Movie not found", content = @Content)
    })
    public ResponseEntity<MovieDto> getById(@Parameter(description = "Movie ID", example = "4") @PathVariable long id) {
        MovieDto movieDto = this.movieService.getById(id);

        if (movieDto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(movieDto);
    }

    @PostMapping
    public ResponseEntity<MovieDto> addMovie(@RequestBody @Valid MovieDto movieDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.movieService.add(movieDto));
    }

    @PostMapping("/suggest")
    public ResponseEntity<String> generateMoviesSuggestion(@RequestBody SuggestRequestDto suggestRequestDto) {
        return ResponseEntity.ok(this.platziPlayAIService.generateMovieSuggestion(suggestRequestDto.userPreferences()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieDto> update(@PathVariable long id, @RequestBody @Valid UpdateMovieDto updateMovieDto) {
        return ResponseEntity.ok(this.movieService.update(id, updateMovieDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MovieDto> deleteById(@PathVariable long id) {
        this.movieService.delete(id);
        return ResponseEntity.ok().build();
    }
}
