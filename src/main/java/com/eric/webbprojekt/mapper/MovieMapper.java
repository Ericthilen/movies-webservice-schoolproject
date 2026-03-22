package com.eric.webbprojekt.mapper;

import com.eric.webbprojekt.dto.CreateMovieDTO;
import com.eric.webbprojekt.dto.MovieDTO;
import com.eric.webbprojekt.dto.UpdateMovieDTO;
import com.eric.webbprojekt.entity.Movie;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class MovieMapper {

    public MovieDTO toDTO(Movie movie) {
        if (movie == null) {
            return null;
        }

        return MovieDTO.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .description(movie.getDescription())
                .director(movie.getDirector())
                .releaseDate(movie.getReleaseDate())
                .durationMinutes(movie.getDurationMinutes())
                .genre(movie.getGenre())
                .mainActors(movie.getMainActors())
                .coverImageUrl(movie.getCoverImageUrl())
                .build();
    }

    public Movie toEntity(CreateMovieDTO dto) {
        if (dto == null) {
            return null;
        }

        return Movie.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .director(dto.getDirector())
                .releaseDate(dto.getReleaseDate())
                .durationMinutes(dto.getDurationMinutes())
                .genre(dto.getGenre())
                .mainActors(csvToList(dto.getMainActorsCsv()))
                .coverImageUrl(dto.getCoverImageUrl())
                .build();
    }

    public void updateEntity(Movie movie, UpdateMovieDTO dto) {
        if (movie == null || dto == null) {
            return;
        }

        movie.setTitle(dto.getTitle());
        movie.setDescription(dto.getDescription());
        movie.setDirector(dto.getDirector());
        movie.setReleaseDate(dto.getReleaseDate());
        movie.setDurationMinutes(dto.getDurationMinutes());
        movie.setGenre(dto.getGenre());
        movie.setMainActors(csvToList(dto.getMainActorsCsv()));
        movie.setCoverImageUrl(dto.getCoverImageUrl());
    }

    public UpdateMovieDTO toUpdateDTO(Movie movie) {
        if (movie == null) {
            return null;
        }

        return UpdateMovieDTO.builder()
                .title(movie.getTitle())
                .description(movie.getDescription())
                .director(movie.getDirector())
                .releaseDate(movie.getReleaseDate())
                .durationMinutes(movie.getDurationMinutes())
                .genre(movie.getGenre())
                .mainActorsCsv(listToCsv(movie.getMainActors()))
                .coverImageUrl(movie.getCoverImageUrl())
                .build();
    }

    private List<String> csvToList(String csv) {
        if (csv == null || csv.isBlank()) {
            return List.of();
        }

        return Arrays.stream(csv.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }

    private String listToCsv(List<String> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }

        return String.join(", ", list);
    }
}