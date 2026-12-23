package tri.partie4;

/**
 * La grille des tarifs : un prix de base, plus un prix pour chaque kilo commencé.
 * Les trieurs lisent la grille pour chaque colis. Le directeur la change de temps en temps.
 */
public interface Grille {

    /** Le prix du transport d'un colis de ce poids (en grammes), en centimes. */
    int prix(int poids) throws InterruptedException;

    /** Remplace la grille par une nouvelle grille. */
    void changer(int nouvelleBase, int nouveauParKilo) throws InterruptedException;

    /** Le nombre de kilos commencés : 1 pour 1 à 1000 g, 2 pour 1001 à 2000 g, etc. */
    static int kilos(int poids) {
        return (poids + 999) / 1000;
    }
}
