package controller;

import entities.Cinema;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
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

    @GetMapping("/add_cinema")
    public String showAddCinemaForm(Model model) {
        model.addAttribute("cinema", new Cinema());
        model.addAttribute("listAdress", cinemaService.findAllAdresses());
        return "add_cinema";
    }

    @PostMapping("/add_cinema")
    public String addCinema(@Valid @ModelAttribute("cinema") Cinema cinema,
                            BindingResult bindingResult,
                            @RequestParam(name = "addressId", required = false) Long addressId,
                            RedirectAttributes redirectAttributes,
                            Model model) {
        boolean hasNonAddressErrors = bindingResult.getFieldErrors().stream()
                .anyMatch(error -> !"adress".equals(error.getField()));

        if (hasNonAddressErrors) {
            model.addAttribute("listAdress", cinemaService.findAllAdresses());
            return "add_cinema";
        }

        if (addressId == null) {
            model.addAttribute("errorMessage", "Veuillez sélectionner une adresse.");
            model.addAttribute("listAdress", cinemaService.findAllAdresses());
            return "add_cinema";
        }

        try {
            cinemaService.addCinema(cinema.getCinemaName(), addressId);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Le cinéma « " + cinema.getCinemaName() + " » a bien été ajouté.");
            return "redirect:/cinema";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Ce cinéma existe déjà pour cette adresse.");
            model.addAttribute("listAdress", cinemaService.findAllAdresses());
            return "add_cinema";
        }
    }
}
