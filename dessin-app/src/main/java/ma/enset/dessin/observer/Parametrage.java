package ma.enset.dessin.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Configuration globale de l'application.
 *
 * Cumule deux patterns :
 *  - Singleton : une unique instance partagée.
 *  - Observer (sujet) : notifie tous les observateurs enregistrés
 *    à chaque modification d'un de ses attributs.
 */
public class Parametrage {

    private static volatile Parametrage instance;

    private int epaisseurContour    = 1;
    private int couleurContour      = 0x000000; // noir
    private int couleurRemplissage  = 0xFFFFFF; // blanc

    private final List<Observateur> observateurs = new ArrayList<>();

    private Parametrage() { }

    /** Accès thread-safe à l'instance unique. */
    public static Parametrage getInstance() {
        if (instance == null) {
            synchronized (Parametrage.class) {
                if (instance == null) {
                    instance = new Parametrage();
                }
            }
        }
        return instance;
    }

    public void addObservateur(Observateur o) {
        if (o != null && !observateurs.contains(o)) {
            observateurs.add(o);
        }
    }

    public void removeObservateur(Observateur o) {
        observateurs.remove(o);
    }

    /** Notifie tous les observateurs enregistrés. */
    private void notifierObservateurs() {
        for (Observateur o : observateurs) {
            o.update(this);
        }
    }

    public void setEpaisseurContour(int v) {
        this.epaisseurContour = v;
        notifierObservateurs();
    }

    public void setCouleurContour(int v) {
        this.couleurContour = v;
        notifierObservateurs();
    }

    public void setCouleurRemplissage(int v) {
        this.couleurRemplissage = v;
        notifierObservateurs();
    }

    public int getEpaisseurContour()    { return epaisseurContour; }
    public int getCouleurContour()      { return couleurContour; }
    public int getCouleurRemplissage()  { return couleurRemplissage; }

    public int nombreObservateurs()     { return observateurs.size(); }
}
