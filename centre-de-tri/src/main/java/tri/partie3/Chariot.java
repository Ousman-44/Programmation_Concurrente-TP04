package tri.partie3;

import java.util.Random;

/** Un chariot déplace des palettes d'un quai à un autre, toute la journée. */
public class Chariot extends Thread {
    private final Quai[] quais;
    private final Random hasard;
    private int deplacements = 0;   // le nombre de palettes déplacées
    private int reculs = 0;         // le nombre d'essais ratés (question 13)

    public Chariot(String nom, Quai[] quais, long graine) {
        super(nom);
        this.quais = quais;
        this.hasard = new Random(graine);
    }

    @Override
    public void run() {
        try {
            while (true) {
                Quai depart = quais[hasard.nextInt(quais.length)];
                Quai arrivee = quais[hasard.nextInt(quais.length)];
                if (depart != arrivee) {
                    Thread.sleep(hasard.nextInt(20));   // le chariot roule jusqu'au quai de départ
                    deplacer(depart, arrivee);
                }
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " : interrompu");
        }
    }

    /** Déplace une palette du quai de départ vers le quai d'arrivée. */
    private void deplacer(Quai depart, Quai arrivee) throws InterruptedException {
        depart.reserver();
        Thread.sleep(2);              // le chariot se place devant le quai de départ
        arrivee.reserver();
        if (depart.getPalettes() > 0) {
            depart.retirerPalette();
            Thread.sleep(2);          // le chariot roule jusqu'au quai d'arrivée
            arrivee.ajouterPalette();
            deplacements++;
        }
        arrivee.liberer();
        depart.liberer();
    }

    public int getDeplacements() {
        return deplacements;
    }

    public int getReculs() {
        return reculs;
    }
}
