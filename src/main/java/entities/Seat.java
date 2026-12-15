package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "seat",
        uniqueConstraints = {
                @UniqueConstraint(name = "uniqueseat", columnNames = {"seat_row", "seat_column"})
        }
)
public class Seat {
    public Long getId() {
        return id;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La rangée est obligatoire")
    @Column(name = "seat_row", nullable = false)
    private char rows;

    @NotNull(message = "La colonne est obligatoire")
    @Column(name = "seat_column", nullable = false)
    private int columns;

    @ManyToMany
    private List<MovieTheater> movieTheater = new ArrayList<>();

    public Seat() {
    }

    public Seat(char rows, int columns) {
        setRows(rows);
        setColumns(columns);
    }

    public int getColumns() {
        return columns;
    }

    public void setColumns(int columns) {
        this.columns = columns;
    }

    public char getRows() {
        return rows;
    }

    public void setRows(char rows) {
        this.rows = rows;
    }

    public List<MovieTheater> getMovieTheater() {
        return movieTheater;
    }

    public void setMovieTheater(List<MovieTheater> movieTheater) {
        this.movieTheater = movieTheater;
    }

    @Override
    public String toString() {
        return  rows + " " + columns ;
    }
}