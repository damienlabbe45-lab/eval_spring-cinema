package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

@Entity
@Table(name = "movietheater",
        uniqueConstraints = {
                @UniqueConstraint(name = "uniquemovietheater", columnNames = {"cinema", "movieTheatername"})
        }
)
public class MovieTheater {
    @NotBlank
    @Column(nullable = false)
    private int numberOfSeats;

    @NotBlank
    @Column(nullable = false)
    private String movieTheaterName;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long movieTheaterId;


    @ManyToOne(cascade = CascadeType.ALL)
    private Cinema cinema;

    @ManyToMany(cascade = CascadeType.ALL)
    private List<Seat> seats;

    @ManyToOne(cascade = CascadeType.ALL)
    private MovieSchedule movieSchedule;

    public MovieTheater() {
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public String getMovieTheaterName() {
        return movieTheaterName;
    }

    public void setMovieTheaterName(String movieTheaterName) {
        this.movieTheaterName = movieTheaterName;
    }

    public MovieTheater(int numberOfSeats, String movieTheaterName) {
        setNumberOfSeats(numberOfSeats);
        setMovieTheaterName(movieTheaterName);
    }
}
