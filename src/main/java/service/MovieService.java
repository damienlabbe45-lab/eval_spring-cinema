package service;

import dao.MovieRepository;
import dao.MovieScheduleRepository;
import entities.Movie;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import utils.PaginatorApp;

@Service
public class MovieService {
    MovieRepository movieRepository;
    MovieScheduleRepository movieScheduleRepository;

    public MovieService(MovieRepository movieRepository, MovieScheduleRepository movieScheduleRepository) {
        this.movieRepository = movieRepository;
        this.movieScheduleRepository = movieScheduleRepository;
    }

    public Page<Object> findMovieSchedule(String movie, int page, int size) {
        PaginatorApp paginator = new PaginatorApp(page, 0, size);
        return paginator.navigate(
                pageable -> movieScheduleRepository.findMovieSchedule(movie, pageable),
                page,
                null
        );
    }

    public Page<Movie> findMoviesByCinemaName(String name, int page, int size) {
        PaginatorApp paginator = new PaginatorApp(page, 0, size);
        return paginator.navigate(
                pageable -> movieRepository.findMovies(name, pageable),
                page,
                null
        );
    }
}
