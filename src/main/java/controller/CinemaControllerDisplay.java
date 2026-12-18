package controller;


import entities.Cinema;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.util.UriComponentsBuilder;
import service.CinemaService;

/**
 * Contrôleur web gérant la consultation et la recherche paginée des cinémas
 * ainsi que la modification de la taille de page.
 */
@Controller
public class CinemaControllerDisplay extends CinemaBaseController {

    public CinemaControllerDisplay(CinemaService cinemaService) {
        super(cinemaService);
    }

    /**
     * Fournit l'URL cible par défaut des formulaires de recherche.
     *
     * @return le chemin {@code /cinema}
     */
    @ModelAttribute("searchAction")
    public String defaultSearchAction() {
        return "/cinema";
    }

    /**
     * Affiche la première page des cinémas sur {@code /index}.
     *
     * @param model modèle Thymeleaf
     * @return le nom de la vue {@code cinema}
     */
    @GetMapping("/index")
    public String index(Model model) {
        model.addAttribute("listCinema", cinemaService.findAll(size, 0));
        return "cinema";
    }

    /**
     * Met à jour la taille de page en session puis redirige vers {@code /cinema}
     * en conservant le mot-clé de recherche.
     *
     * @param newSize nouvelle taille de page (défaut : 5)
     * @param search  mot-clé de recherche courant
     * @return redirection vers {@code /cinema}
     */
    @GetMapping("/cinema_updatesize")
    public String updatesize(@RequestParam(name = "size", defaultValue = "5") int newSize,
                             @RequestParam(name = "keyword" , required =false, defaultValue = "") String search) {
        setSize(newSize);
        UriComponentsBuilder url = UriComponentsBuilder.fromPath("/cinema")
                .queryParam("size", this.size)
                .queryParam("keyword", search)
                .encode(java.nio.charset.StandardCharsets.UTF_8);
        return "redirect:" + url.build().toUriString();
    }

    /**
     * Affiche la liste paginée des cinémas, filtrée ou non par mot-clé.
     *
     * @param model   modèle Thymeleaf
     * @param page    index de page (défaut : 0)
     * @param keyword mot-clé de recherche optionnel
     * @return le nom de la vue {@code cinema}
     */
    @GetMapping("/cinema")
    public String cinema(Model model,
                         @RequestParam(name = "page", defaultValue = "0") int page,
                         @RequestParam(name = "keyword", required = false) String keyword) {
        String trimmedKeyword = (keyword != null) ? keyword.trim() : "";

        Page<Cinema> listCinema = trimmedKeyword.isEmpty()
                ? cinemaService.findAll(size, page)
                : cinemaService.findCinema(trimmedKeyword, page, size);

        model.addAttribute("listCinema", listCinema);
        model.addAttribute("size", size);
        model.addAttribute("keyword", trimmedKeyword);
        return "cinema";
    }
}
