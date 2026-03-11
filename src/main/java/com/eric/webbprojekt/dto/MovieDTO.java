package com.eric.webbprojekt.dto;

import com.eric.webbprojekt.entity.Genre;

import java.time.LocalDate;
import java.util.List;

public class MovieDTO {
    private Long id;
    private String title;
    private String director;
    private LocalDate releaseDate;
    private Integer durationMinutes;
    private Genre genre;
    private List<String> mainActors;

    public MovieDTO() {}

    public MovieDTO(Long id, String title, String director, LocalDate releaseDate, Integer durationMinutes, Genre genre, List<String> mainActors) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.releaseDate = releaseDate;
        this.durationMinutes = durationMinutes;
        this.genre = genre;
        this.mainActors = mainActors;
    }

    public static MovieDTOBuilder builder() {
        return new MovieDTOBuilder();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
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
    public List<String> getMainActors() { return mainActors; }
    public void setMainActors(List<String> mainActors) { this.mainActors = mainActors; }

    public static class MovieDTOBuilder {
        private Long id;
        private String title;
        private String director;
        private LocalDate releaseDate;
        private Integer durationMinutes;
        private Genre genre;
        private List<String> mainActors;

        public MovieDTOBuilder id(Long id) { this.id = id; return this; }
        public MovieDTOBuilder title(String title) { this.title = title; return this; }
        public MovieDTOBuilder director(String director) { this.director = director; return this; }
        public MovieDTOBuilder releaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; return this; }
        public MovieDTOBuilder durationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; return this; }
        public MovieDTOBuilder genre(Genre genre) { this.genre = genre; return this; }
        public MovieDTOBuilder mainActors(List<String> mainActors) { this.mainActors = mainActors; return this; }
        public MovieDTO build() {
            return new MovieDTO(id, title, director, releaseDate, durationMinutes, genre, mainActors);
        }
    }
}
