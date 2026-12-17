package utils;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.util.function.Function;

/**
 * Utilitaire de gestion de pagination et de tri pour les requêtes Spring Data JPA.
 * Ajuste automatiquement l'index de page lorsque la page demandée dépasse le nombre total de pages.
 */
public class PaginatorApp {
    private int current_page = 0;
    private int total_page;
    int size = 5;

    /**
     * Définit la taille de page si la valeur fournie est strictement positive.
     *
     * @param size nombre d'éléments par page souhaité
     */
    private void setSize(int size) {
        if (size > 0) {
            this.size = size;
        }
    }

    /**
     * Définit l'index de page courant s'il est supérieur ou égal à zéro.
     *
     * @param current_page index de page (commence à 0)
     */
    private void setCurrent_page(int current_page) {
        if (current_page >= 0) {
            this.current_page = current_page;
        }
    }

    /**
     * Met à jour le nombre total de pages si la valeur fournie est strictement positive.
     *
     * @param total_page nombre total de pages disponibles
     */
    private void setTotal_page(int total_page) {
        if (total_page > 0) {
            this.total_page = total_page;
        }
    }

    /**
     * Construit un paginateur avec un état initial de page, de total de pages et de taille.
     *
     * @param current_page index de page initial
     * @param total_page   nombre total de pages initial
     * @param size         taille de page initiale
     */
    public PaginatorApp(int current_page, int total_page, int size) {
        setSize(size);
        setCurrent_page(current_page);
        setTotal_page(total_page);
    }

    /**
     * Exécute une fonction de récupération paginée avec un tri optionnel et sécurise
     * le dépassement d'index de page.
     *
     * @param fetcher fonction prenant un {@link Pageable} et retournant une {@link Page} d'éléments
     * @param page    numéro de page demandé (0-indexé)
     * @param sortBy  propriété de tri optionnelle (tri non trié si vide ou null)
     * @param <T>     type des éléments contenus dans la page
     * @return la {@link Page} d'éléments correspondant à la requête et aux bornes valides
     */
    public <T> Page<T> navigate(Function<Pageable, Page<T>> fetcher, int page, String sortBy) {
        setCurrent_page(page);
        Sort sort = (sortBy != null && !sortBy.isBlank()) ? Sort.by(sortBy) : Sort.unsorted();
        Pageable pageable = PageRequest.of(current_page, size, sort);
        Page<T> result = fetcher.apply(pageable);
        setTotal_page(result.getTotalPages());

        if (result.getTotalPages() > 0 && current_page >= result.getTotalPages()) {
            current_page = result.getTotalPages() - 1;
            pageable = PageRequest.of(current_page, size, sort);
            result = fetcher.apply(pageable);
        }

        return result;
    }
}
