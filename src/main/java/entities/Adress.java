package entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.util.List;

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

    @NotBlank(message = "Le numéro et la rue /avenue/ boulevard est obligatoire")
    @Pattern(
            regexp = "^\\d{5}$",
            message = "il doit avoir 5 chiffres au code postal"
    )
    @Column(nullable = false, length = 5)
    private String postalCode;

    public Adress(String city,  String street, String postalCode) {
        setStreet(street);
        setPostalCode(postalCode);
        setCity(city);
    }

    public Adress() {
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return street + " " + city + " " + postalCode + " " ;
    }

    public void setAddressId(Long addressId) {
        this.addressId = addressId;
        
    }
}
