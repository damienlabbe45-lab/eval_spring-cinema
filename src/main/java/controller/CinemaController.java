package controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import service.CinemaService;

@Controller
public class CinemaController extends PaginatorController{

    private final CinemaService cinemaService ;

    public CinemaController(CinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }

    @GetMapping("/update_size")
    public String updatesize(@RequestParam(name = "size", defaultValue = "5") int newSize){
        setSize(newSize);
        return "redirect:/cinema";
    }

    @GetMapping("/cinema")
    public String cinema(Model model,
                         @RequestParam(name = "page", defaultValue = "0") int page){
        model.addAttribute("listCinema",
                cinemaService.findAll(size, page));
        model.addAttribute("size", size);
        return "cinema";
    }
}
