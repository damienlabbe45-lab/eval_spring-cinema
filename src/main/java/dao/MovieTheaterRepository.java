package dao;

import entities.MovieTheater;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MovieTheaterRepository extends JpaRepository<MovieTheater,Long> {
    MovieTheater findMovieTheaterByMovieTheaterId(long id);

    List<MovieTheater> findAll();

    @Transactional
    @Modifying
    void deleteMovieTheaterByMovieTheaterId(@Param("id") long id);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "UPDATE movietheater SET movie_theater_name = :name ," +
            " number_of_seats = :number , cinema_cinemaid = :cine WHERE movie_theater_id = :id")
    void updateMovieTheater(@Param("id") long id,
                            @Param("name") String name,
                            @Param("number") int number,
                            @Param("cine") long cine);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "INSERT IGNORE INTO movietheater(movie_theater_name, " +
            "number_of_seats, cinema_cinemaid) VALUES(:name, :number, :cine)")
    void insertMovie(@Param("name") String name, @Param("number") int number, @Param("cine") long cine);
}
