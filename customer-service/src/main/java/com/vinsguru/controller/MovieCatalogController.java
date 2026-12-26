package com.vinsguru.controller;

import com.vinsguru.client.MovieClient;
import com.vinsguru.dto.MovieDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MovieCatalogController {

    private final MovieClient movieClient;

    public MovieCatalogController(MovieClient movieClient) {
        this.movieClient = movieClient;
    }

    @GetMapping("/api/movies")
    public List<MovieDto> getAllMovies() {
        return movieClient.getAllMovies();
    }
}
