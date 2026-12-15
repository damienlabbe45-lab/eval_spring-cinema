package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@IdClass(MovieScheduleId.class)
public class MovieSchedule {

    @Id
    @ManyToOne(optional = false)
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    @Id
    @ManyToOne(optional = false)
    @JoinColumn(name = "movie_theater_id", nullable = false)
    private MovieTheater movieTheater;

    @Id
    @NotNull
    @Column(nullable = false)
    private LocalDateTime schedule;

    public MovieSchedule() {
    }

    public MovieSchedule(Movie movie, MovieTheater movieTheater, LocalDateTime schedule) {
        this.movie = movie;
        this.movieTheater = movieTheater;
        this.schedule = schedule;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public MovieTheater getMovieTheater() {
        return movieTheater;
    }

    public void setMovieTheater(MovieTheater movieTheater) {
        this.movieTheater = movieTheater;
    }

    public LocalDateTime getSchedule() {
        return schedule;
    }

    public void setSchedule(LocalDateTime schedule) {
        this.schedule = schedule;
    }
}
