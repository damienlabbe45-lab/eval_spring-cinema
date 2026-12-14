package entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

@Entity
@Table(name = "seat",
        uniqueConstraints = {
                @UniqueConstraint(name = "uniqueseat", columnNames = {"rows", "columns"})
        }
)
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private char rows;

    @NotBlank
    @Column(nullable = false)
    private int columns;

    @ManyToMany(cascade = CascadeType.ALL)
    List<MovieTheater> movieTheater;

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
}
