package ma.enset.dessin;

import ma.enset.dessin.core.Dessin;
import ma.enset.dessin.factory.FormeFactory;
import ma.enset.dessin.strategy.TraitementParCouleur;
import ma.enset.dessin.strategy.TraitementParPerimetre;
import ma.enset.dessin.strategy.TraitementParSurface;
import ma.enset.dessin.strategy.TraitementStrategy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests du pattern Strategy : la stratégie utilisée par Dessin
 * peut être remplacée à l'exécution.
 *
 * NB : ce test instancie Dessin directement (pas via Spring) pour
 * tester uniquement le swap de stratégie, sans AOP de sécurité.
 */
class StrategyTest {

    @Test
    @DisplayName("La stratégie est conservée après assignation")
    void laStrategieEstStockee() {
        Dessin d = new Dessin();
        TraitementStrategy s = new TraitementParSurface();

        d.setStrategy(s);
        assertSame(s, d.getStrategy());
    }

    @Test
    @DisplayName("Appeler traiter() sans stratégie lève IllegalStateException")
    void traiterSansStrategieEchoue() {
        Dessin d = new Dessin();
        assertThrows(IllegalStateException.class, d::traiter);
    }

    @Test
    @DisplayName("On peut changer de stratégie dynamiquement")
    void changementDynamiqueDeStrategie() {
        Dessin d = new Dessin();
        d.ajouterFigure(FormeFactory.creerCercle(0, 0, 5));
        d.ajouterFigure(FormeFactory.creerRectangle(0, 0, 8, 3));

        d.setStrategy(new TraitementParSurface());
        assertDoesNotThrow(d::traiter);

        d.setStrategy(new TraitementParPerimetre());
        assertDoesNotThrow(d::traiter);

        d.setStrategy(new TraitementParCouleur());
        assertDoesNotThrow(d::traiter);
    }
}
