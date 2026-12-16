package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

@Entity
@Table(name = "Cinema",
        uniqueConstraints = {
                @UniqueConstraint(name = "uniquecinema", columnNames = {"cinema_name", "adress_address_id"})
        }
)
public class Cinema {

    @NotNull
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(nullable = false, unique = true)
    private Adress adress;

    public Long getCinemaID() {
        return cinemaID;
    }

    @NotBlank
    @Size(min = 1, max = 50)
    @Column(nullable = false)
    private String cinemaName;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cinemaID;

    @OneToMany(mappedBy = "cinema")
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

    public void setCinemaID(Long cinemaId) {
        this.cinemaID = cinemaId;

    }
}
