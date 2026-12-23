package tri.partie1;

import tri.Parametres;

/** Plusieurs trieurs comptent leurs colis dans le même compteur. Ne pas modifier. */
public class Partie1 {
    public static final int COLIS_PAR_TRIEUR = 1_000_000;

    public static void main(String[] args) throws InterruptedException {
        Parametres.afficher();
        String[] villes = Parametres.VILLES;
        CompteurVilles compteur = new CompteurVilles(villes);

        Thread[] trieurs = new Thread[Parametres.TRIEURS];
        for (int i = 0; i < trieurs.length; i++) {
            final int decalage = i;
            trieurs[i] = new Thread(() -> {
                for (int j = 0; j < COLIS_PAR_TRIEUR; j++) {
                    compteur.ajouter(villes[(j + decalage) % villes.length]);
                }
            }, "trieur-" + i);
        }

        long debut = System.nanoTime();
        for (Thread t : trieurs) {
            t.start();
        }
        for (Thread t : trieurs) {
            t.join();
        }
        long duree = (System.nanoTime() - debut) / 1_000_000;

        for (String ville : villes) {
            System.out.println(ville + " : " + compteur.get(ville));
        }
        System.out.println("Total : " + compteur.total() + " (attendu : " + COLIS_PAR_TRIEUR * trieurs.length + ")");
        System.out.println("Durée : " + duree + " ms");
    }
}
