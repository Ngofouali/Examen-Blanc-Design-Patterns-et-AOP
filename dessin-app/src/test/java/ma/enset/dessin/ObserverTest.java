package ma.enset.dessin;

import ma.enset.dessin.core.Cercle;
import ma.enset.dessin.core.Rectangle;
import ma.enset.dessin.factory.FormeFactory;
import ma.enset.dessin.observer.Parametrage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests du pattern Observer : toute modification du Parametrage
 * doit être propagée aux figures enregistrées.
 */
class ObserverTest {

    @Test
    @DisplayName("Modifier l'épaisseur du Parametrage met à jour toutes les figures")
    void modifierEpaisseurNotifieFigures() {
        Cercle c = FormeFactory.creerCercle(0, 0, 3);
        Rectangle r = FormeFactory.creerRectangle(0, 0, 4, 5);

        int nouvelle = c.getEpaisseurContour() + 10;
        Parametrage.getInstance().setEpaisseurContour(nouvelle);

        assertEquals(nouvelle, c.getEpaisseurContour());
        assertEquals(nouvelle, r.getEpaisseurContour());
    }

    @Test
    @DisplayName("Modifier la couleur du contour propage la couleur aux figures")
    void modifierCouleurContourNotifieFigures() {
        Cercle c = FormeFactory.creerCercle(0, 0, 1);
        int nouvelleCouleur = 0xABCDEF;

        Parametrage.getInstance().setCouleurContour(nouvelleCouleur);

        assertEquals(nouvelleCouleur, c.getCouleurContour());
    }
}
