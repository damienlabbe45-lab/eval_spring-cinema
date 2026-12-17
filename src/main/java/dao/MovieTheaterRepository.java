package dao;

import entities.MovieTheater;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Dépôt d'accès aux données pour l'entité {@link MovieTheater}, gérant la consultation
 * des salles ainsi que leur création, mise à jour et suppression.
 */
public interface MovieTheaterRepository extends JpaRepository<MovieTheater,Long> {

    /**
     * Recherche une salle à partir de son identifiant.
     *
     * @param id identifiant de la salle
     * @return la {@link MovieTheater} correspondante ou {@code null} si introuvable
     */
    MovieTheater findMovieTheaterByMovieTheaterId(long id);

    /**
     * Retourne l'ensemble des salles enregistrées.
     *
     * @return liste de toutes les {@link MovieTheater}
     */
    List<MovieTheater> findAll();

    /**
     * Supprime une salle à partir de son identifiant.
     *
     * @param id identifiant de la salle à supprimer
     */
    @Transactional
    @Modifying
    void deleteMovieTheaterByMovieTheaterId(@Param("id") long id);

    /**
     * Met à jour le nom, la capacité et le cinéma rattaché d'une salle existante via SQL natif.
     *
     * @param id     identifiant de la salle
     * @param name   nouveau nom de la salle
     * @param number nouveau nombre de places
     * @param cine   identifiant du cinéma associé
     */
    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "UPDATE movietheater SET movie_theater_name = :name ," +
            " number_of_seats = :number , cinema_cinemaid = :cine WHERE movie_theater_id = :id")
    void updateMovieTheater(@Param("id") long id,
                            @Param("name") String name,
                            @Param("number") int number,
                            @Param("cine") long cine);

    /**
     * Insère une nouvelle salle en ignorant les doublons via {@code INSERT IGNORE}.
     *
     * @param name   nom de la salle
     * @param number nombre de places
     * @param cine   identifiant du cinéma associé
     */
    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "INSERT IGNORE INTO movietheater(movie_theater_name, " +
            "number_of_seats, cinema_cinemaid) VALUES(:name, :number, :cine)")
    void insertMovie(@Param("name") String name, @Param("number") int number, @Param("cine") long cine);
}
