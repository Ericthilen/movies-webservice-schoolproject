package com.eric.webbprojekt.bootstrap;

import com.eric.webbprojekt.entity.Genre;
import com.eric.webbprojekt.entity.Movie;
import com.eric.webbprojekt.repository.MovieRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class DataInitializer implements CommandLineRunner {

    private final MovieRepository movieRepository;
    private final Random random = new Random();

    public DataInitializer(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Override
    public void run(String... args) {
        if (movieRepository.count() > 0) {
            return;
        }

        List<Movie> movies = new ArrayList<>();
        String[] titles = {
            "Inception", "The Matrix", "Interstellar", "The Dark Knight", "Pulp Fiction",
            "Fight Club", "Forrest Gump", "The Shawshank Redemption", "The Godfather", "The Silence of the Lambs",
            "Gladiator", "Titanic", "Jurassic Park", "Star Wars", "Blade Runner 2049",
            "The Truman Show", "Eternal Sunshine of the Spotless Mind", "Arrival", "Dune", "Seven",
            "Parasite", "The Prestige", "The Grand Budapest Hotel", "Django Unchained", "The Departed",
            "Goodfellas", "Shutter Island", "Whiplash", "La La Land", "The Wolf of Wall Street",
            "No Country for Old Men", "The Social Network", "Avatar", "Mad Max: Fury Road", "Logan",
            "Joker", "Coco", "The Lion King", "Spirited Away", "Toy Story",
            "Finding Nemo", "Up", "WALL-E", "Ratatouille", "The Incredibles",
            "Monsters, Inc.", "A Clockwork Orange", "Taxi Driver", "Alien", "The Thing"
        };

        String[] directors = {
            "Christopher Nolan", "The Wachowskis", "Quentin Tarantino", "David Fincher", "Robert Zemeckis",
            "Frank Darabont", "Francis Ford Coppola", "Jonathan Demme", "Ridley Scott", "James Cameron",
            "Steven Spielberg", "George Lucas", "Denis Villeneuve", "Peter Weir", "Michel Gondry",
            "David Fincher", "Bong Joon-ho", "Wes Anderson", "Martin Scorsese", "Damien Chazelle",
            "Joel & Ethan Coen", "George Miller", "James Mangold", "Todd Phillips", "Lee Unkrich",
            "Roger Allers", "Hayao Miyazaki", "John Lasseter", "Andrew Stanton", "Pete Docter",
            "Brad Bird", "Stanley Kubrick", "Martin Scorsese", "Ridley Scott", "John Carpenter"
        };

        Genre[] genres = Genre.values();

        for (int i = 0; i < 50; i++) {
            String title = (i < titles.length) ? titles[i] : "Movie " + (i + 1);
            String director = directors[random.nextInt(directors.length)];
            Genre genre = genres[random.nextInt(genres.length)];
            int duration = 90 + random.nextInt(90);
            LocalDate releaseDate = LocalDate.now().minusYears(random.nextInt(40)).minusMonths(random.nextInt(12)).minusDays(random.nextInt(28));
            
            List<String> actors = List.of("Actor " + (i * 2 + 1), "Actor " + (i * 2 + 2));

            Movie movie = Movie.builder()
                    .title(title)
                    .director(director)
                    .genre(genre)
                    .durationMinutes(duration)
                    .releaseDate(releaseDate)
                    .mainActors(actors)
                    .build();
            
            movies.add(movie);
        }

        movieRepository.saveAll(movies);
        System.out.println("Laddade 50 filmer till databasen.");
    }
}
