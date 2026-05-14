package ma.enset.dessin;

import ma.enset.dessin.config.AppConfig;
import ma.enset.dessin.core.Cercle;
import ma.enset.dessin.core.Dessin;
import ma.enset.dessin.core.Groupe;
import ma.enset.dessin.core.Rectangle;
import ma.enset.dessin.factory.FormeFactory;
import ma.enset.dessin.observer.Parametrage;
import ma.enset.dessin.security.Role;
import ma.enset.dessin.security.SecurityContext;
import ma.enset.dessin.security.User;
import ma.enset.dessin.strategy.TraitementParCouleur;
import ma.enset.dessin.strategy.TraitementParPerimetre;
import ma.enset.dessin.strategy.TraitementParSurface;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Set;

/**
 * Classe principale — point d'entrée de l'application.
 *
 * Présente un scénario complet illustrant :
 *  - le pattern Composite (groupes imbriqués),
 *  - le pattern Observer (Parametrage notifie les figures),
 *  - le pattern Strategy (changement dynamique d'algorithme),
 *  - les aspects techniques (logging + sécurité).
 */
public class Application {

    public static void main(String[] args) throws Exception {

        try (var ctx = new AnnotationConfigApplicationContext(AppConfig.class)) {

            Dessin dessin = ctx.getBean(Dessin.class);

            sectionTitre("1. Tentative d'accès SANS authentification");
            try {
                dessin.afficher();
            } catch (SecurityException e) {
                System.out.println("✔ Sécurité OK — " + e.getMessage());
            }

            sectionTitre("2. Connexion utilisateur USER (alice)");
            SecurityContext.getInstance().login(
                    new User("alice", "1234", Set.of(Role.USER)));

            Cercle c1 = FormeFactory.creerCercle(0, 0, 5);
            Rectangle r1 = FormeFactory.creerRectangle(1, 1, 4, 3);
            Cercle c2 = FormeFactory.creerCercle(10, 10, 2);

            dessin.ajouterFigure(c1);
            dessin.ajouterFigure(r1);
            dessin.ajouterFigure(c2);
            dessin.afficher();

            sectionTitre("3. Tentative de suppression (réservée à ADMIN)");
            try {
                dessin.supprimerFigure(c2);
            } catch (SecurityException e) {
                System.out.println("✔ Sécurité OK — " + e.getMessage());
            }

            sectionTitre("4. Notification Observer : changement de paramétrage");
            Parametrage.getInstance().setEpaisseurContour(5);
            Parametrage.getInstance().setCouleurContour(0xFF0000); // rouge

            sectionTitre("5. Test Composite : groupe imbriqué");
            Groupe groupeA = FormeFactory.creerGroupe("groupeA");
            groupeA.ajouter(FormeFactory.creerCercle(0, 0, 3));
            groupeA.ajouter(FormeFactory.creerRectangle(0, 0, 6, 2));

            Groupe groupeRacine = FormeFactory.creerGroupe("racine");
            groupeRacine.ajouter(groupeA);
            groupeRacine.ajouter(FormeFactory.creerCercle(5, 5, 1));

            System.out.printf("Surface totale groupeRacine = %.3f%n", groupeRacine.surface());
            System.out.printf("Périmètre total groupeRacine = %.3f%n", groupeRacine.perimetre());
            groupeRacine.dessiner();

            sectionTitre("6. Connexion ADMIN (bob) et changement de stratégie");
            SecurityContext.getInstance().login(
                    new User("bob", "admin", Set.of(Role.ADMIN)));

            dessin.setStrategy(new TraitementParSurface());
            dessin.traiter();

            dessin.setStrategy(new TraitementParPerimetre());
            dessin.traiter();

            dessin.setStrategy(new TraitementParCouleur());
            dessin.traiter();

            sectionTitre("7. Sérialisation binaire (ADMIN)");
            String fichier = "dessin.bin";
            dessin.serialiser(fichier);
            System.out.println("Dessin sérialisé dans " + fichier);

            Dessin rechargé = Dessin.deserialiser(fichier);
            System.out.println("Dessin rechargé : " + rechargé.getFormes().size() + " figure(s)");

            sectionTitre("8. Suppression de figure (ADMIN, autorisé)");
            dessin.supprimerFigure(c2);
            System.out.println("Figures restantes : " + dessin.getFormes().size());

            SecurityContext.getInstance().logout();
        }
    }

    private static void sectionTitre(String t) {
        System.out.println();
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println("  " + t);
        System.out.println("════════════════════════════════════════════════════════");
    }
}
