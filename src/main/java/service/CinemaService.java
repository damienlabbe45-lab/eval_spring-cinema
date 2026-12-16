package service;

import dao.AdressRepository;
import dao.CinemaRepository;
import entities.Adress;
import entities.Cinema;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import utils.PaginatorApp;

import java.util.List;

@Service
public class CinemaService {
    private final CinemaRepository cinemaRepository;

    private final AdressRepository adressRepository;

    public CinemaService(CinemaRepository cinemaRepository, AdressRepository adressRepository) {
        this.cinemaRepository = cinemaRepository;
        this.adressRepository = adressRepository;
    }

    public Page<Cinema> findAll(int size, int page) {
        PaginatorApp paginator = new PaginatorApp(page, 0, size);
        return paginator.navigate(pageable -> cinemaRepository.findAll(pageable),
                page, "cinemaID");
    }

    public Page<Cinema> findCinema(String value, int page, int size) {
        PaginatorApp paginator = new PaginatorApp(page, 0,  size);
        return paginator.navigate( pageable -> cinemaRepository.findCinemaByNameOrOther(value,
                pageable), page, null);
    }

    public String deleteAdress(Long id){
        Adress adress = adressRepository.findByAddressId(id);
        if(adress != null){
            String details = adress.toString();
            adressRepository.deleteByAddressId(id);
            return details;
        }
        return null;
    }

    public String deleteCinema(Long cinemaId){
        Cinema cinema = cinemaRepository.findCinemaByCinemaID(cinemaId);
        if(cinema != null){
            String details = cinema.getCinemaName();
            cinemaRepository.deleteById(cinemaId);
            return details;
        }
        return null;
    }

    public void addCinema(String cinemaName, Long addressId) {
        cinemaRepository.insertCinema(cinemaName, addressId);
    }

    public void addAdress(Adress adress){
        adressRepository.insertAdress(adress.getCity(),adress.getStreet(),adress.getPostalCode());
    }

    public void updateAdress(Adress adress){
        adressRepository.updateAdressById(adress.getAddressId(),
                adress.getCity(),
                adress.getStreet(),
                adress.getPostalCode());
    }

    public void updateCinema(Cinema cinema){
        cinemaRepository.updateCinema(
                cinema.getCinemaID(),
                cinema.getCinemaName(),
                cinema.getAdress().getAddressId()
        );
    }
    public List<Adress> findAllAdresses() {
        return adressRepository.findAll();
    }

    public String findNameCineema(Long cinemaId){
        return cinemaRepository.findCinemaByCinemaID(cinemaId).getCinemaName();
    }

    public Cinema findCinemaById(Long cinemaId) {
        return cinemaRepository.findCinemaByCinemaID(cinemaId);
    }
    public Adress findAdressById(Long id) {
        return adressRepository.findByAddressId(id);
    }
}
