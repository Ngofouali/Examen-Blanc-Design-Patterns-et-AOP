package ma.enset.dessin;

import ma.enset.dessin.core.Dessin;
import ma.enset.dessin.factory.FormeFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de sérialisation/désérialisation binaire d'un Dessin.
 */
class DessinSerializationTest {

    @Test
    @DisplayName("Un Dessin sérialisé puis désérialisé conserve ses figures")
    void serialiserPuisDeserialiser(@TempDir Path tmp) throws Exception {
        Dessin d = new Dessin();
        d.ajouterFigure(FormeFactory.creerCercle(0, 0, 5));
        d.ajouterFigure(FormeFactory.creerRectangle(1, 1, 3, 2));

        String fichier = tmp.resolve("dessin.bin").toString();
        d.serialiser(fichier);

        Dessin recharge = Dessin.deserialiser(fichier);
        assertNotNull(recharge);
        assertEquals(2, recharge.getFormes().size());
    }
}
