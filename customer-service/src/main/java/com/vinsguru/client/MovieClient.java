package com.vinsguru.client;

import com.vinsguru.domain.Genre;
import com.vinsguru.dto.MovieDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class MovieClient {

    private static final Logger log = LoggerFactory.getLogger(MovieClient.class);
    private static final ParameterizedTypeReference<List<MovieDto>> MOVIE_LIST =
            new ParameterizedTypeReference<>() {};
    private final RestClient client;

    public MovieClient(RestClient client) {
        this.client = client;
    }

    public List<MovieDto> getAllMovies() {
        return this.client.get()
                          .uri("/api/movies")
                          .retrieve()
                          .body(MOVIE_LIST);
    }

    public List<MovieDto> getMovies(Genre genre) {
        log.info("genre: {}", genre);
        var list = this.client.get()
                              .uri("/api/movies/{genre}", genre)
                              .retrieve()
                              .body(MOVIE_LIST);
        log.info("received movies: {}", list);
        return list;
    }

}
