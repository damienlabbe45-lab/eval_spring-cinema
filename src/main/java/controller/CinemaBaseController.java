package controller;

import service.CinemaService;

/**
 * Contrôleur de base fournissant l'accès partagé au {@link CinemaService}
 * et héritant de la gestion de pagination de session via {@link PaginatorController}.
 */
public class CinemaBaseController extends PaginatorController {
    protected final CinemaService cinemaService;

    /**
     * Initialise le contrôleur avec le service métier des cinémas.
     *
     * @param cinemaService service gérant les opérations liées aux cinémas et adresses
     */
    public CinemaBaseController(CinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }
}
