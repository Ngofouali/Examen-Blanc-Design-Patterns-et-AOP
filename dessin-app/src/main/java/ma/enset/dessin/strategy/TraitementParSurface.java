package ma.enset.dessin.strategy;

import ma.enset.dessin.core.Dessin;
import ma.enset.dessin.core.Forme;

import java.util.Comparator;

/**
 * Stratégie : affiche les figures du dessin triées par surface croissante.
 */
public class TraitementParSurface implements TraitementStrategy {

    @Override
    public void traiter(Dessin dessin) {
        System.out.println(">> Traitement : tri des figures par SURFACE croissante");
        dessin.getFormes().stream()
              .sorted(Comparator.comparingDouble(Forme::surface))
              .forEach(f -> {
                  f.dessiner();
                  System.out.printf("   surface = %.3f%n", f.surface());
              });
    }
}
