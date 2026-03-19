package com.moviebooking.movie_booking_system.config;

import com.moviebooking.movie_booking_system.entity.Movie;
import com.moviebooking.movie_booking_system.entity.Theatre;
import com.moviebooking.movie_booking_system.entity.Show;
import com.moviebooking.movie_booking_system.repository.MovieRepository;
import com.moviebooking.movie_booking_system.repository.TheatreRepository;
import com.moviebooking.movie_booking_system.repository.ShowRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class DataLoader {

    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;
    private final ShowRepository showRepository;

    public DataLoader(MovieRepository movieRepository,
                      TheatreRepository theatreRepository,
                      ShowRepository showRepository) {
        this.movieRepository = movieRepository;
        this.theatreRepository = theatreRepository;
        this.showRepository = showRepository;
    }

    @Bean
    public CommandLineRunner loadData() {
        return args -> {

            // Movie
            Movie movie = new Movie();
            movie.setName("Avengers");
            movie.setLanguage("English");
            movie.setGenre("Action");
            movieRepository.save(movie);

            // Theatre
            Theatre theatre = new Theatre();
            theatre.setName("PVR");
            theatre.setCity("Bangalore");
            theatreRepository.save(theatre);

            // Show
            Show show = new Show();
            show.setMovie(movie);
            show.setTheatre(theatre);

            show.setShowTime(LocalDateTime.of(2026, 3, 20, 14, 0));

            show.setPrice(200);
            showRepository.save(show);

            System.out.println("✅ Data Loaded Successfully");
        };
    }
}