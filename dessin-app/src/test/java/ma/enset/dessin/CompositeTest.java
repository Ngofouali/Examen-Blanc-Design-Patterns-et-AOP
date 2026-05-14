package ma.enset.dessin;

import ma.enset.dessin.core.Cercle;
import ma.enset.dessin.core.Groupe;
import ma.enset.dessin.core.Rectangle;
import ma.enset.dessin.factory.FormeFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests du pattern Composite : un groupe peut contenir
 * d'autres groupes, et les opérations s'agrègent récursivement.
 */
class CompositeTest {

    @Test
    @DisplayName("Un groupe imbriqué calcule correctement sa surface totale")
    void groupeAvecGroupesImbriquesCalculeSurfaceTotale() {
        Cercle c1     = FormeFactory.creerCercle(0, 0, 5);          // π·25
        Rectangle r1  = FormeFactory.creerRectangle(0, 0, 10, 4);   // 40

        Groupe sousGroupe = FormeFactory.creerGroupe("inner");
        sousGroupe.ajouter(c1);
        sousGroupe.ajouter(r1);

        Cercle c2 = FormeFactory.creerCercle(1, 1, 2);              // π·4

        Groupe racine = FormeFactory.creerGroupe("racine");
        racine.ajouter(sousGroupe);
        racine.ajouter(c2);

        double attendue = Math.PI * 25 + 40 + Math.PI * 4;
        assertEquals(attendue, racine.surface(), 1e-9);
    }

    @Test
    @DisplayName("Un groupe calcule correctement son périmètre total")
    void groupeCalculePerimetreTotal() {
        Groupe g = FormeFactory.creerGroupe("g");
        g.ajouter(FormeFactory.creerRectangle(0, 0, 4, 6));   // 20
        g.ajouter(FormeFactory.creerCercle(0, 0, 3));         // 6π

        double attendu = 20 + 6 * Math.PI;
        assertEquals(attendu, g.perimetre(), 1e-9);
    }

    @Test
    @DisplayName("L'opération retirer fonctionne sur un groupe")
    void retraitDuneFormeDuGroupe() {
        Cercle c = FormeFactory.creerCercle(0, 0, 1);
        Groupe g = FormeFactory.creerGroupe("g");
        g.ajouter(c);
        assertEquals(1, g.getFormes().size());

        g.retirer(c);
        assertEquals(0, g.getFormes().size());
    }
}
