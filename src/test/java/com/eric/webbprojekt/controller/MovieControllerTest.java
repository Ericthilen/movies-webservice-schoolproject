package com.eric.webbprojekt.controller;

import com.eric.webbprojekt.entity.Genre;
import com.eric.webbprojekt.entity.Movie;
import com.eric.webbprojekt.repository.MovieRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class MovieControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private MovieRepository movieRepository;

    @BeforeEach
    void setUp() {
        movieRepository.deleteAll();
    }

    @Test
    void shouldListMovies() throws Exception {
        mockMvc.perform(get("/movies"))
                .andExpect(status().isOk())
                .andExpect(view().name("movies/list"))
                .andExpect(content().string(containsString("Filmer")));
    }

    @Test
    void shouldCreateMovie() throws Exception {
        mockMvc.perform(post("/movies")
                        .param("title", "Inception")
                        .param("description", "A thief who steals corporate secrets through the use of dream-sharing technology.")
                        .param("director", "Christopher Nolan")
                        .param("releaseDate", "2010-07-16")
                        .param("durationMinutes", "148")
                        .param("genre", "SCI_FI")
                        .param("mainActorsCsv", "Leonardo DiCaprio, Joseph Gordon-Levitt"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/movies"));

        assertEquals(1, movieRepository.count());
        var movie = movieRepository.findAll().get(0);
        assertEquals("Inception", movie.getTitle());
        assertEquals(2, movie.getMainActors().size());
    }

    @Test
    void shouldShowErrorWhenValidationFails() throws Exception {
        mockMvc.perform(post("/movies")
                        .param("title", "") // Invalid: blank
                        .param("director", "Nolan")
                        .param("releaseDate", "2010-07-16")
                        .param("durationMinutes", "148")
                        .param("genre", "SCI_FI"))
                .andExpect(status().isOk())
                .andExpect(view().name("movies/create"))
                .andExpect(model().hasErrors());

        assertEquals(0, movieRepository.count());
    }

    @Test
    void shouldShowErrorWhenUpdateValidationFails() throws Exception {
        var movie = new Movie();
        movie.setTitle("Original");
        movie.setDescription("Original description");
        movie.setDirector("Director");
        movie.setReleaseDate(LocalDate.now());
        movie.setDurationMinutes(100);
        movie.setGenre(Genre.DRAMA);
        movie = movieRepository.save(movie);

        mockMvc.perform(post("/movies/" + movie.getId())
                        .param("title", "") // Invalid
                        .param("description", "New description")
                        .param("director", "New Director")
                        .param("releaseDate", "2020-01-01")
                        .param("durationMinutes", "120")
                        .param("genre", "ACTION"))
                .andExpect(status().isOk())
                .andExpect(view().name("movies/edit"))
                .andExpect(model().hasErrors());

        var notUpdated = movieRepository.findById(movie.getId()).orElseThrow();
        assertEquals("Original", notUpdated.getTitle());
    }

    @Test
    void shouldSearchMovies() throws Exception {
        var movie = new Movie();
        movie.setTitle("Matrix");
        movie.setDescription("A computer hacker learns from mysterious rebels about the true nature of his reality and his role in the war against its controllers.");
        movie.setDirector("Wachowskis");
        movie.setReleaseDate(LocalDate.now());
        movie.setDurationMinutes(136);
        movie.setGenre(Genre.SCI_FI);
        movieRepository.save(movie);

        mockMvc.perform(get("/movies")
                        .param("q", "Matrix")
                        .param("genre", "SCI_FI"))
                .andExpect(status().isOk())
                .andExpect(view().name("movies/list"))
                .andExpect(model().attributeExists("moviesPage"))
                .andExpect(content().string(containsString("Matrix")));
    }

    @Test
    void shouldShowEditForm() throws Exception {
        var movie = new Movie();
        movie.setTitle("Edit Me");
        movie.setDescription("Description to be edited");
        movie.setDirector("Director");
        movie.setReleaseDate(LocalDate.now());
        movie.setDurationMinutes(100);
        movie.setGenre(Genre.DRAMA);
        movie = movieRepository.save(movie);

        mockMvc.perform(get("/movies/" + movie.getId() + "/edit"))
                .andExpect(status().isOk())
                .andExpect(view().name("movies/edit"))
                .andExpect(model().attributeExists("movie"))
                .andExpect(content().string(containsString("Edit Me")));
    }

    @Test
    void shouldUpdateMovie() throws Exception {
        var movie = new Movie();
        movie.setTitle("Old Title");
        movie.setDescription("Old description");
        movie.setDirector("Director");
        movie.setReleaseDate(LocalDate.now());
        movie.setDurationMinutes(100);
        movie.setGenre(Genre.DRAMA);
        movie = movieRepository.save(movie);

        mockMvc.perform(post("/movies/" + movie.getId())
                        .param("title", "New Title")
                        .param("description", "New description")
                        .param("director", "New Director")
                        .param("releaseDate", "2020-01-01")
                        .param("durationMinutes", "120")
                        .param("genre", "ACTION")
                        .param("mainActorsCsv", "Actor A"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/movies"));

        var updated = movieRepository.findById(movie.getId()).orElseThrow();
        assertEquals("New Title", updated.getTitle());
        assertEquals("New Director", updated.getDirector());
    }

    @Test
    void shouldShowCreateForm() throws Exception {
        mockMvc.perform(get("/movies/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("movies/create"))
                .andExpect(model().attributeExists("movie"))
                .andExpect(model().attributeExists("genres"));
    }

    @Test
    void shouldDeleteMovie() throws Exception {
        var movie = new Movie();
        movie.setTitle("To Delete");
        movie.setDescription("Description of movie to be deleted");
        movie.setDirector("Director");
        movie.setReleaseDate(LocalDate.now());
        movie.setDurationMinutes(100);
        movie.setGenre(Genre.DRAMA);
        movie = movieRepository.save(movie);

        mockMvc.perform(post("/movies/" + movie.getId() + "/delete"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/movies"));

        assertEquals(0, movieRepository.count());
    }
}