package com.eric.webbprojekt.dto;

import com.eric.webbprojekt.entity.Genre;
import jakarta.validation.constraints.AssertTrue;

public class MovieSearchDTO {

    private String q;
    private Genre genre;
    private Integer minDuration;
    private Integer maxDuration;

    public MovieSearchDTO() {
    }

    public MovieSearchDTO(String q, Genre genre, Integer minDuration, Integer maxDuration) {
        this.q = q;
        this.genre = genre;
        this.minDuration = minDuration;
        this.maxDuration = maxDuration;
    }

    public String getQ() {
        return q;
    }

    public void setQ(String q) {
        this.q = q;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public Integer getMinDuration() {
        return minDuration;
    }

    public void setMinDuration(Integer minDuration) {
        this.minDuration = minDuration;
    }

    public Integer getMaxDuration() {
        return maxDuration;
    }

    public void setMaxDuration(Integer maxDuration) {
        this.maxDuration = maxDuration;
    }

    @AssertTrue(message = "Min duration must be less than or equal to max duration")
    public boolean isDurationRangeValid() {
        if (minDuration == null || maxDuration == null) {
            return true;
        }
        return minDuration <= maxDuration;
    }
}