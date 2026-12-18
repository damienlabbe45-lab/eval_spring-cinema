package controller;

import service.MovieService;

/**
 * Contrôleur de base fournissant l'accès partagé au {@link MovieService}
 * et héritant de la gestion de pagination de session via {@link PaginatorController}.
 */
public class MovieController extends PaginatorController {

    protected final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

}
