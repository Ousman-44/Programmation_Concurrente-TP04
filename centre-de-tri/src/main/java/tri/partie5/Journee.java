package tri.partie5;

import java.util.Random;

/** Les poids des colis d'une journée, en grammes. Ne pas modifier. */
public class Journee {

    public static int[] poids(int nombre, long graine) {
        Random hasard = new Random(graine);
        int[] poids = new int[nombre];
        for (int i = 0; i < nombre; i++) {
            // beaucoup de petits colis, et quelques gros
            poids[i] = 100 + hasard.nextInt(hasard.nextInt(4) == 0 ? 30_000 : 5_000);
        }
        return poids;
    }
}
