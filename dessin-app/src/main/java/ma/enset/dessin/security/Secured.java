package ma.enset.dessin.security;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Protège une méthode : seul un utilisateur authentifié possédant
 * au moins un des rôles listés pourra l'appeler.
 *
 * Exemple :
 *   {@code @Secured(roles = {"ADMIN", "USER"})}
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Secured {
    String[] roles();
}
