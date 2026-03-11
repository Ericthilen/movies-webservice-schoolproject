package com.eric.webbprojekt.dto;

import com.eric.webbprojekt.entity.Genre;
import com.eric.webbprojekt.validation.MaxActorsCsv;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class UpdateMovieDTO {
    @NotBlank
    private String title;

    @NotBlank
    private String director;

    @NotNull
    private LocalDate releaseDate;

    @NotNull
    @Min(1)
    private Integer durationMinutes;

    @NotNull
    private Genre genre;

    @MaxActorsCsv(max = 10)
    private String mainActorsCsv;

    public UpdateMovieDTO() {}
    public UpdateMovieDTO(String title, String director, LocalDate releaseDate, Integer durationMinutes, Genre genre, String mainActorsCsv) {
        this.title = title;
        this.director = director;
        this.releaseDate = releaseDate;
        this.durationMinutes = durationMinutes;
        this.genre = genre;
        this.mainActorsCsv = mainActorsCsv;
    }

    public static UpdateMovieDTOBuilder builder() {
        return new UpdateMovieDTOBuilder();
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }
    public LocalDate getReleaseDate() { return releaseDate; }
    public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }
    public Integer getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; }
    public Genre getGenre() { return genre; }
    public void setGenre(Genre genre) { this.genre = genre; }
    public String getMainActorsCsv() { return mainActorsCsv; }
    public void setMainActorsCsv(String mainActorsCsv) { this.mainActorsCsv = mainActorsCsv; }

    public static class UpdateMovieDTOBuilder {
        private String title;
        private String director;
        private LocalDate releaseDate;
        private Integer durationMinutes;
        private Genre genre;
        private String mainActorsCsv;

        public UpdateMovieDTOBuilder title(String title) { this.title = title; return this; }
        public UpdateMovieDTOBuilder director(String director) { this.director = director; return this; }
        public UpdateMovieDTOBuilder releaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; return this; }
        public UpdateMovieDTOBuilder durationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; return this; }
        public UpdateMovieDTOBuilder genre(Genre genre) { this.genre = genre; return this; }
        public UpdateMovieDTOBuilder mainActorsCsv(String mainActorsCsv) { this.mainActorsCsv = mainActorsCsv; return this; }
        public UpdateMovieDTO build() {
            return new UpdateMovieDTO(title, director, releaseDate, durationMinutes, genre, mainActorsCsv);
        }
    }
}
