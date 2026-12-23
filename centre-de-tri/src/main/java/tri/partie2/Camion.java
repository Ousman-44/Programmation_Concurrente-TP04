package tri.partie2;

import java.util.Random;

import tri.Colis;
import tri.Parametres;

/** Un camion décharge ses colis sur le tapis, puis il s'en va. Ne pas modifier. */
public class Camion implements Runnable {
    private final Tapis tapis;
    private final int premierNumero;
    private final int nombre;
    private final Random hasard;
    private long poidsDepose = 0;

    public Camion(Tapis tapis, int premierNumero, int nombre, long graine) {
        this.tapis = tapis;
        this.premierNumero = premierNumero;
        this.nombre = nombre;
        this.hasard = new Random(graine);
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < nombre; i++) {
                String ville = Parametres.VILLES[hasard.nextInt(Parametres.VILLES.length)];
                Colis c = new Colis(premierNumero + i, ville, 100 + hasard.nextInt(30_000));
                tapis.deposer(c);
                poidsDepose += c.getPoids();
            }
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " : interrompu");
        }
    }

    /** Le poids de tous les colis posés sur le tapis, en grammes. */
    public long getPoidsDepose() {
        return poidsDepose;
    }
}
