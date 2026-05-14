package ma.enset.dessin.observer;

/**
 * Interface du pattern Observer.
 * Toute classe qui souhaite être notifiée d'un changement de Parametrage
 * doit implémenter cette interface.
 */
public interface Observateur {
    /**
     * Méthode de mise à jour appelée par le sujet (Parametrage).
     *
     * @param p l'instance de Parametrage qui a changé
     */
    void update(Parametrage p);
}
