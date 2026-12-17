package controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import service.MovieService;

@Controller
public class MovieController extends PaginatorController{

    MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }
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
