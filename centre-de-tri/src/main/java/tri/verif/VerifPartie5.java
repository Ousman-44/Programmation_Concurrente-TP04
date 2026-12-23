package tri.verif;

import java.util.Arrays;

import tri.Parametres;
import tri.partie5.BilanParallele;
import tri.partie5.BilanSimple;
import tri.partie5.Journee;
import tri.partie5.Resultat;

/** Vérifie Tranche et BilanParallele (question 20). Ne pas modifier. */
public class VerifPartie5 {

    public static void main(String[] args) {
        Parametres.afficher();
        Verif v = new Verif("partie 5");

        // {nombre de colis, nombre de tâches, nombre de threads}
        int[][] cas = {{0, 1, 1}, {1, 4, 2}, {5, 8, 3}, {7, 7, 7}, {10, 3, 2}, {1000, 1, 1}, {999_983, 10, 4},
                {2_000_001, 6, 6}, {3_000_000, 100, 4}, {1_000_000, 3, 8}};
        v.etape("résultats", 60_000, () -> {
            for (int[] c : cas) {
                int[] poids = Journee.poids(c[0], Parametres.NUMERO_ETUDIANT + c[0]);
                Resultat attendu = BilanSimple.calculer(poids);
                Resultat r = BilanParallele.calculer(poids, c[1], c[2]);
                boolean juste = attendu.equals(r);
                v.controler(juste, c[0] + " colis, " + c[1] + (c[1] > 1 ? " tâches, " : " tâche, ") + c[2]
                        + (c[2] > 1 ? " threads : " : " thread : ")
                        + (juste ? "résultat juste" : "résultat faux (" + r + " au lieu de " + attendu + ")"));
            }
        });

        v.etape("fermeture du pool", 10_000, () -> {
            int avant = threadsEnVie();
            BilanParallele.calculer(Journee.poids(100_000, 1), 4, 4);
            Thread.sleep(300);
            int restent = threadsEnVie() - avant;
            v.controler(restent <= 0, "le pool est fermé avec shutdown() à la fin du calcul ("
                    + Math.max(restent, 0) + " thread(s) du pool encore en vie)");
        });

        v.etape("durée", 60_000, () -> {
            int[] poids = Journee.poids(Parametres.COLIS_JOURNEE, Parametres.NUMERO_ETUDIANT);
            double un = duree(poids, 1);
            double quatre = duree(poids, 4);
            v.info(String.format("%d cœurs ; %d colis : %.1f ms avec 1 thread, %.1f ms avec 4 threads",
                    Runtime.getRuntime().availableProcessors(), poids.length, un, quatre));
            if (Runtime.getRuntime().availableProcessors() >= 2 && quatre > 0.8 * un) {
                v.info("Attention : 4 threads ne vont pas plus vite qu'un seul. Les tâches tournent-elles vraiment en même temps ?");
            }
        });

        v.fin();
    }

    /** Le nombre de threads en vie qui ne sont pas des démons (les threads d'un pool n'en sont pas). */
    private static int threadsEnVie() {
        int n = 0;
        for (Thread t : Thread.getAllStackTraces().keySet()) {
            if (t.isAlive() && !t.isDaemon()) {
                n++;
            }
        }
        return n;
    }

    /** La durée médiane de 7 calculs, en millisecondes. */
    private static double duree(int[] poids, int threads) throws Exception {
        double[] d = new double[10];
        for (int i = 0; i < d.length; i++) {
            long debut = System.nanoTime();
            BilanParallele.calculer(poids, threads, threads);
            d[i] = (System.nanoTime() - debut) / 1e6;
        }
        double[] mesures = Arrays.copyOfRange(d, 3, d.length);
        Arrays.sort(mesures);
        return mesures[mesures.length / 2];
    }
}
