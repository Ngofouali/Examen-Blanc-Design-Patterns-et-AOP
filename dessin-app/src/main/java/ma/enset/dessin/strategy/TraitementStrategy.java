package ma.enset.dessin.strategy;

import ma.enset.dessin.core.Dessin;

/**
 * Interface du pattern Strategy.
 *
 * Chaque implémentation est un algorithme de traitement du dessin
 * (tri par surface, par périmètre, par couleur, etc.).
 * L'objet Dessin référence une instance et peut la remplacer
 * dynamiquement via setStrategy(...).
 */
public interface TraitementStrategy {

    /**
     * Exécute l'algorithme de traitement sur le dessin fourni.
     *
     * @param dessin le dessin à traiter
     */
    void traiter(Dessin dessin);
}
