package dao;

import entities.Seat;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

/**
 * Dépôt d'accès aux données pour l'entité {@link Seat} et la table d'association
 * {@code seat_movie_theater} reliant les sièges aux salles.
 */
public interface SeatRepository extends CrudRepository<Seat, Long> {

    /**
     * Recherche un siège à partir de son identifiant.
     *
     * @param id identifiant du siège
     * @return le {@link Seat} correspondant ou {@code null} si introuvable
     */
    Seat findSeatById(long id);

    /**
     * Insère un nouveau siège (colonne et rangée) en ignorant les doublons via {@code INSERT IGNORE}.
     *
     * @param col numéro de colonne
     * @param row lettre de rangée
     */
    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "INSERT IGNORE INTO seat(seat_column, seat_row)" +
            "VALUES (:col, :row)")
    void insertSeat(@Param("col") int col,  @Param("row") char row);

    /**
     * Associe un siège à une salle dans la table de jointure {@code seat_movie_theater}.
     *
     * @param seat identifiant du siège
     * @param mt   identifiant de la salle
     */
    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "INSERT IGNORE INTO seat_movie_theater(seats_id, " +
            "movie_theater_movie_theater_id) VALUES (:seat, :mt)")
    void insertSeatMovieTheater(@Param("seat") long seat, @Param("mt") long mt);

    /**
     * Dissocie un siège d'une salle dans la table de jointure {@code seat_movie_theater}.
     *
     * @param seat identifiant du siège
     * @param mt   identifiant de la salle
     */
    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "DELETE FROM seat_movie_theater WHERE " +
            "movie_theater_movie_theater_id = :mt AND seats_id = :seat")
    void deleteSeatMovieTheater(@Param("seat") long seat, @Param("mt") long mt);
}
