package tri.partie5;

import java.util.concurrent.Callable;

public class Tranche implements Callable<Resultat> {

    private final int[] poids;
    private final int debut;
    private final int fin;

    public Tranche(int[] poids, int debut, int fin) {
        this.poids = poids;
        this.debut = debut;
        this.fin = fin;
    }

    @Override
    public Resultat call() {

        long total = 0;
        int lourds = 0;
        int max = 0;

        for (int i = debut; i < fin; i++) {
            total += poids[i];

            if (poids[i] > 10000) {
                lourds++;
            }

            if (poids[i] > max) {
                max = poids[i];
            }
        }

        return new Resultat(total, lourds, max);
    }
}