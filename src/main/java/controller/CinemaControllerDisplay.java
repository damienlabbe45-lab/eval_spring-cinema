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

@Controller
public class CinemaControllerDisplay extends CinemaBaseController{

    public CinemaControllerDisplay(CinemaService cinemaService) {
        super(cinemaService);
    }

    @ModelAttribute("searchAction")
    public String defaultSearchAction() {
        return "/cinema";
    }

    @GetMapping("/index")
    public String index(Model model) {
        model.addAttribute("listCinema", cinemaService.findAll(size, 0));
        return "cinema";
    }

    @GetMapping("/update_size")
    public String updatesize(@RequestParam(name = "size", defaultValue = "5") int newSize,
                             @RequestParam(name = "keyword" , required =false, defaultValue = "") String search){
        setSize(newSize);
        UriComponentsBuilder url = UriComponentsBuilder.fromPath("/cinema")
                .queryParam("keyword", search);
        return "redirect:" + url.build().toUriString();
    }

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
