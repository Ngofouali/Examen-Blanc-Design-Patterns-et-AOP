package ma.enset.dessin.core;

import ma.enset.dessin.observer.Observateur;
import ma.enset.dessin.observer.Parametrage;

import java.io.Serializable;

/**
 * Classe abstraite représentant une forme géométrique.
 *
 * Rôles design pattern :
 *  - Composant du pattern Composite : interface commune à Cercle, Rectangle et Groupe.
 *  - Observateur du pattern Observer : se met à jour quand Parametrage change.
 */
public abstract class Forme implements Observateur, Serializable {

    private static final long serialVersionUID = 1L;

    protected int epaisseurContour;
    protected int couleurContour;
    protected int couleurRemplissage;

    protected Forme() {
        Parametrage p = Parametrage.getInstance();
        this.epaisseurContour   = p.getEpaisseurContour();
        this.couleurContour     = p.getCouleurContour();
        this.couleurRemplissage = p.getCouleurRemplissage();
        p.addObservateur(this);
    }

    /** Périmètre de la forme. */
    public abstract double perimetre();

    /** Surface de la forme. */
    public abstract double surface();

    /** Représentation textuelle pour "dessiner" la forme. */
    public abstract void dessiner();

    /**
     * Callback du pattern Observer : appelé par Parametrage à chaque changement
     * pour ré-aligner les attributs visuels de la forme.
     */
    @Override
    public void update(Parametrage p) {
        this.epaisseurContour   = p.getEpaisseurContour();
        this.couleurContour     = p.getCouleurContour();
        this.couleurRemplissage = p.getCouleurRemplissage();
        System.out.println("[Observer] " + getClass().getSimpleName()
                + " mis à jour : épaisseur=" + epaisseurContour
                + ", contour=0x" + Integer.toHexString(couleurContour)
                + ", remplissage=0x" + Integer.toHexString(couleurRemplissage));
    }

    public int getEpaisseurContour()    { return epaisseurContour; }
    public int getCouleurContour()      { return couleurContour; }
    public int getCouleurRemplissage()  { return couleurRemplissage; }

    public void setEpaisseurContour(int v)    { this.epaisseurContour = v; }
    public void setCouleurContour(int v)      { this.couleurContour = v; }
    public void setCouleurRemplissage(int v)  { this.couleurRemplissage = v; }
}
