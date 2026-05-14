package ma.enset.dessin.strategy;

import ma.enset.dessin.core.Dessin;
import ma.enset.dessin.core.Forme;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Stratégie : groupe les figures par couleur de contour
 * et affiche chaque groupe séparément.
 */
public class TraitementParCouleur implements TraitementStrategy {

    @Override
    public void traiter(Dessin dessin) {
        System.out.println(">> Traitement : groupement des figures par COULEUR de contour");

        Map<Integer, List<Forme>> parCouleur = dessin.getFormes().stream()
                .collect(Collectors.groupingBy(Forme::getCouleurContour));

        parCouleur.forEach((couleur, formes) -> {
            System.out.printf("--- Couleur 0x%X (%d figure(s)) ---%n", couleur, formes.size());
            formes.forEach(Forme::dessiner);
        });
    }
}
