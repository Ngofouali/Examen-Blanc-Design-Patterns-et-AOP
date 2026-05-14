package ma.enset.dessin.core;

/**
 * Feuille du pattern Composite.
 * Surface  = L * H
 * Périmètre = 2 * (L + H)
 */
public class Rectangle extends Forme {

    private static final long serialVersionUID = 1L;

    private Point coin;
    private double largeur;
    private double hauteur;

    public Rectangle(Point coin, double largeur, double hauteur) {
        super();
        this.coin = coin;
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    @Override
    public double perimetre() {
        return 2 * (largeur + hauteur);
    }

    @Override
    public double surface() {
        return largeur * hauteur;
    }

    @Override
    public void dessiner() {
        System.out.printf(
                "Rectangle [coin=%s, L=%.2f, H=%.2f, épaisseur=%d, couleurContour=0x%X, couleurRemplissage=0x%X]%n",
                coin, largeur, hauteur, epaisseurContour, couleurContour, couleurRemplissage);
    }

    public Point getCoin()    { return coin; }
    public double getLargeur(){ return largeur; }
    public double getHauteur(){ return hauteur; }
    public void setCoin(Point coin)         { this.coin = coin; }
    public void setLargeur(double largeur)  { this.largeur = largeur; }
    public void setHauteur(double hauteur)  { this.hauteur = hauteur; }
}
