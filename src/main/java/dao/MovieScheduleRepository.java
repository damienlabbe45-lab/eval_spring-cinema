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

public interface MovieScheduleRepository extends JpaRepository<MovieSchedule, MovieScheduleId> {

    @Query(nativeQuery = true, value = "SELECT title, movie_length, schedule, " +
            "movie_theater_name, cinema_name, CONCAT(street, ' ', postal_code, ' ', city) FROM movie JOIN " +
            " movie_schedule ON movie.movie_id = movie_schedule.movie_id JOIN movietheater ON " +
            " movie_schedule.movie_theater_id = movietheater.movie_theater_id JOIN cinema ON " +
            "cinema_cinemaid = cinemaid JOIN adress ON adress_address_id = adress.address_id WHERE title = :movie AND " +
            "schedule > current_timestamp")
    Page<Object> findMovieSchedule(@Param("movie") String movie, Pageable pageable);

    @Transactional
    @Modifying
    void deleteMovieScheduleByMovieAndMovieTheaterAndSchedule(long movie_id,
                                                                long movieTheater,
                                                                LocalDateTime schedule);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "INSERT IGNORE INTO movie_schedule (movie_id, movie_theater_id, " +
            "schedule) VALUES (:movie, :mt, :date)")
    void insertMovieSchedule(@Param("movie") long movie,
                             @Param("mt") long mt,
                             @Param("date") LocalDateTime date);

}
