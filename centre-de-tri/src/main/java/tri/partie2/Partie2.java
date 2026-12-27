package tri.partie2;

import tri.Parametres;

/** Une journée au centre de tri : les camions déchargent, les trieurs trient. */
public class Partie2 {

    public static void main(String[] args) throws InterruptedException {
        Parametres.afficher();
        Tapis tapis = new Tapis(Parametres.CAPACITE_TAPIS);

        Camion[] camions = new Camion[Parametres.CAMIONS];
        Thread[] filsCamions = new Thread[camions.length];
        for (int i = 0; i < camions.length; i++) {
            camions[i] = new Camion(tapis, i * Parametres.COLIS_PAR_CAMION, Parametres.COLIS_PAR_CAMION,
                    Parametres.NUMERO_ETUDIANT + i);
            filsCamions[i] = new Thread(camions[i], "camion-" + i);
        }
        Trieur[] trieurs = new Trieur[Parametres.TRIEURS];
        for (int i = 0; i < trieurs.length; i++) {
            trieurs[i] = new Trieur("trieur-" + i, tapis);
        }

        // TODO (question 6) : démarrer les camions et les trieurs, attendre la fin des camions,
        // fermer le tapis, puis attendre la fin des trieurs.
        // Démarrer les camions
        for (Thread t : filsCamions) {
            t.start();
        }

        // Démarrer les trieurs
        for (Trieur t : trieurs) {
            t.start();
        }

        // Attendre la fin des camions
        for (Thread t : filsCamions) {
            t.join();
        }

        // Fermer le tapis
        tapis.fermer();

        // Attendre la fin des trieurs
        for (Trieur t : trieurs) {
            t.join();
        }

        int nombre = 0;
        long poids = 0;
        for (Trieur t : trieurs) {
            System.out.println(t);
            nombre += t.getNombre();
            poids += t.getPoids();
        }
        long poidsDepose = 0;
        for (Camion c : camions) {
            poidsDepose += c.getPoidsDepose();
        }
        System.out.println("Colis triés : " + nombre + " (attendu : " + Parametres.CAMIONS * Parametres.COLIS_PAR_CAMION + ")");
        System.out.println("Poids trié : " + poids + " g (déposé par les camions : " + poidsDepose + " g)");
    }
}
