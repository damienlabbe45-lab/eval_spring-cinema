package dao;

import entities.Seat;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface SeatRepository extends CrudRepository<Seat, Long> {

    Seat findSeatById(long id);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "INSERT IGNORE INTO seat(seat_column, seat_row)" +
            "VALUES (:col, :row)")
    void insertSeat(@Param("col") int col,  @Param("row") char row);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "INSERT IGNORE INTO seat_movie_theater(seats_id, " +
            "movie_theater_movie_theater_id) VALUES (:seat, :mt)")
    void insertSeatMovieTheater(@Param("seat") long seat, @Param("mt") long mt);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "DELETE FROM seat_movie_theater WHERE " +
            "movie_theater_movie_theater_id = :mt AND seats_id = :seat")
    void deleteSeatMovieTheater(@Param("seat") long seat, @Param("mt") long mt);
}
