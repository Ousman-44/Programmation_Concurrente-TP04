package tri.partie4;

/** La grille protégée par synchronized (question 18). */
public class GrilleSynchronisee implements Grille {

    private int base;
    private int parKilo;

    public GrilleSynchronisee(int base, int parKilo) {
        this.base = base;
        this.parKilo = parKilo;
    }

    @Override
    public synchronized int prix(int poids) throws InterruptedException {
        int b = base;
        Thread.sleep(1);
        int k = parKilo;

    return b + k * Grille.kilos(poids);
    }

    @Override
    public synchronized void changer(int nouvelleBase, int nouveauParKilo) throws InterruptedException {
        Thread.sleep(3);
        base = nouvelleBase;
        parKilo = nouveauParKilo;
    }
}
