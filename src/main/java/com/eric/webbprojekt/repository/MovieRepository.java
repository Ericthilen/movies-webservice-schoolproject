package com.eric.webbprojekt.repository;

import com.eric.webbprojekt.entity.Genre;
import com.eric.webbprojekt.entity.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends ListCrudRepository<Movie, Long> {

    @Query("""
            SELECT m FROM Movie m
            WHERE (:q IS NULL OR LOWER(m.title) LIKE LOWER(CONCAT('%', :q, '%'))
               OR LOWER(m.director) LIKE LOWER(CONCAT('%', :q, '%')))
              AND (:genre IS NULL OR m.genre = :genre)
              AND (:minDuration IS NULL OR m.durationMinutes >= :minDuration)
              AND (:maxDuration IS NULL OR m.durationMinutes <= :maxDuration)
            """)
    Page<Movie> search(@Param("q") String q,
                       @Param("genre") Genre genre,
                       @Param("minDuration") Integer minDuration,
                       @Param("maxDuration") Integer maxDuration,
                       Pageable pageable);
}