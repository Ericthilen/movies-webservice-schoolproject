package com.eric.webbprojekt.service;

import com.eric.webbprojekt.service.MovieService;
import com.eric.webbprojekt.dto.CreateMovieDTO;
import com.eric.webbprojekt.dto.MovieDTO;
import com.eric.webbprojekt.dto.UpdateMovieDTO;
import com.eric.webbprojekt.dto.MovieSearchDTO;
import com.eric.webbprojekt.entity.Genre;
import com.eric.webbprojekt.exception.ResourceNotFoundException;
import com.eric.webbprojekt.repository.MovieRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class MovieServiceTest {

    @Autowired
    private MovieService movieService;

    @Autowired
    private MovieRepository movieRepository;

    @BeforeEach
    void clearDatabase() {
        movieRepository.deleteAll();
    }

    @Test
    void shouldCreateAndRetrieveMovie() {
        CreateMovieDTO dto = new CreateMovieDTO();
        dto.setTitle("Test Movie");
        dto.setDescription("Test Description");
        dto.setDirector("Test Director");
        dto.setReleaseDate(LocalDate.now());
        dto.setDurationMinutes(120);
        dto.setGenre(Genre.ACTION);
        dto.setMainActorsCsv("Actor 1, Actor 2");

        MovieDTO created = movieService.create(dto);
        assertNotNull(created.getId());
        assertEquals("Test Movie", created.getTitle());

        MovieDTO retrieved = movieService.getById(created.getId());
        assertEquals("Test Movie", retrieved.getTitle());
    }

    @Test
    void shouldThrowExceptionWhenMovieNotFound() {
        assertThrows(ResourceNotFoundException.class, () -> movieService.getById(999L));
    }

    @Test
    void shouldUpdateMovie() {
        CreateMovieDTO createDto = new CreateMovieDTO();
        createDto.setTitle("Original Title");
        createDto.setDescription("Original Description");
        createDto.setDirector("Director");
        createDto.setReleaseDate(LocalDate.now());
        createDto.setDurationMinutes(100);
        createDto.setGenre(Genre.DRAMA);
        MovieDTO created = movieService.create(createDto);

        UpdateMovieDTO updateDto = new UpdateMovieDTO();
        updateDto.setTitle("Updated Title");
        updateDto.setDescription("Updated Description");
        updateDto.setDirector("New Director");
        updateDto.setReleaseDate(createDto.getReleaseDate());
        updateDto.setDurationMinutes(110);
        updateDto.setGenre(Genre.SCI_FI);
        updateDto.setMainActorsCsv("Actor 1");

        MovieDTO updated = movieService.update(created.getId(), updateDto);

        assertEquals("Updated Title", updated.getTitle());
        assertEquals("New Director", updated.getDirector());
        assertEquals(Genre.SCI_FI, updated.getGenre());
        assertEquals(List.of("Actor 1"), updated.getMainActors());
    }

    @Test
    void shouldSearchMovies() {
        CreateMovieDTO dto1 = new CreateMovieDTO();
        dto1.setTitle("Alpha");
        dto1.setDescription("Description Alpha");
        dto1.setDirector("Director A");
        dto1.setReleaseDate(LocalDate.now());
        dto1.setDurationMinutes(100);
        dto1.setGenre(Genre.ACTION);
        movieService.create(dto1);

        CreateMovieDTO dto2 = new CreateMovieDTO();
        dto2.setTitle("Beta");
        dto2.setDescription("Description Beta");
        dto2.setDirector("Director B");
        dto2.setReleaseDate(LocalDate.now());
        dto2.setDurationMinutes(200);
        dto2.setGenre(Genre.COMEDY);
        movieService.create(dto2);

        MovieSearchDTO search = new MovieSearchDTO();
        search.setQ("Alpha");
        var result = movieService.getAll(search, org.springframework.data.domain.PageRequest.of(0, 10));
        assertEquals(1, result.getTotalElements());
        assertEquals("Alpha", result.getContent().get(0).getTitle());

        search.setQ(null);
        search.setGenre(Genre.COMEDY);
        result = movieService.getAll(search, org.springframework.data.domain.PageRequest.of(0, 10));
        assertEquals(1, result.getTotalElements());
        assertEquals("Beta", result.getContent().get(0).getTitle());

        search.setGenre(null);
        search.setMinDuration(150);
        result = movieService.getAll(search, org.springframework.data.domain.PageRequest.of(0, 10));
        assertEquals(1, result.getTotalElements());
        assertEquals("Beta", result.getContent().get(0).getTitle());
    }

    @Test
    void delete_shouldThrowIfNotFound() {
        assertThrows(ResourceNotFoundException.class, () -> movieService.delete(999L));
    }
}