package controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.util.UriComponentsBuilder;
import service.MovieService;


/**
 * Contrôleur web permettant de consulter les films programmés par cinéma
 */
@Controller
public class MovieControllerDisplay extends MovieController{

    public MovieControllerDisplay(MovieService movieService) {
        super(movieService);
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
     * Met à jour la taille de page en session puis redirige vers {@code /movie}
     * en conservant le mot-clé de recherche.
     *
     * @param newSize nouvelle taille de page (défaut : 5)
     * @param search  mot-clé de recherche courant
     * @return redirection vers {@code /cinema}
     */
    @GetMapping("/movie_updatesize")
    public String updatesize(@RequestParam(name = "size", defaultValue = "5") int newSize,
                             @RequestParam(name = "name", required = false, defaultValue = "") String search) {
        setSize(newSize);
        String targetUrl = UriComponentsBuilder.fromPath("/movie")
                .queryParam("name", search)
                .queryParam("size", this.size)
                .encode(java.nio.charset.StandardCharsets.UTF_8)
                .build()
                .toUriString();
        return "redirect:" + targetUrl;
    }
}
