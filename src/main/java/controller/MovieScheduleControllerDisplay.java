package controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.util.UriComponentsBuilder;
import service.MovieService;


/**
 * Contrôleur web permettant de consulter les séances à venir par titre de film.
 */
@Controller
public class MovieScheduleControllerDisplay extends MovieController{

    public MovieScheduleControllerDisplay(MovieService movieService) {
        super(movieService);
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

    /**
     * Met à jour la taille de page en session puis redirige vers {@code /movie_schedule}
     * en conservant le mot-clé de recherche.
     *
     * @param newSize nouvelle taille de page (défaut : 5)
     * @param search  mot-clé de recherche courant
     * @return redirection vers {@code /cinema}
     */
    @GetMapping("/movie_schedule_updatesize")
    public String updatesize(@RequestParam(name = "size", defaultValue = "5") int newSize,
                             @RequestParam(name = "movie", required = false, defaultValue = "") String search) {
        setSize(newSize);
        UriComponentsBuilder url = UriComponentsBuilder.fromPath("/movie_schedule")
                .queryParam("movie", search)
                .queryParam("size", this.size);
        return "redirect:" + url.build().toUriString();
    }
}

