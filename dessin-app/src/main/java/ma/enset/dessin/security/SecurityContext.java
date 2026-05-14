package ma.enset.dessin.security;

/**
 * Contexte de sécurité — Singleton.
 *
 * Permet de stocker l'utilisateur authentifié pour la session courante.
 * L'aspect SecurityAspect interroge ce contexte avant chaque appel
 * de méthode annotée @Secured.
 */
public class SecurityContext {

    private static final SecurityContext INSTANCE = new SecurityContext();

    private User currentUser;

    private SecurityContext() { }

    public static SecurityContext getInstance() {
        return INSTANCE;
    }

    /** Connecte un utilisateur. */
    public void login(User user) {
        this.currentUser = user;
    }

    /** Déconnecte l'utilisateur courant. */
    public void logout() {
        this.currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isAuthenticated() {
        return currentUser != null;
    }
}
