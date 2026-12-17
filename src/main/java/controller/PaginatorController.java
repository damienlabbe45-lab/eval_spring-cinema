package controller;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

/**
 * Composant de session stockant la taille de page courante pour les contrôleurs web,
 * bornée entre 2 et 11 éléments.
 */
@Component
@Scope(value = "session", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class PaginatorController {
    protected int size = 5;

    /**
     * Met à jour la taille de page si elle est comprise entre 2 et 11 inclus.
     *
     * @param size nouvelle taille de page souhaitée
     */
    public void setSize(Integer size) {
        if(size !=null && size >= 2 && size <= 11) this.size = size;
    }
}
