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

/**
 * Contrôleur web gérant la création, la modification et la suppression des cinémas.
 */
@Controller
public class CinemaControllerCrud extends CinemaBaseController {

    public CinemaControllerCrud(CinemaService cinemaService) {
        super(cinemaService);
    }

    /**
     * Affiche le formulaire de création d'un cinéma avec la liste des adresses disponibles.
     *
     * @param model modèle Thymeleaf
     * @return le nom de la vue {@code add_cinema}
     */
    @GetMapping("/add_cinema")
    public String showAddCinemaForm(Model model) {
        model.addAttribute("cinema", new Cinema());
        model.addAttribute("listAdress", cinemaService.findAllAdresses());
        return "add_cinema";
    }

    /**
     * Valide et enregistre un nouveau cinéma associé à une adresse existante.
     *
     * @param cinema             données du cinéma soumises
     * @param bindingResult      résultat de validation Bean Validation
     * @param addressId          identifiant de l'adresse sélectionnée
     * @param redirectAttributes attributs flash en cas de redirection
     * @param model              modèle Thymeleaf en cas de réaffichage du formulaire
     * @return redirection vers {@code /cinema} ou réaffichage de {@code add_cinema}
     */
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

    /**
     * Supprime un cinéma par son identifiant et prépare un message flash de succès ou d'erreur.
     *
     * @param cinemaId           identifiant du cinéma à supprimer
     * @param redirectAttributes attributs flash pour le message de retour
     * @return redirection vers {@code /cinema}
     */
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

    /**
     * Charge un cinéma existant pour affichage dans le formulaire d'édition.
     *
     * @param cinemaId           identifiant du cinéma à modifier
     * @param model              modèle Thymeleaf
     * @param redirectAttributes attributs flash si le cinéma est introuvable
     * @return le nom de la vue {@code edit_cinema} ou une redirection vers {@code /cinema}
     */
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

    /**
     * Valide et met à jour les informations d'un cinéma existant.
     *
     * @param cinemaId           identifiant optionnel du cinéma passé en paramètre
     * @param cinema             données mises à jour du cinéma
     * @param bindingResult      résultat de validation Bean Validation
     * @param addressId          identifiant de l'adresse sélectionnée
     * @param redirectAttributes attributs flash en cas de redirection
     * @param model              modèle Thymeleaf en cas de réaffichage du formulaire
     * @return redirection vers {@code /cinema} ou réaffichage de {@code edit_cinema}
     */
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