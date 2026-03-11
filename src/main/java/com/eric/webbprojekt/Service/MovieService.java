package com.eric.webbprojekt.Service;

import com.eric.webbprojekt.dto.CreateMovieDTO;
import com.eric.webbprojekt.dto.MovieDTO;
import com.eric.webbprojekt.dto.MovieSearchDTO;
import com.eric.webbprojekt.dto.UpdateMovieDTO;
import com.eric.webbprojekt.entity.Movie;
import com.eric.webbprojekt.exception.ResourceNotFoundException;
import com.eric.webbprojekt.mapper.MovieMapper;
import com.eric.webbprojekt.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    public MovieService(MovieRepository movieRepository, MovieMapper movieMapper) {
        this.movieRepository = movieRepository;
        this.movieMapper = movieMapper;
    }

    @Transactional(readOnly = true)
    public Page<MovieDTO> getAll(MovieSearchDTO search, Pageable pageable) {
        return movieRepository.search(
                search.getQ(),
                search.getGenre(),
                search.getMinDuration(),
                search.getMaxDuration(),
                pageable
        ).map(movieMapper::toDTO);
    }

    @Transactional(readOnly = true)
    public MovieDTO getById(Long id) {
        return movieRepository.findById(id)
                .map(movieMapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public UpdateMovieDTO getUpdateDTOById(Long id) {
        return movieRepository.findById(id)
                .map(movieMapper::toUpdateDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + id));
    }

    @Transactional
    public MovieDTO create(CreateMovieDTO dto) {
        Movie movie = movieMapper.toEntity(dto);
        return movieMapper.toDTO(movieRepository.save(movie));
    }

    @Transactional
    public MovieDTO update(Long id, UpdateMovieDTO dto) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + id));
        movieMapper.updateEntity(movie, dto);
        return movieMapper.toDTO(movieRepository.save(movie));
    }

    @Transactional
    public void delete(Long id) {
        if (!movieRepository.existsById(id)) {
            throw new ResourceNotFoundException("Movie not found with id: " + id);
        }
        movieRepository.deleteById(id);
    }
}
