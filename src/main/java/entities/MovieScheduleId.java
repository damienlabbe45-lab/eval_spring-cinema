package entities;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Classe d'identifiant composite pour {@link MovieSchedule}, associant l'identifiant du film,
 * l'identifiant de la salle et l'horaire de la séance.
 */
public class MovieScheduleId implements Serializable {

    private Long movie;
    private Long movieTheater;
    private LocalDateTime schedule;

    /**
     * Constructeur par défaut requis par JPA.
     */
    public MovieScheduleId() {
    }

    /**
     * Construit un identifiant composite de séance.
     *
     * @param movie        identifiant du film
     * @param movieTheater identifiant de la salle
     * @param schedule     horaire de la séance
     */
    public MovieScheduleId(Long movie, Long movieTheater, LocalDateTime schedule) {
        this.movie = movie;
        this.movieTheater = movieTheater;
        this.schedule = schedule;
    }

    /**
     * Compare cet identifiant composite à un autre objet.
     *
     * @param o objet à comparer
     * @return {@code true} si les trois composantes sont égales, {@code false} sinon
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MovieScheduleId that)) return false;
        return Objects.equals(movie, that.movie)
                && Objects.equals(movieTheater, that.movieTheater)
                && Objects.equals(schedule, that.schedule);
    }

    /**
     * Calcule le code de hachage à partir des composantes de la clé.
     *
     * @return valeur de hachage
     */
    @Override
    public int hashCode() {
        return Objects.hash(movie, movieTheater, schedule);
    }
}