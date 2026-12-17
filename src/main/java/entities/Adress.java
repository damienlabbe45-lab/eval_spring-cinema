package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.util.List;

/**
 * Entité représentant une adresse postale associée à un ou plusieurs cinémas.
 * Applique une contrainte d'unicité sur la combinaison ville, rue et code postal,
 * ainsi que des validations de format sur la voie et le code postal.
 */
@Entity
@Table(name = "Adress",
        uniqueConstraints = {
                @UniqueConstraint(name = "uniqueadress", columnNames = {"city", "street", "postalCode"})
        }
)
public class Adress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;

    /**
     * Retourne l'identifiant unique de l'adresse.
     *
     * @return identifiant de l'adresse
     */
    public Long getAddressId() {
        return addressId;
    }

    @NotBlank(message = "La ville est obligatoire")
    @Column(nullable = false)
    private String city;

    @OneToMany(mappedBy = "adress")
    List<Cinema> cinemas;

    @NotBlank(message = "Le numéro et la rue /avenue/ boulevard est obligatoire")
    @Pattern(
            regexp = "^(?=(?:.*\\d){1,}).+$",
            message = "il doit avoir le numéro"
    )
    @Pattern(
            regexp = "^(?=.*[a-z]).+$",
            message = "La rue doit contenir au moins 1 minuscule"
    )
    @Pattern(
            regexp = "^\\d+\\s+.*[a-zàâäéèêëîïôöùûüç].*",
            message = "La rue/ boulevard doit suivre numéro puis espace ouis caractères"
    )
    @Column(nullable = false)
    private String street;

    @NotBlank(message = "Le code postal est obligatoire")
    @Pattern(
            regexp = "^\\d{5}$",
            message = "il doit avoir 5 chiffres au code postal"
    )
    @Column(nullable = false, length = 5)
    private String postalCode;

    /**
     * Construit une adresse avec sa ville, sa voie et son code postal.
     *
     * @param city       nom de la ville
     * @param street     numéro et libellé de la voie
     * @param postalCode code postal à 5 chiffres
     */
    public Adress(String city,  String street, String postalCode) {
        setStreet(street);
        setPostalCode(postalCode);
        setCity(city);
    }

    /**
     * Constructeur par défaut requis par JPA.
     */
    public Adress() {
    }

    /**
     * Retourne le code postal de l'adresse.
     *
     * @return code postal
     */
    public String getPostalCode() {
        return postalCode;
    }

    /**
     * Définit le code postal de l'adresse.
     *
     * @param postalCode code postal à 5 chiffres
     */
    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    /**
     * Retourne le numéro et le nom de voie de l'adresse.
     *
     * @return voie de l'adresse
     */
    public String getStreet() {
        return street;
    }

    /**
     * Définit le numéro et le nom de voie de l'adresse.
     *
     * @param street voie de l'adresse
     */
    public void setStreet(String street) {
        this.street = street;
    }

    /**
     * Retourne la ville de l'adresse.
     *
     * @return nom de la ville
     */
    public String getCity() {
        return city;
    }

    /**
     * Définit la ville de l'adresse.
     *
     * @param city nom de la ville
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Retourne une représentation textuelle de l'adresse.
     *
     * @return chaîne composée de la voie, de la ville et du code postal
     */
    @Override
    public String toString() {
        return street + " " + city + " " + postalCode + " " ;
    }

    /**
     * Définit l'identifiant unique de l'adresse.
     *
     * @param addressId identifiant de l'adresse
     */
    public void setAddressId(Long addressId) {
        this.addressId = addressId;

    }
}