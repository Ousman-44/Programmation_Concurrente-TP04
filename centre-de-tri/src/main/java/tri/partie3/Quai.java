package tri.partie3;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/** Un quai de chargement. Un seul chariot à la fois peut travailler sur un quai : il le réserve avant. */
public class Quai {
    private final String nom;
    private final ReentrantLock verrou = new ReentrantLock();
    private int palettes;

    public Quai(String nom, int palettes) {
        this.nom = nom;
        this.palettes = palettes;
    }

    /** Réserve le quai. Attend aussi longtemps qu'il le faut. */
    public void reserver() {
        verrou.lock();
    }

    /**
     * Essaie de réserver le quai, en attendant au plus delai millisecondes.
     * Renvoie true si le quai est réservé, false s'il est resté occupé.
     */
    public boolean essayerDeReserver(long delai) throws InterruptedException {
        // TODO (question 12)
        throw new UnsupportedOperationException("essayerDeReserver : à écrire (question 12)");
    }

    /** Libère le quai. */
    public void liberer() {
        verrou.unlock();
    }

    /** Vrai si un chariot a réservé ce quai. */
    public boolean estReserve() {
        return verrou.isLocked();
    }

    // Les trois méthodes suivantes ne s'appellent que si on a réservé le quai.

    public int getPalettes() {
        return palettes;
    }

    public void retirerPalette() {
        palettes--;
    }

    public void ajouterPalette() {
        palettes++;
    }

    @Override
    public String toString() {
        return nom;
    }
}
