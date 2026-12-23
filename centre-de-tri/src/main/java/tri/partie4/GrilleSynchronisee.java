package tri.partie4;

/** La grille protégée par synchronized (question 18). */
public class GrilleSynchronisee implements Grille {

    public GrilleSynchronisee(int base, int parKilo) {
        // TODO (question 18)
    }

    @Override
    public int prix(int poids) throws InterruptedException {
        // TODO (question 18)
        throw new UnsupportedOperationException("GrilleSynchronisee : à écrire (question 18)");
    }

    @Override
    public void changer(int nouvelleBase, int nouveauParKilo) throws InterruptedException {
        // TODO (question 18)
        throw new UnsupportedOperationException("GrilleSynchronisee : à écrire (question 18)");
    }
}
