package entities;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class MovieScheduleId implements Serializable {

    private Long movie;
    private Long movieTheater;
    private LocalDateTime schedule;

    public MovieScheduleId() {
    }

    public MovieScheduleId(Long movie, Long movieTheater, LocalDateTime schedule) {
        this.movie = movie;
        this.movieTheater = movieTheater;
        this.schedule = schedule;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MovieScheduleId that)) return false;
        return Objects.equals(movie, that.movie)
                && Objects.equals(movieTheater, that.movieTheater)
                && Objects.equals(schedule, that.schedule);
    }

    @Override
    public int hashCode() {
        return Objects.hash(movie, movieTheater, schedule);
    }
}
