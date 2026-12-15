package dao;

import entities.Seat;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface SeatRepository extends CrudRepository<Seat, Long> {

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "INSERT INTO seat(seat_column, seat_row)" +
            "VALUES (:col, :row)")
    void insertSeat(@Param("col") int col,  @Param("row") char row);
}
