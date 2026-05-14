package ma.enset.dessin.strategy;

import ma.enset.dessin.core.Dessin;
import ma.enset.dessin.core.Forme;

import java.util.Comparator;

/**
 * Stratégie : affiche les figures du dessin triées par périmètre croissant.
 */
public class TraitementParPerimetre implements TraitementStrategy {

    @Override
    public void traiter(Dessin dessin) {
        System.out.println(">> Traitement : tri des figures par PÉRIMÈTRE croissant");
        dessin.getFormes().stream()
              .sorted(Comparator.comparingDouble(Forme::perimetre))
              .forEach(f -> {
                  f.dessiner();
                  System.out.printf("   périmètre = %.3f%n", f.perimetre());
              });
    }
}
