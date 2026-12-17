package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

/**
 * Entité représentant une salle de projection rattachée à un {@link Cinema},
 * dotée d'un nom, d'un nombre de places (au minimum 2), de sièges ({@link Seat})
 * et de séances ({@link MovieSchedule}).
 */
@Entity
@Table(name = "movietheater",
        uniqueConstraints = {
                @UniqueConstraint(name = "uniquemovietheater", columnNames = {"cinema_cinemaid",
                        "movie_theater_name"})
        },
        check = {
                @CheckConstraint(name = "numberseatspositif", constraint = "number_of_seats > 1")
        }
)
public class MovieTheater {
    /**
     * Retourne l'identifiant unique de la salle.
     *
     * @return identifiant de la salle
     */
    public Long getMovieTheaterId() {
        return movieTheaterId;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long movieTheaterId;

    @Column(nullable = false)
    @Min(2)
    private int numberOfSeats;

    @NotBlank
    @Column(nullable = false)
    private String movieTheaterName;

    @ManyToOne(cascade = CascadeType.ALL)
    private Cinema cinema;

    @ManyToMany(mappedBy = "movieTheater")
    private List<Seat> seats = new ArrayList<>();

    @OneToMany(mappedBy = "movieTheater", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MovieSchedule> movieSchedules = new ArrayList<>();

    /**
     * Constructeur par défaut requis par JPA.
     */
    public MovieTheater() {
    }

    /**
     * Construit une salle avec son nombre de places et son nom.
     *
     * @param numberOfSeats    nombre de places (minimum 2)
     * @param movieTheaterName nom de la salle
     */
    public MovieTheater(int numberOfSeats, String movieTheaterName) {
        setNumberOfSeats(numberOfSeats);
        setMovieTheaterName(movieTheaterName);
    }

    /**
     * Retourne le nombre de places de la salle.
     *
     * @return nombre de places
     */
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    /**
     * Définit le nombre de places de la salle.
     *
     * @param numberOfSeats nombre de places
     */
    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    /**
     * Retourne le nom de la salle.
     *
     * @return nom de la salle
     */
    public String getMovieTheaterName() {
        return movieTheaterName;
    }

    /**
     * Définit le nom de la salle.
     *
     * @param movieTheaterName nom de la salle
     */
    public void setMovieTheaterName(String movieTheaterName) {
        this.movieTheaterName = movieTheaterName;
    }

    /**
     * Retourne le cinéma auquel appartient la salle.
     *
     * @return entité {@link Cinema} associée
     */
    public Cinema getCinema() {
        return cinema;
    }

    /**
     * Définit le cinéma auquel appartient la salle.
     *
     * @param cinema entité {@link Cinema} associée
     */
    public void setCinema(Cinema cinema) {
        this.cinema = cinema;
    }

    /**
     * Retourne la liste des sièges associés à la salle.
     *
     * @return liste de {@link Seat}
     */
    public List<Seat> getSeats() {
        return seats;
    }

    /**
     * Définit la liste des sièges associés à la salle.
     *
     * @param seats liste de {@link Seat}
     */
    public void setSeats(List<Seat> seats) {
        this.seats = seats;
    }
}