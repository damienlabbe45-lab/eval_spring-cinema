package dao;

import entities.Cinema;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CinemaRepository extends JpaRepository<Cinema,Long> {
    Cinema findCinemaByCinemaID(long cinemaId);

    Page<Cinema> findByAdress_City(String city, Pageable pageable);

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
        JLEFT JOIN movietheater ON cinema.cinemaid = movietheater.cinema_cinemaid
LEFT JOIN movie_schedule ON movietheater.movie_theater_id = movie_schedule.movie_theater_id
LEFT JOIN movie ON movie_schedule.movie_id = movie.movie_id
        WHERE cinema.cinema_name LIKE CONCAT('%', :value, '%')
           OR movietheater.movie_theater_name LIKE CONCAT('%', :value, '%')
           OR movie.title LIKE CONCAT('%', :value, '%')
        """
    )
    Page<Cinema> findCinemaByNameOrOther(@Param("value") String value, Pageable pageable);

    @Transactional
    @Modifying
    void deleteCinemaByCinemaID(Long id);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "UPDATE cinema SET cinema_name = :name, " +
            "adress_address_id = :address WHERE cinemaid = :id")
    void updateCinema(@Param("id") long id, @Param("name") String name, @Param("address") long address);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "INSERT IGNORE INTO cinema(cinema_name, " +
            "adress_address_id) VALUES (:name, :address)")
    void insertCinema(@Param("name") String name, @Param("address") long address);

}
