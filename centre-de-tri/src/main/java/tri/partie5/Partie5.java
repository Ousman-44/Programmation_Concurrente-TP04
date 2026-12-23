package tri.partie5;

import java.util.Arrays;
import java.util.concurrent.ExecutionException;

import tri.Parametres;

/** Mesure la durée du bilan avec 1, 2, 4, 8 et 16 threads, et autant de tâches que de threads (question 21). Ne pas modifier. */
public class Partie5 {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Parametres.afficher();
        System.out.println("Cœurs disponibles : " + Runtime.getRuntime().availableProcessors());
        int[] poids = Journee.poids(Parametres.COLIS_JOURNEE, Parametres.NUMERO_ETUDIANT);
        mesurer(poids);
        mesurer(Arrays.copyOf(poids, 1000));
    }

    private static void mesurer(int[] poids) throws InterruptedException, ExecutionException {
        Resultat attendu = BilanSimple.calculer(poids);
        System.out.println();
        System.out.println(poids.length + " colis : " + attendu);
        double simple = duree(poids, 0);
        System.out.printf("Sans executor : %9.3f ms%n", simple);
        for (int n : new int[] {1, 2, 4, 8, 16}) {
            Resultat r = BilanParallele.calculer(poids, n, n);
            if (!r.equals(attendu)) {
                System.out.println(n + " threads : résultat faux : " + r);
                return;
            }
            double d = duree(poids, n);
            System.out.printf("%2d %-10s : %9.3f ms (%.2f fois plus rapide)%n", n, n > 1 ? "threads" : "thread", d, simple / d);
        }
    }

    /** La durée médiane de 9 calculs, en millisecondes (0 thread : BilanSimple). */
    private static double duree(int[] poids, int threads) throws InterruptedException, ExecutionException {
        double[] d = new double[12];
        for (int i = 0; i < d.length; i++) {
            long debut = System.nanoTime();
            if (threads == 0) {
                BilanSimple.calculer(poids);
            } else {
                BilanParallele.calculer(poids, threads, threads);
            }
            d[i] = (System.nanoTime() - debut) / 1e6;
        }
        double[] mesures = Arrays.copyOfRange(d, 3, d.length);   // les 3 premiers calculs servent à chauffer
        Arrays.sort(mesures);
        return mesures[mesures.length / 2];
    }
}
