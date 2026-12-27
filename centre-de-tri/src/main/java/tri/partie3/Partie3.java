package tri.partie3;

import tri.Parametres;

/** Les chariots travaillent pendant DUREE secondes, puis la journée se termine. */
public class Partie3 {
    public static final int DUREE = 10;   // en secondes

    public static void main(String[] args) throws InterruptedException {
        Parametres.afficher();
        Quai[] quais = new Quai[Parametres.QUAIS];
        for (int i = 0; i < quais.length; i++) {
            quais[i] = new Quai("quai " + (i + 1), Parametres.PALETTES_PAR_QUAI);
        }
        Chariot[] chariots = new Chariot[Parametres.CHARIOTS];
        for (int i = 0; i < chariots.length; i++) {
            chariots[i] = new Chariot("chariot-" + i, quais, Parametres.NUMERO_ETUDIANT + i);
        }

        for (Chariot c : chariots) {
            c.start();
        }
        int avant = 0;
        for (int s = 1; s <= DUREE; s++) {
            Thread.sleep(1000);
            int total = 0;
            for (Chariot c : chariots) {
                total += c.getDeplacements();
            }
            System.out.println("t = " + s + " s : " + total + " palettes déplacées (+" + (total - avant) + ")");
            avant = total;
        }

        // Demander l'arrêt de tous les chariots
        for (Chariot c : chariots) {
            c.interrupt();
        }

        // Attendre leur arrêt
        for (Chariot c : chariots) {
            c.join();
        }
        int palettes = 0;
        for (Quai q : quais) {
            System.out.println(q + " : " + q.getPalettes() + " palettes");
            palettes += q.getPalettes();
        }
        System.out.println("Palettes en tout : " + palettes + " (au départ : " + Parametres.QUAIS * Parametres.PALETTES_PAR_QUAI + ")");
        for (Chariot c : chariots) {
            System.out.println(c.getName() + " : " + c.getDeplacements() + " déplacements, " + c.getReculs() + " reculs");
        }
    }
}
