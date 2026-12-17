package dao;

import entities.Movie;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    Movie findMovieBymovieId(long id);

    @Query(nativeQuery = true, value = "SELECT DISTINCT movie.* FROM movie " +
            "LEFT JOIN movie_schedule ON movie.movie_id = movie_schedule.movie_id " +
            "LEFT JOIN movietheater ON movie_schedule.movie_theater_id = movietheater.movie_theater_id " +
            "LEFT JOIN cinema ON movietheater.cinema_cinemaid = cinema.cinemaid " +
            "WHERE cinema.cinema_name = :name")
    Page<Movie> findMovies(@Param("name") String name, Pageable pageable);

    @Modifying
    @Transactional
    void deleteById(@Param("id") long id);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "UPDATE MOVIE SET title = :title, movie_length = :number " +
            "WHERE movie_id = :id")
    void updateMovie(@Param("title")  String title, @Param("number") int number, @Param("id") long id);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT IGNORE INTO movie (title, movie_length)" +
            "VALUES(:title, :number)")
    void insertMovie(@Param("title")  String title, @Param("number") int number);

}
