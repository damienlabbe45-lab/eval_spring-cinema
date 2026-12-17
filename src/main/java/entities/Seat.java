package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Entité représentant un siège repéré par sa rangée ({@code rows}) et sa colonne ({@code columns}),
 * pouvant être associé à plusieurs salles {@link MovieTheater}.
 */
@Entity
@Table(name = "seat",
        uniqueConstraints = {
                @UniqueConstraint(name = "uniqueseat", columnNames = {"seat_row", "seat_column"})
        }
)
public class Seat {
    /**
     * Retourne l'identifiant unique du siège.
     *
     * @return identifiant du siège
     */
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

    /**
     * Constructeur par défaut requis par JPA.
     */
    public Seat() {
    }

    /**
     * Construit un siège à partir de sa rangée et de sa colonne.
     *
     * @param rows    lettre de rangée
     * @param columns numéro de colonne
     */
    public Seat(char rows, int columns) {
        setRows(rows);
        setColumns(columns);
    }

    /**
     * Retourne le numéro de colonne du siège.
     *
     * @return numéro de colonne
     */
    public int getColumns() {
        return columns;
    }

    /**
     * Définit le numéro de colonne du siège.
     *
     * @param columns numéro de colonne
     */
    public void setColumns(int columns) {
        this.columns = columns;
    }

    /**
     * Retourne la rangée du siège.
     *
     * @return caractère représentant la rangée
     */
    public char getRows() {
        return rows;
    }

    /**
     * Définit la rangée du siège.
     *
     * @param rows caractère représentant la rangée
     */
    public void setRows(char rows) {
        this.rows = rows;
    }

    /**
     * Retourne la liste des salles associées à ce siège.
     *
     * @return liste de {@link MovieTheater}
     */
    public List<MovieTheater> getMovieTheater() {
        return movieTheater;
    }

    /**
     * Définit la liste des salles associées à ce siège.
     *
     * @param movieTheater liste de {@link MovieTheater}
     */
    public void setMovieTheater(List<MovieTheater> movieTheater) {
        this.movieTheater = movieTheater;
    }

    /**
     * Retourne une représentation textuelle du siège (rangée et colonne).
     *
     * @return chaîne formatée {@code "rangée colonne"}
     */
    @Override
    public String toString() {
        return  rows + " " + columns ;
    }
}