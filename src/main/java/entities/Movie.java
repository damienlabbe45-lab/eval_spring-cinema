package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Entité représentant un film caractérisé par son titre et sa durée en minutes,
 * associée à ses séances ({@link MovieSchedule}).
 */
@Entity
@Table(name = "Movie",
        uniqueConstraints = {
                @UniqueConstraint(name = "uniquemovie", columnNames = {"title", "movie_length"})
        }
)
public class Movie {
    @NotBlank
    @Column(nullable = false)
    private String title;

    @NotNull
    @Column(nullable = false)
    private int movieLength;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long movieId;

    /**
     * Retourne l'identifiant unique du film.
     *
     * @return identifiant du film
     */
    public Long getMovieId() {
        return movieId;
    }

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MovieSchedule> movieSchedules = new ArrayList<>();

    /**
     * Retourne le titre du film.
     *
     * @return titre du film
     */
    public String getTitle() {
        return title;
    }

    /**
     * Définit le titre du film.
     *
     * @param title titre du film
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Retourne la durée du film en minutes.
     *
     * @return durée en minutes
     */
    public int getMovieLength() {
        return movieLength;
    }

    /**
     * Définit la durée du film en minutes.
     *
     * @param movieLength durée en minutes
     */
    public void setMovieLength(int movieLength) {
        this.movieLength = movieLength;
    }

    /**
     * Constructeur par défaut requis par JPA.
     */
    public Movie() {
    }

    /**
     * Construit un film avec son titre et sa durée.
     *
     * @param title       titre du film
     * @param movieLength durée du film en minutes
     */
    public Movie(String title, int movieLength) {
        setTitle(title);
        setMovieLength(movieLength);
    }
}