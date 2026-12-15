package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "movietheater",
        uniqueConstraints = {
                @UniqueConstraint(name = "uniquemovietheater", columnNames = {"cinema_cinemaid",
                        "movie_theater_name"})
        }
)
public class MovieTheater {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long movieTheaterId;

    @NotNull
    @Column(nullable = false)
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

    public MovieTheater() {
    }

    public MovieTheater(int numberOfSeats, String movieTheaterName) {
        setNumberOfSeats(numberOfSeats);
        setMovieTheaterName(movieTheaterName);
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

    public Cinema getCinema() {
        return cinema;
    }

    public void setCinema(Cinema cinema) {
        this.cinema = cinema;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public void setSeats(List<Seat> seats) {
        this.seats = seats;
    }
}