package entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@IdClass(MovieSchedule.class)
public class MovieSchedule implements Serializable {

    private LocalDate schedule;

    @Id
    @ManyToOne(optional = false)
    @JoinColumn(name = "movie_theaters_movie_theater_id", nullable = false)
    private MovieTheater movieTheaters;

    @Id
    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    private Movie movies;

    public MovieTheater getMovieTheaters() {
        return movieTheaters;
    }

    public void setMovieTheaters(MovieTheater movieTheaters) {
        this.movieTheaters = movieTheaters;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MovieSchedule that = (MovieSchedule) o;
        return Objects.equals(movieTheaters, that.movieTheaters) && Objects.equals(movies, that.movies);
    }

    @Override
    public int hashCode() {
        return Objects.hash(movieTheaters, movies);
    }

    public MovieSchedule() {
    }

    public LocalDate getSchedule() {
        return schedule;
    }
    public void setSchedule(LocalDate schedule) {
        this.schedule = schedule;
    }

    public MovieTheater getMovieTheater() {
        return movieTheaters;
    }

    public void setMovieTheater(MovieTheater movieTheater) {
        this.movieTheaters = movieTheater;
    }


    public Movie getMovies() {
        return movies;
    }
    public void setMovies(Movie movies) {
        this.movies = movies;
    }

    public MovieSchedule(LocalDate schedule, MovieTheater movieTheater, Movie movies) {
        setSchedule(schedule);
        setMovieTheater(movieTheater);
        setMovies(movies);
    }
}
