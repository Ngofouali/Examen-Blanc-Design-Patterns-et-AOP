package ma.enset.dessin.security;

/**
 * Liste des rôles connus de l'application.
 * Utilisée comme constantes pour éviter les chaînes magiques.
 */
public final class Role {

    public static final String ADMIN = "ADMIN";
    public static final String USER  = "USER";

    private Role() { }
}
