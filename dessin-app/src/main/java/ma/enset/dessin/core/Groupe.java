package ma.enset.dessin.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Composite du pattern Composite.
 *
 * Un Groupe est lui-même une Forme : il peut contenir d'autres formes
 * (cercles, rectangles, ou d'autres groupes), ce qui permet la récursivité.
 *
 * Les opérations perimetre() et surface() agrègent récursivement
 * les valeurs des éléments contenus.
 */
public class Groupe extends Forme {

    private static final long serialVersionUID = 1L;

    private final List<Forme> formes = new ArrayList<>();
    private String nom;

    public Groupe(String nom) {
        super();
        this.nom = nom;
    }

    public void ajouter(Forme f) {
        formes.add(f);
    }

    public void retirer(Forme f) {
        formes.remove(f);
    }

    public List<Forme> getFormes() {
        return Collections.unmodifiableList(formes);
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    @Override
    public double perimetre() {
        return formes.stream().mapToDouble(Forme::perimetre).sum();
    }

    @Override
    public double surface() {
        return formes.stream().mapToDouble(Forme::surface).sum();
    }

    @Override
    public void dessiner() {
        System.out.println("== Début groupe : " + nom + " ==");
        formes.forEach(Forme::dessiner);
        System.out.println("== Fin groupe : " + nom + " ==");
    }
}
