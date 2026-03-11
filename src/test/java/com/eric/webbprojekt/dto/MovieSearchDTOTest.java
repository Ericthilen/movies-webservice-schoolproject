package com.eric.webbprojekt.dto;

import com.eric.webbprojekt.entity.Genre;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MovieSearchDTOTest {

    @Test
    void testConstructorAndGetters() {
        MovieSearchDTO dto = new MovieSearchDTO("query", Genre.ACTION, 90, 120);
        assertEquals("query", dto.getQ());
        assertEquals(Genre.ACTION, dto.getGenre());
        assertEquals(90, dto.getMinDuration());
        assertEquals(120, dto.getMaxDuration());
    }

    @Test
    void testSetters() {
        MovieSearchDTO dto = new MovieSearchDTO();
        dto.setQ("search");
        dto.setGenre(Genre.COMEDY);
        dto.setMinDuration(60);
        dto.setMaxDuration(180);

        assertEquals("search", dto.getQ());
        assertEquals(Genre.COMEDY, dto.getGenre());
        assertEquals(60, dto.getMinDuration());
        assertEquals(180, dto.getMaxDuration());
    }

    @Test
    void testIsDurationRangeValid() {
        MovieSearchDTO dto = new MovieSearchDTO();
        
        // Both null
        assertTrue(dto.isDurationRangeValid());

        // Only min
        dto.setMinDuration(100);
        assertTrue(dto.isDurationRangeValid());

        // Only max
        dto.setMinDuration(null);
        dto.setMaxDuration(100);
        assertTrue(dto.isDurationRangeValid());

        // Valid range
        dto.setMinDuration(80);
        dto.setMaxDuration(120);
        assertTrue(dto.isDurationRangeValid());

        // Equal range
        dto.setMinDuration(100);
        dto.setMaxDuration(100);
        assertTrue(dto.isDurationRangeValid());

        // Invalid range
        dto.setMinDuration(120);
        dto.setMaxDuration(80);
        assertFalse(dto.isDurationRangeValid());
    }
}
