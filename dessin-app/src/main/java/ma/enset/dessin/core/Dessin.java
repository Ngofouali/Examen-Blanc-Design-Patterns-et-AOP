package ma.enset.dessin.core;

import ma.enset.dessin.security.Loggable;
import ma.enset.dessin.security.Role;
import ma.enset.dessin.security.Secured;
import ma.enset.dessin.strategy.TraitementStrategy;
import org.springframework.stereotype.Component;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Cœur de l'application : un Dessin agrège des Formes.
 *
 * Patterns présents :
 *  - Composite (via les Formes contenues, qui peuvent être des Groupes).
 *  - Strategy (champ {@code strategy} pour le traitement).
 *  - Memento implicite (Serializable) pour la sauvegarde binaire.
 *
 * Les annotations {@code @Loggable} et {@code @Secured} sont des marqueurs
 * pour les aspects (Spring AOP) — voir package aspects.
 *
 * Annoté {@code @Component} pour que Spring le gère et applique l'AOP.
 */
@Component
public class Dessin implements Serializable {

    private static final long serialVersionUID = 1L;

    private final List<Forme> formes = new ArrayList<>();
    private transient TraitementStrategy strategy;

    @Loggable
    @Secured(roles = {Role.ADMIN, Role.USER})
    public void ajouterFigure(Forme f) {
        formes.add(f);
    }

    @Loggable
    @Secured(roles = {Role.ADMIN})
    public void supprimerFigure(Forme f) {
        formes.remove(f);
    }

    @Loggable
    @Secured(roles = {Role.ADMIN, Role.USER})
    public void afficher() {
        System.out.println("---- Affichage du Dessin (" + formes.size() + " figure(s)) ----");
        formes.forEach(Forme::dessiner);
    }

    @Loggable
    public void setStrategy(TraitementStrategy strategy) {
        this.strategy = strategy;
    }

    @Loggable
    @Secured(roles = {Role.ADMIN, Role.USER})
    public void traiter() {
        if (strategy == null) {
            throw new IllegalStateException("Aucune stratégie de traitement définie. "
                    + "Appelez setStrategy(...) avant traiter().");
        }
        strategy.traiter(this);
    }

    @Loggable
    @Secured(roles = {Role.ADMIN})
    public void serialiser(String fichier) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fichier))) {
            oos.writeObject(this);
        }
    }

    public static Dessin deserialiser(String fichier) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichier))) {
            return (Dessin) ois.readObject();
        }
    }

    /** Vue non modifiable des figures (pour les stratégies). */
    public List<Forme> getFormes() {
        return Collections.unmodifiableList(formes);
    }

    public TraitementStrategy getStrategy() {
        return strategy;
    }
}
