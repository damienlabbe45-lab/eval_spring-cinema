package controller;

import service.CinemaService;

public class CinemaBaseController extends PaginatorController{
    protected final CinemaService cinemaService ;

    public CinemaBaseController(CinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }
}
