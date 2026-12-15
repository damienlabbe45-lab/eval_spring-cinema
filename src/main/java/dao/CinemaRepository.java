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

    Page<Cinema> findCinemaAll(Pageable pageable);

    Page<Cinema> findByAdress_City(String city, Pageable pageable);

    @Query(nativeQuery = true, value = "SELECT DISTINCT cinema.* FROM cinema JOIN movietheater ON " +
            "cinemaid = movietheaterid JOIN movieschedule ON movietheaterid = movietheaters JOIN  " +
            "movie ON movieid = movietheaters WHERE cinema_name = :value OR movietheatername = :value" +
            " OR title = :value")
    Page<Cinema> findCinemaByNameOrOther(
            @Param("value") String value, Pageable pageable);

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
