package com.eric.webbprojekt.dto;

import com.eric.webbprojekt.entity.Genre;
import com.eric.webbprojekt.validation.MaxActorsCsv;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class CreateMovieDTO {

    @NotBlank
    private String title;

    @NotBlank
    private String description;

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

    private String coverImageUrl;

    public CreateMovieDTO() {
    }

    public CreateMovieDTO(String title, String description, String director, LocalDate releaseDate, Integer durationMinutes, Genre genre, String mainActorsCsv, String coverImageUrl) {
        this.title = title;
        this.description = description;
        this.director = director;
        this.releaseDate = releaseDate;
        this.durationMinutes = durationMinutes;
        this.genre = genre;
        this.mainActorsCsv = mainActorsCsv;
        this.coverImageUrl = coverImageUrl;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public String getMainActorsCsv() {
        return mainActorsCsv;
    }

    public void setMainActorsCsv(String mainActorsCsv) {
        this.mainActorsCsv = mainActorsCsv;
    }

    public String getCoverImageUrl() {
        return coverImageUrl;
    }

    public void setCoverImageUrl(String coverImageUrl) {
        this.coverImageUrl = coverImageUrl;
    }

    public static CreateMovieDTOBuilder builder() {
        return new CreateMovieDTOBuilder();
    }

    public static class CreateMovieDTOBuilder {
        private String title;
        private String description;
        private String director;
        private LocalDate releaseDate;
        private Integer durationMinutes;
        private Genre genre;
        private String mainActorsCsv;
        private String coverImageUrl;

        public CreateMovieDTOBuilder title(String title) {
            this.title = title;
            return this;
        }

        public CreateMovieDTOBuilder description(String description) {
            this.description = description;
            return this;
        }

        public CreateMovieDTOBuilder director(String director) {
            this.director = director;
            return this;
        }

        public CreateMovieDTOBuilder releaseDate(LocalDate releaseDate) {
            this.releaseDate = releaseDate;
            return this;
        }

        public CreateMovieDTOBuilder durationMinutes(Integer durationMinutes) {
            this.durationMinutes = durationMinutes;
            return this;
        }

        public CreateMovieDTOBuilder genre(Genre genre) {
            this.genre = genre;
            return this;
        }

        public CreateMovieDTOBuilder mainActorsCsv(String mainActorsCsv) {
            this.mainActorsCsv = mainActorsCsv;
            return this;
        }

        public CreateMovieDTOBuilder coverImageUrl(String coverImageUrl) {
            this.coverImageUrl = coverImageUrl;
            return this;
        }

        public CreateMovieDTO build() {
            return new CreateMovieDTO(title, description, director, releaseDate, durationMinutes, genre, mainActorsCsv, coverImageUrl);
        }
    }
}