package controller;

import entities.Adress;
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
public class CinemaControllerCrud extends CinemaBaseController{

    public CinemaControllerCrud(CinemaService cinemaService) {
        super(cinemaService);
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

    @PostMapping("/delete_cinema")
    public String deleteCinema(@RequestParam("cinemaId") Long cinemaId,
                               RedirectAttributes redirectAttributes) {
        String name = cinemaService.findNameCineema(cinemaId);
        try {
            String deletedDetails = cinemaService.deleteCinema(cinemaId);
            if (deletedDetails != null) {
                redirectAttributes.addFlashAttribute("successMessage",
                        "Le cinéma a bien été supprimé (" + deletedDetails + ").");
            } else {
                redirectAttributes.addFlashAttribute("errorMessage",
                        "Cinéma introuvable (Nom: " + name + ").");
            }
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Impossible de supprimer le cinéma " + name + ": des éléments liés existent encore en base.");
        }
        return "redirect:/cinema";
    }

    @GetMapping("/edit_cinema")
    public String showEditCinemaForm(@RequestParam("cinemaId") Long cinemaId,
                                     Model model,
                                     RedirectAttributes redirectAttributes) {
        Cinema cinema = cinemaService.findCinemaById(cinemaId);
        if (cinema == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Cinéma introuvable.");
            return "redirect:/cinema";
        }
        model.addAttribute("cinema", cinema);
        model.addAttribute("listAdress", cinemaService.findAllAdresses());
        return "edit_cinema";
    }

    @PostMapping("/edit_cinema")
    public String updateCinema(@RequestParam(name = "cinemaId", required = false) Long cinemaId,
                               @Valid @ModelAttribute("cinema") Cinema cinema,
                               BindingResult bindingResult,
                               @RequestParam(name = "addressId", required = false) Long addressId,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        if (cinemaId != null) {
            cinema.setCinemaID(cinemaId);
        }

        if (cinema.getCinemaID() == null) {
            model.addAttribute("errorMessage", "Identifiant du cinéma manquant.");
            model.addAttribute("listAdress", cinemaService.findAllAdresses());
            return "edit_cinema";
        }
        boolean hasNonAddressErrors = bindingResult.getFieldErrors().stream()
                .anyMatch(error -> !"adress".equals(error.getField()));

        if (hasNonAddressErrors) {
            model.addAttribute("listAdress", cinemaService.findAllAdresses());
            return "edit_cinema";
        }

        if (addressId == null) {
            model.addAttribute("errorMessage", "Veuillez sélectionner une adresse.");
            model.addAttribute("listAdress", cinemaService.findAllAdresses());
            return "edit_cinema";
        }

        Adress adress = new Adress();
        adress.setAddressId(addressId);
        cinema.setAdress(adress);

        try {
            cinemaService.updateCinema(cinema);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Le cinéma « " + cinema.getCinemaName() + " » a bien été modifié.");
            return "redirect:/cinema";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Cette adresse est déjà utilisée par un autre cinéma.");
            model.addAttribute("listAdress", cinemaService.findAllAdresses());
            return "edit_cinema";
        }
    }
}
