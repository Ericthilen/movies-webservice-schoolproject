package com.eric.webbprojekt.mapper;

import com.eric.webbprojekt.dto.CreateMovieDTO;
import com.eric.webbprojekt.dto.MovieDTO;
import com.eric.webbprojekt.dto.UpdateMovieDTO;
import com.eric.webbprojekt.entity.Genre;
import com.eric.webbprojekt.entity.Movie;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MovieMapperTest {

    private final MovieMapper movieMapper = new MovieMapper();

    @Test
    void toEntity_shouldMapAllFields() {
        CreateMovieDTO dto = new CreateMovieDTO();
        dto.setTitle("Title");
        dto.setDescription("Description");
        dto.setReleaseDate(LocalDate.of(2020, 1, 1));
        dto.setDirector("Director");
        dto.setDurationMinutes(120);
        dto.setGenre(Genre.ACTION);
        dto.setMainActorsCsv("Actor 1, Actor 2");

        Movie entity = movieMapper.toEntity(dto);

        assertEquals(dto.getTitle(), entity.getTitle());
        assertEquals(dto.getReleaseDate(), entity.getReleaseDate());
        assertEquals(dto.getDirector(), entity.getDirector());
        assertEquals(dto.getDurationMinutes(), entity.getDurationMinutes());
        assertEquals(dto.getGenre(), entity.getGenre());
        assertEquals(List.of("Actor 1", "Actor 2"), entity.getMainActors());
    }

    @Test
    void updateEntity_shouldUpdateAllFields() {
        Movie entity = new Movie();
        UpdateMovieDTO dto = new UpdateMovieDTO();
        dto.setTitle("New Title");
        dto.setDescription("New Description");
        dto.setReleaseDate(LocalDate.of(2021, 1, 1));
        dto.setDirector("New Director");
        dto.setDurationMinutes(130);
        dto.setGenre(Genre.COMEDY);
        dto.setMainActorsCsv("Actor 3");

        movieMapper.updateEntity(entity, dto);

        assertEquals(dto.getTitle(), entity.getTitle());
        assertEquals(dto.getReleaseDate(), entity.getReleaseDate());
        assertEquals(dto.getDirector(), entity.getDirector());
        assertEquals(dto.getDurationMinutes(), entity.getDurationMinutes());
        assertEquals(dto.getGenre(), entity.getGenre());
        assertEquals(List.of("Actor 3"), entity.getMainActors());
    }

    @Test
    void toDto_shouldMapAllFields() {
        Movie entity = new Movie();
        entity.setId(1L);
        entity.setTitle("Title");
        entity.setDescription("Description");
        entity.setReleaseDate(LocalDate.of(2020, 1, 1));
        entity.setDirector("Director");
        entity.setDurationMinutes(120);
        entity.setGenre(Genre.DRAMA);
        entity.setMainActors(List.of("Actor 1"));

        MovieDTO dto = movieMapper.toDTO(entity);

        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getTitle(), dto.getTitle());
        assertEquals(entity.getReleaseDate(), dto.getReleaseDate());
        assertEquals(entity.getDirector(), dto.getDirector());
        assertEquals(entity.getDurationMinutes(), dto.getDurationMinutes());
        assertEquals(entity.getGenre(), dto.getGenre());
        assertEquals(entity.getMainActors(), dto.getMainActors());
    }

    @Test
    void parseActors_shouldHandleEmptyAndBlankTokens() {
        CreateMovieDTO dto = new CreateMovieDTO();
        dto.setMainActorsCsv("Actor 1, , Actor 2, , ");

        Movie entity = movieMapper.toEntity(dto);

        assertEquals(List.of("Actor 1", "Actor 2"), entity.getMainActors());
    }

    @Test
    void parseActors_shouldHandleNullAndBlankString() {
        CreateMovieDTO dto = new CreateMovieDTO();
        dto.setMainActorsCsv(null);
        assertEquals(List.of(), movieMapper.toEntity(dto).getMainActors());

        dto.setMainActorsCsv(" ");
        assertEquals(List.of(), movieMapper.toEntity(dto).getMainActors());
    }
}