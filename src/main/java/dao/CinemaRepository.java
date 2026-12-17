package dao;

import entities.Cinema;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Dépôt d'accès aux données pour l'entité {@link Cinema}, incluant la recherche
 * paginée multi-critères et des opérations SQL natives de création et mise à jour.
 */
public interface CinemaRepository extends JpaRepository<Cinema,Long> {

    /**
     * Recherche un cinéma à partir de son identifiant {@code cinemaID}.
     *
     * @param cinemaId identifiant du cinéma
     * @return le {@link Cinema} correspondant ou {@code null} si introuvable
     */
    Cinema findCinemaByCinemaID(long cinemaId);

    /**
     * Recherche paginée des cinémas situés dans une ville donnée.
     *
     * @param city     nom de la ville
     * @param pageable paramètres de pagination et de tri
     * @return une page de {@link Cinema}
     */
    Page<Cinema> findByAdress_City(String city, Pageable pageable);

    /**
     * Recherche paginée et dédoublonnée des cinémas dont le nom, le nom d'une salle
     * ou le titre d'un film programmé correspond au mot-clé fourni.
     *
     * @param value    mot-clé recherché
     * @param pageable paramètres de pagination
     * @return une page de {@link Cinema} correspondant au critère
     */
    @Query(
            nativeQuery = true,
            value = """
SELECT DISTINCT cinema.*
FROM cinema
LEFT JOIN movietheater ON cinema.cinemaid = movietheater.cinema_cinemaid
LEFT JOIN movie_schedule ON movietheater.movie_theater_id = movie_schedule.movie_theater_id
LEFT JOIN movie ON movie_schedule.movie_id = movie.movie_id
WHERE cinema.cinema_name LIKE CONCAT('%', :value, '%')
   OR movietheater.movie_theater_name LIKE CONCAT('%', :value, '%')
   OR movie.title LIKE CONCAT('%', :value, '%')
ORDER BY cinema.cinemaid ASC""",
            countQuery = """
        SELECT COUNT(DISTINCT cinema.cinemaid)
        FROM cinema
        LEFT JOIN movietheater ON cinema.cinemaid = movietheater.cinema_cinemaid
LEFT JOIN movie_schedule ON movietheater.movie_theater_id = movie_schedule.movie_theater_id
LEFT JOIN movie ON movie_schedule.movie_id = movie.movie_id
        WHERE cinema.cinema_name LIKE CONCAT('%', :value, '%')
           OR movietheater.movie_theater_name LIKE CONCAT('%', :value, '%')
           OR movie.title LIKE CONCAT('%', :value, '%')
        """
    )
    Page<Cinema> findCinemaByNameOrOther(@Param("value") String value, Pageable pageable);

    /**
     * Supprime un cinéma à partir de son identifiant {@code cinemaID}.
     *
     * @param id identifiant du cinéma à supprimer
     */
    @Transactional
    @Modifying
    void deleteCinemaByCinemaID(Long id);

    /**
     * Met à jour le nom et l'adresse associée d'un cinéma existant via SQL natif.
     *
     * @param id      identifiant du cinéma
     * @param name    nouveau nom du cinéma
     * @param address identifiant de la nouvelle adresse
     */
    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "UPDATE cinema SET cinema_name = :name, " +
            "adress_address_id = :address WHERE cinemaid = :id")
    void updateCinema(@Param("id") long id, @Param("name") String name, @Param("address") long address);

    /**
     * Insère un nouveau cinéma en ignorant les doublons via {@code INSERT IGNORE}.
     *
     * @param name    nom du cinéma
     * @param address identifiant de l'adresse associée
     */
    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "INSERT IGNORE INTO cinema(cinema_name, " +
            "adress_address_id) VALUES (:name, :address)")
    void insertCinema(@Param("name") String name, @Param("address") long address);

}
