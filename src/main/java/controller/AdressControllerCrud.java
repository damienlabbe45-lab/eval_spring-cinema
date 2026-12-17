package controller;

import entities.Adress;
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
 * Contrôleur web gérant le CRUD des adresses ({@link entities.Adress}).
 */
@Controller
public class AdressControllerCrud extends CinemaBaseController {

    public AdressControllerCrud(CinemaService cinemaService) {
        super(cinemaService);
    }

    /**
     * Affiche la liste complète des adresses.
     *
     * @param model modèle Thymeleaf
     * @return le nom de la vue {@code adress}
     */
    @GetMapping("/adress")
    public String showAdresses(Model model) {
        model.addAttribute("listAdress", cinemaService.findAllAdresses());
        return "adress";
    }

    /**
     * Affiche le formulaire de modification d'une adresse existante.
     *
     * @param addressId          identifiant de l'adresse à modifier
     * @param model              modèle Thymeleaf
     * @param redirectAttributes attributs flash si l'adresse est introuvable
     * @return le nom de la vue {@code edit_adress} ou une redirection vers {@code /adress}
     */
    @GetMapping("/edit_adress")
    public String showEditAdressForm(@RequestParam("addressId") Long addressId,
                                     Model model,
                                     RedirectAttributes redirectAttributes) {
        Adress adress = cinemaService.findAdressById(addressId);
        if (adress == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Adresse introuvable.");
            return "redirect:/adress";
        }

        model.addAttribute("adress", adress);
        return "edit_adress";
    }

    /**
     * Valide et met à jour une adresse existante.
     *
     * @param adress             adresse modifiée
     * @param bindingResult      résultat de validation Bean Validation
     * @param redirectAttributes attributs flash en cas de redirection
     * @param model              modèle Thymeleaf en cas d'erreur
     * @return redirection vers {@code /adress} ou réaffichage de {@code edit_adress}
     */
    @PostMapping("/edit_adress")
    public String updateAdress(@Valid @ModelAttribute("adress") Adress adress,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        if (bindingResult.hasErrors()) {
            return "edit_adress";
        }

        try {
            cinemaService.updateAdress(adress);
            redirectAttributes.addFlashAttribute("successMessage",
                    "L'adresse a bien été modifiée.");
            return "redirect:/adress";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage",
                    "Cette adresse existe déjà en base.");
            return "edit_adress";
        }
    }

    /**
     * Supprime une adresse si elle n'est pas référencée par un cinéma.
     *
     * @param addressId          identifiant de l'adresse à supprimer
     * @param redirectAttributes attributs flash pour le message de retour
     * @return redirection vers {@code /adress}
     */
    @PostMapping("/delete_adress")
    public String deleteAdress(@RequestParam("addressId") Long addressId,
                               RedirectAttributes redirectAttributes) {
        try {
            String deletedDetails = cinemaService.deleteAdress(addressId);
            if (deletedDetails != null) {
                redirectAttributes.addFlashAttribute("successMessage",
                        "L'adresse a bien été supprimée (" + deletedDetails + ").");
            } else {
                redirectAttributes.addFlashAttribute("errorMessage",
                        "Adresse introuvable.");
            }
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Impossible de supprimer cette adresse : elle est encore utilisée par un cinéma.");
        }
        return "redirect:/adress";
    }

    /**
     * Affiche le formulaire de création d'une nouvelle adresse.
     *
     * @param model modèle Thymeleaf
     * @return le nom de la vue {@code add_adress}
     */
    @GetMapping("/add_adress")
    public String showAddAdressForm(Model model) {
        model.addAttribute("adress", new Adress());
        return "add_adress";
    }

    /**
     * Valide et enregistre une nouvelle adresse.
     *
     * @param adress             nouvelle adresse à créer
     * @param bindingResult      résultat de validation Bean Validation
     * @param redirectAttributes attributs flash en cas de redirection
     * @param model              modèle Thymeleaf en cas d'erreur
     * @return redirection vers {@code /adress} ou réaffichage de {@code add_adress}
     */
    @PostMapping("/add_adress")
    public String addAdress(@Valid @ModelAttribute("adress") Adress adress,
                            BindingResult bindingResult,
                            RedirectAttributes redirectAttributes,
                            Model model) {
        if (bindingResult.hasErrors()) {
            return "add_adress";
        }

        try {
            cinemaService.addAdress(adress);
            redirectAttributes.addFlashAttribute("successMessage",
                    "L'adresse a bien été ajoutée.");
            return "redirect:/adress";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage",
                    "Cette adresse existe déjà en base.");
            return "add_adress";
        }
    }
}

