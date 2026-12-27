package tri.partie4;

import java.util.concurrent.locks.ReentrantReadWriteLock;

/** La grille protégée par un verrou lecture / écriture (question 18). */
public class GrilleLectureEcriture implements Grille {

    private int base;
    private int parKilo;
    private final ReentrantReadWriteLock verrou = new ReentrantReadWriteLock();

    public GrilleLectureEcriture(int base, int parKilo) {
        this.base = base;
        this.parKilo = parKilo;
    }

    @Override
    public int prix(int poids) throws InterruptedException {
        verrou.readLock().lock();

    try {
        int b = base;
        Thread.sleep(1);
        int k = parKilo;

        return b + k * Grille.kilos(poids);

    } finally {
        verrou.readLock().unlock();
    }
    }

    @Override
    public void changer(int nouvelleBase, int nouveauParKilo) throws InterruptedException {
        verrou.writeLock().lock();

    try {
        Thread.sleep(3);
        base = nouvelleBase;
        parKilo = nouveauParKilo;

    } finally {
        verrou.writeLock().unlock();
    }
    }
}
