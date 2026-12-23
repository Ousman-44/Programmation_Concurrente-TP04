package tri.partie4;

/** La grille de départ, sans aucun verrou. Ne pas modifier. */
public class GrilleSansVerrou implements Grille {
    private int base;       // le prix de base, en centimes
    private int parKilo;    // le prix de chaque kilo commencé, en centimes

    public GrilleSansVerrou(int base, int parKilo) {
        this.base = base;
        this.parKilo = parKilo;
    }

    @Override
    public int prix(int poids) throws InterruptedException {
        int b = base;
        Thread.sleep(1);              // lire la grille prend un peu de temps
        int k = parKilo;
        return b + k * Grille.kilos(poids);
    }

    @Override
    public void changer(int nouvelleBase, int nouveauParKilo) throws InterruptedException {
        base = nouvelleBase;
        Thread.sleep(3);              // écrire la grille prend plus de temps
        parKilo = nouveauParKilo;
    }
}
