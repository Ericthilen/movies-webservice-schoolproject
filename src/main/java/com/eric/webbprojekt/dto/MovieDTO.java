package com.eric.webbprojekt.dto;

import com.eric.webbprojekt.entity.Genre;

import java.time.LocalDate;
import java.util.List;

public class MovieDTO {

    private Long id;
    private String title;
    private String description;
    private String director;
    private LocalDate releaseDate;
    private Integer durationMinutes;
    private Genre genre;
    private List<String> mainActors;
    private String coverImageUrl;

    public MovieDTO() {
    }

    public MovieDTO(Long id, String title, String description, String director, LocalDate releaseDate, Integer durationMinutes, Genre genre, List<String> mainActors, String coverImageUrl) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.director = director;
        this.releaseDate = releaseDate;
        this.durationMinutes = durationMinutes;
        this.genre = genre;
        this.mainActors = mainActors;
        this.coverImageUrl = coverImageUrl;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public List<String> getMainActors() {
        return mainActors;
    }

    public void setMainActors(List<String> mainActors) {
        this.mainActors = mainActors;
    }

    public String getCoverImageUrl() {
        return coverImageUrl;
    }

    public void setCoverImageUrl(String coverImageUrl) {
        this.coverImageUrl = coverImageUrl;
    }

    public static MovieDTOBuilder builder() {
        return new MovieDTOBuilder();
    }

    public static class MovieDTOBuilder {
        private Long id;
        private String title;
        private String description;
        private String director;
        private LocalDate releaseDate;
        private Integer durationMinutes;
        private Genre genre;
        private List<String> mainActors;
        private String coverImageUrl;

        public MovieDTOBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public MovieDTOBuilder title(String title) {
            this.title = title;
            return this;
        }

        public MovieDTOBuilder description(String description) {
            this.description = description;
            return this;
        }

        public MovieDTOBuilder director(String director) {
            this.director = director;
            return this;
        }

        public MovieDTOBuilder releaseDate(LocalDate releaseDate) {
            this.releaseDate = releaseDate;
            return this;
        }

        public MovieDTOBuilder durationMinutes(Integer durationMinutes) {
            this.durationMinutes = durationMinutes;
            return this;
        }

        public MovieDTOBuilder genre(Genre genre) {
            this.genre = genre;
            return this;
        }

        public MovieDTOBuilder mainActors(List<String> mainActors) {
            this.mainActors = mainActors;
            return this;
        }

        public MovieDTOBuilder coverImageUrl(String coverImageUrl) {
            this.coverImageUrl = coverImageUrl;
            return this;
        }

        public MovieDTO build() {
            return new MovieDTO(id, title, description, director, releaseDate, durationMinutes, genre, mainActors, coverImageUrl);
        }
    }
}