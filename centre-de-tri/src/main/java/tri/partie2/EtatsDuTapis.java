package tri.partie2;

import tri.Colis;
import tri.Parametres;

/** Affiche l'état d'un camion et d'un trieur à trois moments (question 7). Ne pas modifier. */
public class EtatsDuTapis {

    public static void main(String[] args) throws InterruptedException {
        Parametres.afficher();
        int places = Parametres.CAPACITE_TAPIS;
        Tapis tapis = new Tapis(places);

        // le camion apporte un colis de plus que le nombre de places du tapis
        Thread camion = new Thread(() -> {
            try {
                for (int i = 1; i <= places + 1; i++) {
                    tapis.deposer(new Colis(i, "Albi", 1000));
                }
            } catch (InterruptedException e) {
                System.out.println("camion : interrompu");
            }
        }, "camion");
        camion.start();
        Thread.sleep(500);
        System.out.println("1. Colis sur le tapis : " + tapis.taille() + " / " + places
                + ". État du camion : " + camion.getState());

        Trieur trieur = new Trieur("trieur", tapis);
        trieur.start();
        Thread.sleep(500);
        System.out.println("2. Colis sur le tapis : " + tapis.taille() + ". État du camion : " + camion.getState()
                + ". État du trieur : " + trieur.getState());

        tapis.fermer();
        Thread.sleep(500);
        System.out.println("3. Après fermer() : état du trieur : " + trieur.getState() + ", " + trieur);
    }
}
