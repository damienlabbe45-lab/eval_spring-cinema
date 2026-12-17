package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * Entité représentant un cinéma identifié par {@code cinemaID}, rattaché à une {@link Adress}
 * et disposant d'une liste de salles ({@link MovieTheater}).
 */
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

    /**
     * Retourne l'identifiant unique du cinéma.
     *
     * @return identifiant du cinéma
     */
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

    /**
     * Constructeur par défaut requis par JPA.
     */
    public Cinema() {
    }

    /**
     * Construit un cinéma avec son adresse et son nom.
     *
     * @param adress     adresse associée au cinéma
     * @param cinemaName nom du cinéma (1 à 50 caractères)
     */
    public Cinema(Adress adress, String cinemaName) {
        setAdress(adress);
        setCinemaName(cinemaName);
    }

    /**
     * Retourne le nom du cinéma.
     *
     * @return nom du cinéma
     */
    public String getCinemaName() {
        return cinemaName;
    }

    /**
     * Définit le nom du cinéma.
     *
     * @param cinemaName nom du cinéma
     */
    public void setCinemaName(String cinemaName) {
        this.cinemaName = cinemaName;
    }

    /**
     * Retourne l'adresse associée au cinéma.
     *
     * @return entité {@link Adress} du cinéma
     */
    public Adress getAdress() {
        return adress;
    }

    /**
     * Définit l'adresse associée au cinéma.
     *
     * @param adress entité {@link Adress} du cinéma
     */
    public void setAdress(Adress adress) {
        this.adress = adress;
    }

    /**
     * Définit l'identifiant unique du cinéma.
     *
     * @param cinemaId identifiant du cinéma
     */
    public void setCinemaID(Long cinemaId) {
        this.cinemaID = cinemaId;

    }
}