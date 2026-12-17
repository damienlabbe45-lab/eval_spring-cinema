package service;

import dao.AdressRepository;
import dao.CinemaRepository;
import entities.Adress;
import entities.Cinema;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import utils.PaginatorApp;

import java.util.List;

/**
 * Service métier gérant les opérations sur les cinémas et les adresses
 * en s'appuyant sur {@link CinemaRepository}, {@link AdressRepository} et {@link utils.PaginatorApp}.
 */
@Service
public class CinemaService {
    private final CinemaRepository cinemaRepository;

    private final AdressRepository adressRepository;

    /**
     * Initialise le service avec les dépôts de cinémas et d'adresses.
     *
     * @param cinemaRepository dépôt d'accès aux données des cinémas
     * @param adressRepository dépôt d'accès aux données des adresses
     */
    public CinemaService(CinemaRepository cinemaRepository, AdressRepository adressRepository) {
        this.cinemaRepository = cinemaRepository;
        this.adressRepository = adressRepository;
    }

    /**
     * Récupère une page de cinémas triée par identifiant de cinéma.
     *
     * @param size nombre d'éléments par page
     * @param page index de la page demandée (0-indexé)
     * @return une page de {@link Cinema}
     */
    public Page<Cinema> findAll(int size, int page) {
        PaginatorApp paginator = new PaginatorApp(page, 0, size);
        return paginator.navigate(pageable -> cinemaRepository.findAll(pageable),
                page, "cinemaID");
    }

    /**
     * Recherche de manière paginée des cinémas correspondant à un mot-clé.
     *
     * @param value mot-clé de recherche
     * @param page  index de la page demandée (0-indexé)
     * @param size  nombre d'éléments par page
     * @return une page de {@link Cinema} correspondant au critère
     */
    public Page<Cinema> findCinema(String value, int page, int size) {
        PaginatorApp paginator = new PaginatorApp(page, 0,  size);
        return paginator.navigate( pageable -> cinemaRepository.findCinemaByNameOrOther(value,
                pageable), page, null);
    }

    /**
     * Supprime une adresse par son identifiant si elle existe.
     *
     * @param id identifiant de l'adresse à supprimer
     * @return une description textuelle de l'adresse supprimée, ou {@code null} si introuvable
     */
    public String deleteAdress(Long id){
        Adress adress = adressRepository.findByAddressId(id);
        if(adress != null){
            String details = adress.toString();
            adressRepository.deleteByAddressId(id);
            return details;
        }
        return null;
    }

    /**
     * Supprime un cinéma par son identifiant s'il existe.
     *
     * @param cinemaId identifiant du cinéma à supprimer
     * @return le nom du cinéma supprimé, ou {@code null} si introuvable
     */
    public String deleteCinema(Long cinemaId){
        Cinema cinema = cinemaRepository.findCinemaByCinemaID(cinemaId);
        if(cinema != null){
            String details = cinema.getCinemaName();
            cinemaRepository.deleteById(cinemaId);
            return details;
        }
        return null;
    }

    /**
     * Insère un nouveau cinéma associé à une adresse existante.
     *
     * @param cinemaName nom du cinéma à créer
     * @param addressId  identifiant de l'adresse associée
     */
    public void addCinema(String cinemaName, Long addressId) {
        cinemaRepository.insertCinema(cinemaName, addressId);
    }

    /**
     * Insère une nouvelle adresse en base de données.
     *
     * @param adress adresse contenant la ville, la rue et le code postal
     */
    public void addAdress(Adress adress){
        adressRepository.insertAdress(adress.getCity(),adress.getStreet(),adress.getPostalCode());
    }

    /**
     * Met à jour les champs d'une adresse existante à partir de son identifiant.
     *
     * @param adress adresse contenant l'identifiant et les nouvelles valeurs
     */
    public void updateAdress(Adress adress){
        adressRepository.updateAdressById(adress.getAddressId(),
                adress.getCity(),
                adress.getStreet(),
                adress.getPostalCode());
    }

    /**
     * Met à jour le nom et l'adresse d'un cinéma existant.
     *
     * @param cinema cinéma contenant l'identifiant, le nom et l'adresse cible
     */
    public void updateCinema(Cinema cinema){
        cinemaRepository.updateCinema(
                cinema.getCinemaID(),
                cinema.getCinemaName(),
                cinema.getAdress().getAddressId()
        );
    }

    /**
     * Récupère l'ensemble des adresses enregistrées.
     *
     * @return la liste de toutes les {@link Adress}
     */
    public List<Adress> findAllAdresses() {
        return adressRepository.findAll();
    }

    /**
     * Récupère le nom d'un cinéma à partir de son identifiant.
     *
     * @param cinemaId identifiant du cinéma
     * @return le nom du cinéma trouvé
     */
    public String findNameCineema(Long cinemaId){
        return cinemaRepository.findCinemaByCinemaID(cinemaId).getCinemaName();
    }

    /**
     * Recherche un cinéma par son identifiant.
     *
     * @param cinemaId identifiant du cinéma
     * @return le {@link Cinema} correspondant, ou {@code null} s'il n'existe pas
     */
    public Cinema findCinemaById(Long cinemaId) {
        return cinemaRepository.findCinemaByCinemaID(cinemaId);
    }

    /**
     * Recherche une adresse par son identifiant.
     *
     * @param id identifiant de l'adresse
     * @return l'{@link Adress} correspondante, ou {@code null} si elle n'existe pas
     */
    public Adress findAdressById(Long id) {
        return adressRepository.findByAddressId(id);
    }
}
