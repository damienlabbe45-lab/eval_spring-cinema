package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

@Entity
public class Cinema {

    @NotBlank
    @Column(nullable = false)
    @ManyToOne( cascade = CascadeType.ALL)
    private Adress adress;

    @NotBlank
    @Size(min = 1, max = 50)
    @Column(nullable = false)
    private String cinemaName;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cinemaID;

    @OneToMany
    List<MovieTheater> movieTheaters;

    public Cinema() {
    }

    public Cinema(Adress adress, String cinemaName) {
        setAdress(adress);
        setCinemaName(cinemaName);
    }

    public String getCinemaName() {
        return cinemaName;
    }

    public void setCinemaName(String cinemaName) {
        this.cinemaName = cinemaName;
    }

    public Adress getAdress() {
        return adress;
    }

    public void setAdress(Adress adress) {
        this.adress = adress;
    }
}
