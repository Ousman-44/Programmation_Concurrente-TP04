package tri.partie5;

/** Le bilan de la journée, calculé par un seul thread. Ne pas modifier. */
public class BilanSimple {

    public static Resultat calculer(int[] poids) {
        long total = 0;
        int lourds = 0;
        int max = 0;
        for (int i = 0; i < poids.length; i++) {
            total += poids[i];
            if (poids[i] > 10_000) {
                lourds++;
            }
            if (poids[i] > max) {
                max = poids[i];
            }
        }
        return new Resultat(total, lourds, max);
    }
}
