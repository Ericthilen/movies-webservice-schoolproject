package com.eric.webbprojekt.dto;

import com.eric.webbprojekt.entity.Genre;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class CreateMovieDTOTest {

    @Test
    void testConstructorAndGetters() {
        LocalDate date = LocalDate.of(2020, 1, 1);
        CreateMovieDTO dto = new CreateMovieDTO("Inception", "Nolan", date, 148, Genre.SCI_FI, "Leo, Tom");

        assertEquals("Inception", dto.getTitle());
        assertEquals("Nolan", dto.getDirector());
        assertEquals(date, dto.getReleaseDate());
        assertEquals(148, dto.getDurationMinutes());
        assertEquals(Genre.SCI_FI, dto.getGenre());
        assertEquals("Leo, Tom", dto.getMainActorsCsv());
    }

    @Test
    void testSetters() {
        CreateMovieDTO dto = new CreateMovieDTO();
        LocalDate date = LocalDate.of(2020, 1, 1);

        dto.setTitle("Title");
        dto.setDirector("Director");
        dto.setReleaseDate(date);
        dto.setDurationMinutes(120);
        dto.setGenre(Genre.ACTION);
        dto.setMainActorsCsv("Actor");

        assertEquals("Title", dto.getTitle());
        assertEquals("Director", dto.getDirector());
        assertEquals(date, dto.getReleaseDate());
        assertEquals(120, dto.getDurationMinutes());
        assertEquals(Genre.ACTION, dto.getGenre());
        assertEquals("Actor", dto.getMainActorsCsv());
    }

    @Test
    void testBuilder() {
        LocalDate date = LocalDate.of(2020, 1, 1);
        CreateMovieDTO dto = CreateMovieDTO.builder()
                .title("Inception")
                .director("Nolan")
                .releaseDate(date)
                .durationMinutes(148)
                .genre(Genre.SCI_FI)
                .mainActorsCsv("Leo, Tom")
                .build();

        assertNotNull(dto);
        assertEquals("Inception", dto.getTitle());
        assertEquals("Nolan", dto.getDirector());
        assertEquals(date, dto.getReleaseDate());
        assertEquals(148, dto.getDurationMinutes());
        assertEquals(Genre.SCI_FI, dto.getGenre());
        assertEquals("Leo, Tom", dto.getMainActorsCsv());
    }
}
