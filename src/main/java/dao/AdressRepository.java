package dao;

import entities.Adress;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Dépôt d'accès aux données pour l'entité {@link Adress}, combinant les méthodes
 * dérivées Spring Data JPA et des requêtes SQL natives pour l'insertion et la mise à jour.
 */
public interface AdressRepository extends JpaRepository<Adress,Long> {

    /**
     * Recherche une adresse à partir de son identifiant.
     *
     * @param id identifiant de l'adresse
     * @return l'{@link Adress} correspondante ou {@code null} si introuvable
     */
    Adress findByAddressId(long id);

    /**
     * Supprime une adresse à partir de son identifiant.
     *
     * @param id identifiant de l'adresse à supprimer
     */
    @Transactional
    @Modifying
    void deleteByAddressId(long id);

    /**
     * Met à jour les champs d'une adresse existante en base via une requête SQL native.
     *
     * @param id         identifiant de l'adresse
     * @param city       nouvelle ville
     * @param street     nouvelle voie
     * @param postalCode nouveau code postal
     */
    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "UPDATE adress SET city = :city, street = :street, " +
            "postal_code = :postal_code WHERE address_id = :id")
    void updateAdressById(@Param("id") long id, @Param("city") String city,
                          @Param("street") String street, @Param("postal_code") String postalCode);

    /**
     * Insère une nouvelle adresse en ignorant les doublons via {@code INSERT IGNORE}.
     *
     * @param city       ville de l'adresse
     * @param street     voie de l'adresse
     * @param postalCode code postal de l'adresse
     */
    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "INSERT IGNORE INTO adress(city, street, postal_code) " +
            "VALUES(:city, :street, :postal_code);")
    void insertAdress(@Param("city") String city, @Param("street") String street,
                      @Param("postal_code") String postalCode);

}
