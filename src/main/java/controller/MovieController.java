package controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import service.MovieService;

/**
 * Contrôleur web permettant de consulter les films programmés par cinéma
 * et les séances à venir par titre de film.
 */
@Controller
public class MovieController extends PaginatorController {

    MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    /**
     * Recherche et affiche la page des films associés à un nom de cinéma.
     *
     * @param name  nom du cinéma recherché
     * @param page  index de page (défaut : 0)
     * @param size  taille de page (défaut : 5)
     * @param model modèle Thymeleaf
     * @return le nom de la vue {@code movie}
     */
    @GetMapping("/movie")
    public String showMoviesByCinema(@RequestParam(name = "name", required = false) String name,
                                     @RequestParam(name = "page", defaultValue = "0") int page,
                                     @RequestParam(name = "size", defaultValue = "5") int size,
                                     Model model) {
        model.addAttribute("name", name);
        model.addAttribute("size", size);

        if (name != null && !name.isBlank()) {
            model.addAttribute("moviesPage", movieService.findMoviesByCinemaName(name, page, size));
        }

        return "movie";
    }

    /**
     * Recherche et affiche la page des séances à venir pour un titre de film.
     *
     * @param movie titre du film recherché
     * @param page  index de page (défaut : 0)
     * @param size  taille de page (défaut : 5)
     * @param model modèle Thymeleaf
     * @return le nom de la vue {@code movie_schedule}
     */
    @GetMapping("/movie_schedule")
    public String showMovieSchedules(@RequestParam(name = "movie", required = false) String movie,
                                     @RequestParam(name = "page", defaultValue = "0") int page,
                                     @RequestParam(name = "size", defaultValue = "5") int size,
                                     Model model) {
        model.addAttribute("movie", movie);
        model.addAttribute("size", size);

        if (movie != null && !movie.isBlank()) {
            model.addAttribute("schedulePage", movieService.findMovieSchedule(movie, page, size));
        }

        return "movie_schedule";
    }
}
