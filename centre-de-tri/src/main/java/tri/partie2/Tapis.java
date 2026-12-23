package tri.partie2;

import java.util.LinkedList;

import tri.Colis;

/**
 * Le tapis roulant entre les camions et les trieurs. Il a un nombre de places limité.
 * Les camions posent les colis au bout du tapis, les trieurs prennent le colis le plus ancien.
 */
public class Tapis {
    private final LinkedList<Colis> colis = new LinkedList<>();
    private final int capacite;
    private boolean ferme = false;

    public Tapis(int capacite) {
        this.capacite = capacite;
    }

    /**
     * Pose un colis au bout du tapis. Si le tapis est plein, attend qu'une place se libère.
     * Lance une IllegalStateException si le tapis est fermé.
     */
    public void deposer(Colis c) throws InterruptedException {
        // TODO (question 5)
        throw new UnsupportedOperationException("deposer : à écrire (question 5)");
    }

    /**
     * Prend le colis le plus ancien du tapis. Si le tapis est vide, attend qu'un colis arrive.
     * Renvoie null quand le tapis est fermé et vide : la journée est finie.
     */
    public Colis prendre() throws InterruptedException {
        // TODO (question 5)
        throw new UnsupportedOperationException("prendre : à écrire (question 5)");
    }

    /** Ferme le tapis : plus aucun colis n'arrivera. Appelée quand tous les camions sont vides. */
    public void fermer() {
        // TODO (question 5)
        throw new UnsupportedOperationException("fermer : à écrire (question 5)");
    }

    /** Le nombre de colis sur le tapis. */
    public synchronized int taille() {
        return colis.size();
    }
}
