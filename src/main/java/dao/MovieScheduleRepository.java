package dao;

import entities.MovieSchedule;
import entities.MovieScheduleId;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

/**
 * Dépôt d'accès aux données pour l'entité {@link MovieSchedule} identifiée par
 * {@link MovieScheduleId}, permettant la consultation des séances à venir par film
 * ainsi que l'insertion et la suppression de séances.
 */
public interface MovieScheduleRepository extends JpaRepository<MovieSchedule, MovieScheduleId> {

    /**
     * Récupère de manière paginée les séances futures ({@code schedule > current_timestamp})
     * pour un titre de film donné, avec les informations du film, de la salle, du cinéma et de l'adresse.
     *
     * @param movie    titre du film recherché
     * @param pageable paramètres de pagination
     * @return une page de lignes de résultats décrivant les séances à venir
     */
    @Query(nativeQuery = true, value = "SELECT title, movie_length, schedule, " +
            "movie_theater_name, cinema_name, CONCAT(street, ' ', postal_code, ' ', city) FROM movie JOIN " +
            " movie_schedule ON movie.movie_id = movie_schedule.movie_id JOIN movietheater ON " +
            " movie_schedule.movie_theater_id = movietheater.movie_theater_id JOIN cinema ON " +
            "cinema_cinemaid = cinemaid JOIN adress ON adress_address_id = adress.address_id WHERE title = :movie AND " +
            "schedule > current_timestamp")
    Page<Object> findMovieSchedule(@Param("movie") String movie, Pageable pageable);

    /**
     * Supprime une séance identifiée par l'identifiant du film, l'identifiant de la salle et l'horaire.
     *
     * @param movie_id     identifiant du film
     * @param movieTheater identifiant de la salle
     * @param schedule     horaire de la séance
     */
    @Transactional
    @Modifying
    void deleteMovieScheduleByMovieAndMovieTheaterAndSchedule(long movie_id,
                                                              long movieTheater,
                                                              LocalDateTime schedule);

    /**
     * Insère une nouvelle séance en ignorant les doublons via {@code INSERT IGNORE}.
     *
     * @param movie identifiant du film
     * @param mt    identifiant de la salle
     * @param date  horaire de la séance
     */
    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "INSERT IGNORE INTO movie_schedule (movie_id, movie_theater_id, " +
            "schedule) VALUES (:movie, :mt, :date)")
    void insertMovieSchedule(@Param("movie") long movie,
                             @Param("mt") long mt,
                             @Param("date") LocalDateTime date);

}
