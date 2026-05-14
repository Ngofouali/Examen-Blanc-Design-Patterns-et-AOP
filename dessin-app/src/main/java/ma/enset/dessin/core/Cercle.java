package ma.enset.dessin.core;

/**
 * Feuille du pattern Composite.
 * Surface  = π * R²
 * Périmètre = 2 * π * R
 */
public class Cercle extends Forme {

    private static final long serialVersionUID = 1L;

    private Point centre;
    private double rayon;

    public Cercle(Point centre, double rayon) {
        super();
        this.centre = centre;
        this.rayon = rayon;
    }

    @Override
    public double perimetre() {
        return 2 * Math.PI * rayon;
    }

    @Override
    public double surface() {
        return Math.PI * rayon * rayon;
    }

    @Override
    public void dessiner() {
        System.out.printf(
                "Cercle [centre=%s, R=%.2f, épaisseur=%d, couleurContour=0x%X, couleurRemplissage=0x%X]%n",
                centre, rayon, epaisseurContour, couleurContour, couleurRemplissage);
    }

    public Point getCentre() { return centre; }
    public double getRayon() { return rayon; }
    public void setCentre(Point centre) { this.centre = centre; }
    public void setRayon(double rayon)  { this.rayon = rayon; }
}
