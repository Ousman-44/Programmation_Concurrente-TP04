package tri.partie5;

import java.util.concurrent.ExecutionException;

/** Le bilan de la journée, calculé par plusieurs threads (question 20). */
public class BilanParallele {

    /**
     * Coupe le tableau en nbTaches tranches, fait calculer les tranches par un pool de nbThreads threads,
     * puis renvoie le bilan de toutes les tranches ensemble.
     */
    public static Resultat calculer(int[] poids, int nbTaches, int nbThreads)
            throws InterruptedException, ExecutionException {
        // TODO (question 20)
        throw new UnsupportedOperationException("BilanParallele : à écrire (question 20)");
    }
}
