package com.eric.webbprojekt.bootstrap;

import com.eric.webbprojekt.entity.Genre;
import com.eric.webbprojekt.entity.Movie;
import com.eric.webbprojekt.repository.MovieRepository;
import com.eric.webbprojekt.service.TmdbService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class DataInitializer implements CommandLineRunner {

    private final MovieRepository movieRepository;
    private final TmdbService tmdbService;
    private final Random random = new Random();

    public DataInitializer(MovieRepository movieRepository, TmdbService tmdbService) {
        this.movieRepository = movieRepository;
        this.tmdbService = tmdbService;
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

        String[] actorsPool = {
                "Leonardo DiCaprio", "Joseph Gordon-Levitt", "Ellen Page", "Keanu Reeves", "Laurence Fishburne",
                "Carrie-Anne Moss", "Matthew McConaughey", "Anne Hathaway", "Jessica Chastain", "Christian Bale",
                "Heath Ledger", "Morgan Freeman", "John Travolta", "Samuel L. Jackson", "Uma Thurman",
                "Brad Pitt", "Edward Norton", "Tom Hanks", "Robin Wright", "Tim Robbins", "Al Pacino",
                "Robert De Niro", "Marlon Brando", "Jodie Foster", "Anthony Hopkins", "Russell Crowe",
                "Joaquin Phoenix", "Kate Winslet", "Sam Neill", "Laura Dern", "Jeff Goldblum",
                "Harrison Ford", "Mark Hamill", "Carrie Fisher", "Ryan Gosling", "Jim Carrey",
                "Kate Winslet", "Amy Adams", "Timothée Chalamet", "Zendaya", "Scarlett Johansson",
                "Song Kang-ho", "Bill Murray", "Jamie Foxx", "Christoph Waltz", "Matt Damon",
                "Frances McDormand", "Emma Stone", "Sigourney Weaver", "Kurt Russell"
        };

        Genre[] genres = Genre.values();

        for (int i = 0; i < 50; i++) {
            String title = (i < titles.length) ? titles[i] : "Movie " + (i + 1);
            String director = directors[random.nextInt(directors.length)];
            Genre genre = genres[random.nextInt(genres.length)];
            int duration = 90 + random.nextInt(90);
            LocalDate releaseDate = LocalDate.now()
                    .minusYears(random.nextInt(40))
                    .minusMonths(random.nextInt(12))
                    .minusDays(random.nextInt(28));

            String actor1 = actorsPool[random.nextInt(actorsPool.length)];
            String actor2 = actorsPool[random.nextInt(actorsPool.length)];
            while (actor1.equals(actor2)) {
                actor2 = actorsPool[random.nextInt(actorsPool.length)];
            }

            List<String> actors = List.of(actor1, actor2);

            Movie movie = Movie.builder()
                    .title(title)
                    .description("A movie called " + title + " directed by " + director)
                    .director(director)
                    .genre(genre)
                    .durationMinutes(duration)
                    .releaseDate(releaseDate)
                    .mainActors(actors)
                    .coverImageUrl(tmdbService.findPosterUrl(title))
                    .build();

            movies.add(movie);
        }

        movieRepository.saveAll(movies);
        System.out.println("Laddade 50 filmer till databasen.");
    }
}