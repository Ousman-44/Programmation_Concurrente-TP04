package tri.partie5;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class BilanParallele {

    public static Resultat calculer(int[] poids, int nbTaches,
                                    int nbThreads)
            throws InterruptedException, ExecutionException {

        ExecutorService pool =
                Executors.newFixedThreadPool(nbThreads);

        List<Future<Resultat>> resultats = new ArrayList<>();

        try {
            for (int i = 0; i < nbTaches; i++) {

                int debut = (int) ((long) i * poids.length / nbTaches);
                int fin = (int) ((long) (i + 1) * poids.length / nbTaches);

                Tranche tranche = new Tranche(poids, debut, fin);

                resultats.add(pool.submit(tranche));
            }

            Resultat bilan = new Resultat(0, 0, 0);

            for (Future<Resultat> futur : resultats) {
                bilan = bilan.ajouter(futur.get());
            }

            return bilan;

        } finally {
            pool.shutdown();
        }
    }
}