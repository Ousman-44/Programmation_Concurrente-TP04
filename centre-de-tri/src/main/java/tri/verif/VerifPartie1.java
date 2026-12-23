package tri.verif;

import tri.Parametres;
import tri.partie1.CompteurVilles;

/** Vérifie CompteurVilles (question 3). Ne pas modifier. */
public class VerifPartie1 {

    public static void main(String[] args) {
        Parametres.afficher();
        Verif v = new Verif("partie 1");
        String[] villes = Parametres.VILLES;

        v.etape("compteur neuf", 5000, () -> {
            CompteurVilles c = new CompteurVilles(villes);
            v.controler(c.total() == 0 && c.get("Albi") == 0, "un compteur neuf vaut 0");
        });

        v.etape("plusieurs trieurs", 60_000, () -> {
            int n = Parametres.TRIEURS;
            int parTrieur = 200_000;
            for (int essai = 1; essai <= 5; essai++) {
                CompteurVilles c = new CompteurVilles(villes);
                Thread[] trieurs = new Thread[n];
                for (int i = 0; i < n; i++) {
                    final int decalage = i;
                    trieurs[i] = new Thread(() -> {
                        for (int j = 0; j < parTrieur; j++) {
                            c.ajouter(villes[(j + decalage) % villes.length]);
                        }
                    });
                }
                for (Thread t : trieurs) {
                    t.start();
                }
                for (Thread t : trieurs) {
                    t.join();
                }
                boolean villesJustes = true;
                for (String ville : villes) {
                    villesJustes &= c.get(ville) == n * parTrieur / villes.length;
                }
                v.controler(villesJustes && c.total() == n * parTrieur, "essai " + essai + " avec " + n + " trieurs : total "
                        + c.total() + " (attendu : " + n * parTrieur + ")" + (villesJustes ? "" : ", au moins une ville est fausse"));
            }
        });

        v.info("La contrainte « deux villes différentes ne s'attendent pas » (question 3) est vérifiée en lisant le code.");
        v.fin();
    }
}
