package ma.enset.dessin.factory;

import ma.enset.dessin.core.Cercle;
import ma.enset.dessin.core.Groupe;
import ma.enset.dessin.core.Point;
import ma.enset.dessin.core.Rectangle;

/**
 * Fabrique des formes — pattern Factory Method.
 *
 * Centralise et encapsule la logique de création des objets du modèle,
 * ce qui simplifie l'ajout de nouvelles formes et la maintenance.
 */
public final class FormeFactory {

    private FormeFactory() { }

    public static Cercle creerCercle(double x, double y, double rayon) {
        return new Cercle(new Point(x, y), rayon);
    }

    public static Rectangle creerRectangle(double x, double y, double largeur, double hauteur) {
        return new Rectangle(new Point(x, y), largeur, hauteur);
    }

    public static Groupe creerGroupe(String nom) {
        return new Groupe(nom);
    }
}
