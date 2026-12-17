package service;

import dao.MovieRepository;
import dao.MovieScheduleRepository;
import entities.Movie;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import utils.PaginatorApp;

/**
 * Service métier gérant la consultation paginée des séances de films et des films
 * programmés par cinéma via {@link MovieRepository}, {@link MovieScheduleRepository}
 * et {@link utils.PaginatorApp}.
 */
@Service
public class MovieService {
    MovieRepository movieRepository;
    MovieScheduleRepository movieScheduleRepository;

    /**
     * Initialise le service avec les dépôts de films et de séances.
     *
     * @param movieRepository         dépôt d'accès aux données des films
     * @param movieScheduleRepository dépôt d'accès aux données des séances
     */
    public MovieService(MovieRepository movieRepository, MovieScheduleRepository movieScheduleRepository) {
        this.movieRepository = movieRepository;
        this.movieScheduleRepository = movieScheduleRepository;
    }

    /**
     * Récupère de manière paginée les séances à venir associées à un titre de film.
     *
     * @param movie titre du film recherché
     * @param page  index de la page demandée (0-indexé)
     * @param size  nombre d'éléments par page
     * @return une page de résultats correspondant aux séances trouvées
     */
    public Page<Object> findMovieSchedule(String movie, int page, int size) {
        PaginatorApp paginator = new PaginatorApp(page, 0, size);
        return paginator.navigate(
                pageable -> movieScheduleRepository.findMovieSchedule(movie, pageable),
                page,
                null
        );
    }

    /**
     * Récupère de manière paginée les films associés à un nom de cinéma.
     *
     * @param name nom du cinéma recherché
     * @param page index de la page demandée (0-indexé)
     * @param size nombre d'éléments par page
     * @return une page de {@link Movie} programmés dans ce cinéma
     */
    public Page<Movie> findMoviesByCinemaName(String name, int page, int size) {
        PaginatorApp paginator = new PaginatorApp(page, 0, size);
        return paginator.navigate(
                pageable -> movieRepository.findMovies(name, pageable),
                page,
                null
        );
    }
}
