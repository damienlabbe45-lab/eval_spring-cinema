package dao;

import entities.Movie;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Dépôt d'accès aux données pour l'entité {@link Movie}, gérant la consultation
 * des films par cinéma ainsi que les opérations de création, mise à jour et suppression.
 */
public interface MovieRepository extends JpaRepository<Movie, Long> {

    /**
     * Recherche un film à partir de son identifiant.
     *
     * @param id identifiant du film
     * @return le {@link Movie} correspondant ou {@code null} si introuvable
     */
    Movie findMovieBymovieId(long id);

    /**
     * Recherche paginée et dédoublonnée des films associés à un nom de cinéma.
     *
     * @param name     nom du cinéma
     * @param pageable paramètres de pagination
     * @return une page de {@link Movie} programmés dans ce cinéma
     */
    @Query(nativeQuery = true, value = "SELECT DISTINCT movie.* FROM movie " +
            "LEFT JOIN movie_schedule ON movie.movie_id = movie_schedule.movie_id " +
            "LEFT JOIN movietheater ON movie_schedule.movie_theater_id = movietheater.movie_theater_id " +
            "LEFT JOIN cinema ON movietheater.cinema_cinemaid = cinema.cinemaid " +
            "WHERE cinema.cinema_name = :name",
    countQuery = "SELECT DISTINCT movie.movie_id FROM movie " +
            "LEFT JOIN movie_schedule ON movie.movie_id = movie_schedule.movie_id " +
            "LEFT JOIN movietheater ON movie_schedule.movie_theater_id = movietheater.movie_theater_id " +
            "LEFT JOIN cinema ON movietheater.cinema_cinemaid = cinema.cinemaid " +
            "WHERE cinema.cinema_name = :name")
    Page<Movie> findMovies(@Param("name") String name, Pageable pageable);

    /**
     * Supprime un film à partir de son identifiant.
     *
     * @param id identifiant du film à supprimer
     */
    @Modifying
    @Transactional
    void deleteById(@Param("id") long id);

    /**
     * Met à jour le titre et la durée d'un film existant via SQL natif.
     *
     * @param title  nouveau titre du film
     * @param number nouvelle durée en minutes
     * @param id     identifiant du film
     */
    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "UPDATE MOVIE SET title = :title, movie_length = :number " +
            "WHERE movie_id = :id")
    void updateMovie(@Param("title")  String title, @Param("number") int number, @Param("id") long id);

    /**
     * Insère un nouveau film en ignorant les doublons via {@code INSERT IGNORE}.
     *
     * @param title  titre du film
     * @param number durée du film en minutes
     */
    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT IGNORE INTO movie (title, movie_length)" +
            "VALUES(:title, :number)")
    void insertMovie(@Param("title")  String title, @Param("number") int number);

}
