package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * Entité représentant une séance de projection d'un {@link Movie} dans une salle
 * {@link MovieTheater} à un horaire {@code schedule}.
 * Sa clé primaire composée est définie par {@link MovieScheduleId}.
 */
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

    /**
     * Constructeur par défaut requis par JPA.
     */
    public MovieSchedule() {
    }

    /**
     * Construit une séance pour un film, une salle et un horaire donnés.
     *
     * @param movie        film projeté
     * @param movieTheater salle de projection
     * @param schedule     date et heure de la séance
     */
    public MovieSchedule(Movie movie, MovieTheater movieTheater, LocalDateTime schedule) {
        this.movie = movie;
        this.movieTheater = movieTheater;
        this.schedule = schedule;
    }

    /**
     * Retourne le film associé à la séance.
     *
     * @return entité {@link Movie}
     */
    public Movie getMovie() {
        return movie;
    }

    /**
     * Définit le film associé à la séance.
     *
     * @param movie entité {@link Movie}
     */
    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    /**
     * Retourne la salle associée à la séance.
     *
     * @return entité {@link MovieTheater}
     */
    public MovieTheater getMovieTheater() {
        return movieTheater;
    }

    /**
     * Définit la salle associée à la séance.
     *
     * @param movieTheater entité {@link MovieTheater}
     */
    public void setMovieTheater(MovieTheater movieTheater) {
        this.movieTheater = movieTheater;
    }

    /**
     * Retourne la date et l'heure programmées pour la séance.
     *
     * @return horaire de la séance
     */
    public LocalDateTime getSchedule() {
        return schedule;
    }

    /**
     * Définit la date et l'heure programmées pour la séance.
     *
     * @param schedule horaire de la séance
     */
    public void setSchedule(LocalDateTime schedule) {
        this.schedule = schedule;
    }
}