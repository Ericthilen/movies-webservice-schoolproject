package com.eric.webbprojekt.service;

import com.eric.webbprojekt.dto.CreateMovieDTO;
import com.eric.webbprojekt.dto.MovieDTO;
import com.eric.webbprojekt.dto.MovieSearchDTO;
import com.eric.webbprojekt.dto.UpdateMovieDTO;
import com.eric.webbprojekt.entity.Movie;
import com.eric.webbprojekt.exception.ResourceNotFoundException;
import com.eric.webbprojekt.mapper.MovieMapper;
import com.eric.webbprojekt.repository.MovieRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;
    private final TmdbService tmdbService;

    public MovieService(MovieRepository movieRepository, MovieMapper movieMapper, TmdbService tmdbService) {
        this.movieRepository = movieRepository;
        this.movieMapper = movieMapper;
        this.tmdbService = tmdbService;
    }

    public Page<MovieDTO> getAll(MovieSearchDTO search, Pageable pageable) {
        String q = search.getQ();
        if (q != null && q.isBlank()) {
            q = null;
        }

        return movieRepository.search(
                q,
                search.getGenre(),
                search.getMinDuration(),
                search.getMaxDuration(),
                pageable
        ).map(movieMapper::toDTO);
    }

    public MovieDTO getById(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + id));
        return movieMapper.toDTO(movie);
    }

    public UpdateMovieDTO getUpdateDTOById(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + id));
        return movieMapper.toUpdateDTO(movie);
    }

    public MovieDTO create(CreateMovieDTO dto) {
        Movie movie = movieMapper.toEntity(dto);

        if (dto.getCoverImageUrl() == null || dto.getCoverImageUrl().isBlank()) {
            movie.setCoverImageUrl(tmdbService.findPosterUrl(dto.getTitle()));
        }

        Movie savedMovie = movieRepository.save(movie);
        return movieMapper.toDTO(savedMovie);
    }

    public MovieDTO update(Long id, UpdateMovieDTO dto) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + id));

        movieMapper.updateEntity(movie, dto);

        if (dto.getCoverImageUrl() == null || dto.getCoverImageUrl().isBlank()) {
            movie.setCoverImageUrl(tmdbService.findPosterUrl(dto.getTitle()));
        }

        Movie savedMovie = movieRepository.save(movie);
        return movieMapper.toDTO(savedMovie);
    }

    public void delete(Long id) {
        if (!movieRepository.existsById(id)) {
            throw new ResourceNotFoundException("Movie not found with id: " + id);
        }

        movieRepository.deleteById(id);
    }
}