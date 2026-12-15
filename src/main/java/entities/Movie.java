package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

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

    public Long getMovieId() {
        return movieId;
    }

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MovieSchedule> movieSchedules = new ArrayList<>();

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getMovieLength() {
        return movieLength;
    }

    public void setMovieLength(int movieLength) {
        this.movieLength = movieLength;
    }

    public Movie() {
    }

    public Movie(String title, int movieLength) {
        setTitle(title);
        setMovieLength(movieLength);
    }
}
