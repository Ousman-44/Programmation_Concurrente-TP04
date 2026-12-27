package tri.partie2;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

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
    public synchronized void deposer(Colis c) throws InterruptedException {
        while (colis.size() >= capacite && !ferme) {
            wait();
        }

        if (ferme) {
            throw new IllegalStateException("Le tapis est fermé");
        }

        colis.addLast(c);
        notifyAll();
    }

    /**
     * Prend le colis le plus ancien du tapis. Si le tapis est vide, attend qu'un colis arrive.
     * Renvoie null quand le tapis est fermé et vide : la journée est finie.
     */
    public synchronized Colis prendre() throws InterruptedException {
        while (colis.isEmpty() && !ferme) {
            wait();
        }

        if (colis.isEmpty() && ferme) {
            return null;
        }

        Colis c = colis.removeFirst();
        notifyAll();

        return c;    
    }

    /** Ferme le tapis : plus aucun colis n'arrivera. Appelée quand tous les camions sont vides. */
    public synchronized void fermer() {
        ferme = true;
        notifyAll();
    }

    /** Le nombre de colis sur le tapis. */
    public synchronized int taille() {
        return colis.size();
    }
}
