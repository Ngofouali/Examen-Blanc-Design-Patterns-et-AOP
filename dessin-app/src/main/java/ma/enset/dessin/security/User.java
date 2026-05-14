package ma.enset.dessin.security;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Représente un utilisateur de l'application,
 * caractérisé par un identifiant, un mot de passe et un ensemble de rôles.
 */
public class User {

    private final String username;
    private final String password;
    private final Set<String> roles;

    public User(String username, String password, Set<String> roles) {
        this.username = username;
        this.password = password;
        this.roles = new HashSet<>(roles);
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }

    /** Vue non modifiable des rôles. */
    public Set<String> getRoles() {
        return Collections.unmodifiableSet(roles);
    }

    public boolean possedeRole(String role) {
        return roles.contains(role);
    }
}
