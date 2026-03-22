package com.eric.webbprojekt.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class TmdbService {

    private final RestClient restClient;
    private final String imageBaseUrl;

    public TmdbService(
            @Value("${tmdb.api.token:}") String token,
            @Value("${tmdb.image.base-url:https://image.tmdb.org/t/p/w500}") String imageBaseUrl
    ) {
        this.imageBaseUrl = imageBaseUrl;

        this.restClient = RestClient.builder()
                .baseUrl("https://api.themoviedb.org/3")
                .defaultHeader("Authorization", "Bearer " + token)
                .defaultHeader("accept", "application/json")
                .build();
    }

    public String findPosterUrl(String title) {
        if (title == null || title.isBlank()) {
            return null;
        }

        try {
            Map response = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/search/movie")
                            .queryParam("query", title)
                            .build())
                    .retrieve()
                    .body(Map.class);

            if (response != null) {
                List results = (List) response.get("results");
                if (results != null && !results.isEmpty()) {
                    Map firstMovie = (Map) results.get(0);
                    String posterPath = (String) firstMovie.get("poster_path");

                    if (posterPath != null && !posterPath.isBlank()) {
                        return imageBaseUrl + posterPath;
                    }
                }
            }
        } catch (Exception e) {
            // Ignorera fel och använd fallback nedan
        }

        // Fallback till en "snygg" och tillåten bild från Lorem Flickr
        // Keyword 'movie' och 'poster' ger oftast något som ser ut som ett filmomslag
        return "https://loremflickr.com/400/600/movie,poster?lock=" + title.hashCode();
    }
}