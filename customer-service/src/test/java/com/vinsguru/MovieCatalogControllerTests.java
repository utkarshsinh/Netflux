package com.vinsguru;

import com.vinsguru.client.MovieClient;
import com.vinsguru.controller.MovieCatalogController;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.client.RestClient;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class MovieCatalogControllerTests {

    @Test
    void returnsMoviesAcrossGenres() throws Exception {
        assertCatalogResponse("""
                [
                  {"id":1,"title":"Signal Ridge","releaseYear":2024,"genre":"ACTION"},
                  {"id":2,"title":"The Small Detour","releaseYear":2021,"genre":"COMEDY"}
                ]
                """);
    }

    @Test
    void returnsAnEmptyArrayForAnEmptyCatalog() throws Exception {
        assertCatalogResponse("[]");
    }

    private void assertCatalogResponse(String catalog) throws Exception {
        var builder = RestClient.builder().baseUrl("http://movies.test");
        var movies = MockRestServiceServer.bindTo(builder).build();
        movies.expect(requestTo("http://movies.test/api/movies"))
              .andExpect(method(HttpMethod.GET))
              .andRespond(withSuccess(catalog, MediaType.APPLICATION_JSON));

        var controller = new MovieCatalogController(new MovieClient(builder.build()));
        var mvc = MockMvcBuilders.standaloneSetup(controller).build();
        mvc.perform(get("/api/movies"))
           .andExpect(status().isOk())
           .andExpect(content().json(catalog, true));
        movies.verify();
    }
}
