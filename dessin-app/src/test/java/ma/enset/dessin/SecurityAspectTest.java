package ma.enset.dessin;

import ma.enset.dessin.config.AppConfig;
import ma.enset.dessin.core.Dessin;
import ma.enset.dessin.factory.FormeFactory;
import ma.enset.dessin.security.Role;
import ma.enset.dessin.security.SecurityContext;
import ma.enset.dessin.security.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test d'intégration des aspects Spring AOP (sécurité + logging).
 *
 * Le bean Dessin est récupéré depuis le contexte Spring pour bénéficier
 * du proxy AOP qui intercepte les méthodes annotées.
 */
class SecurityAspectTest {

    private AnnotationConfigApplicationContext ctx;
    private Dessin dessin;

    @BeforeEach
    void setUp() {
        ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        dessin = ctx.getBean(Dessin.class);
        SecurityContext.getInstance().logout();
    }

    @AfterEach
    void tearDown() {
        SecurityContext.getInstance().logout();
        ctx.close();
    }

    @Test
    @DisplayName("Sans authentification, l'accès est refusé")
    void sansAuthAccesRefuse() {
        assertThrows(SecurityException.class, dessin::afficher);
    }

    @Test
    @DisplayName("Un USER peut afficher mais pas supprimer")
    void userPeutAfficherPasSupprimer() {
        SecurityContext.getInstance().login(
                new User("alice", "1234", Set.of(Role.USER)));

        assertDoesNotThrow(dessin::afficher);

        var fig = FormeFactory.creerCercle(0, 0, 1);
        dessin.ajouterFigure(fig);
        assertThrows(SecurityException.class, () -> dessin.supprimerFigure(fig));
    }

    @Test
    @DisplayName("Un ADMIN peut tout faire")
    void adminPeutTout() {
        SecurityContext.getInstance().login(
                new User("bob", "admin", Set.of(Role.ADMIN)));

        var fig = FormeFactory.creerCercle(0, 0, 1);
        assertDoesNotThrow(() -> dessin.ajouterFigure(fig));
        assertDoesNotThrow(() -> dessin.supprimerFigure(fig));
    }
}
