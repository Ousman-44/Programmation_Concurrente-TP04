package tri.verif;

import java.util.Random;

import tri.Parametres;
import tri.partie3.Chariot;
import tri.partie3.Quai;

/** Vérifie Quai (question 12) et Chariot (questions 13 et 14). Ne pas modifier. */
public class VerifPartie3 {

    public static void main(String[] args) {
        Parametres.afficher();
        Verif v = new Verif("partie 3");

        v.etape("essayerDeReserver", 5000, () -> {
            Quai quai = new Quai("quai test", 1);
            boolean libre = quai.essayerDeReserver(100);
            v.controler(libre && quai.estReserve(), "un quai libre est réservé tout de suite");
            boolean[] reussi = new boolean[1];
            long[] attente = new long[1];
            Thread autre = new Thread(() -> {
                try {
                    long debut = System.nanoTime();
                    reussi[0] = quai.essayerDeReserver(200);
                    attente[0] = (System.nanoTime() - debut) / 1_000_000;
                } catch (InterruptedException e) {
                    System.out.println("autre : interrompu");
                }
            });
            autre.start();
            autre.join(2000);
            v.controler(!autre.isAlive() && !reussi[0] && attente[0] >= 150 && attente[0] < 1000,
                    "un quai occupé fait échouer un autre chariot à la fin du délai (" + attente[0] + " ms pour un délai de 200 ms)");
            quai.liberer();
            Thread encore = new Thread(() -> {
                try {
                    reussi[0] = quai.essayerDeReserver(200);
                    if (reussi[0]) {
                        quai.liberer();
                    }
                } catch (InterruptedException e) {
                    System.out.println("encore : interrompu");
                }
            });
            encore.start();
            encore.join(2000);
            v.controler(reussi[0], "un quai libéré peut être réservé par un autre chariot");
        });

        v.etape("vos paramètres", 30_000, () -> {
            journee(v, Parametres.QUAIS, Parametres.CHARIOTS, 4000, 1);
            journee(v, Parametres.QUAIS, Parametres.CHARIOTS, 4000, 2);
        });
        v.etape("deux quais, deux chariots", 20_000, () -> journee(v, 2, 2, 3000, 3));
        v.etape("deux quais, six chariots", 20_000, () -> journee(v, 2, 6, 3000, 4));
        v.etape("vingt arrêts", 60_000, () -> arrets(v, 20));

        v.fin();
    }

    /** Arrête les chariots n fois, à des moments différents : à chaque arrêt, aucun quai réservé et aucune palette perdue. */
    private static void arrets(Verif v, int n) throws InterruptedException {
        Random hasard = new Random(Parametres.NUMERO_ETUDIANT);
        int pasArretes = 0;
        int quaisReserves = 0;
        int palettesPerdues = 0;
        for (int essai = 0; essai < n; essai++) {
            Quai[] quais = new Quai[Parametres.QUAIS];
            for (int i = 0; i < quais.length; i++) {
                quais[i] = new Quai("quai " + (i + 1), Parametres.PALETTES_PAR_QUAI);
            }
            Chariot[] chariots = new Chariot[Parametres.CHARIOTS];
            for (int i = 0; i < chariots.length; i++) {
                chariots[i] = new Chariot("chariot-" + i, quais, 5000 + essai * 100 + i);
                chariots[i].start();
            }
            Thread.sleep(100 + hasard.nextInt(200));
            for (Chariot c : chariots) {
                c.interrupt();
            }
            for (Chariot c : chariots) {
                c.join(1000);
                if (c.isAlive()) {
                    pasArretes++;
                }
            }
            if (pasArretes > 0) {
                break;
            }
            int palettes = 0;
            for (Quai q : quais) {
                if (q.estReserve()) {
                    quaisReserves++;
                }
                palettes += q.getPalettes();
            }
            palettesPerdues += Parametres.QUAIS * Parametres.PALETTES_PAR_QUAI - palettes;
        }
        v.controler(pasArretes == 0, n + " arrêts à des moments différents : les chariots s'arrêtent à chaque fois");
        if (pasArretes == 0) {
            v.controler(quaisReserves == 0, n + " arrêts : aucun quai ne reste réservé (" + quaisReserves + " quais restés réservés)");
            v.controler(palettesPerdues == 0, n + " arrêts : aucune palette perdue (" + palettesPerdues + " palettes perdues)");
        }
    }

    /** Les chariots travaillent pendant dureeMs, puis on les interrompt. */
    private static void journee(Verif v, int nbQuais, int nbChariots, int dureeMs, int essai) throws InterruptedException {
        String nom = nbQuais + " quais, " + nbChariots + " chariots";
        Quai[] quais = new Quai[nbQuais];
        for (int i = 0; i < nbQuais; i++) {
            quais[i] = new Quai("quai " + (i + 1), Parametres.PALETTES_PAR_QUAI);
        }
        Chariot[] chariots = new Chariot[nbChariots];
        for (int i = 0; i < nbChariots; i++) {
            chariots[i] = new Chariot("chariot-" + i, quais, essai * 1000 + i);
        }
        for (Chariot c : chariots) {
            c.start();
        }

        long debut = System.nanoTime();
        long dernierProgres = debut;
        long pire = 0;   // la plus longue période sans aucun déplacement, en ms
        int avant = -1;
        while (System.nanoTime() - debut < dureeMs * 1_000_000L) {
            Thread.sleep(100);
            int total = 0;
            for (Chariot c : chariots) {
                total += c.getDeplacements();
            }
            long maintenant = System.nanoTime();
            if (total != avant) {
                avant = total;
                dernierProgres = maintenant;
            }
            pire = Math.max(pire, (maintenant - dernierProgres) / 1_000_000);
        }
        v.controler(pire < 1500, nom + " : les chariots ne se bloquent pas (" + avant + " palettes déplacées en "
                + dureeMs / 1000 + " s, " + pire + " ms au plus sans aucun déplacement)");

        long arret = System.nanoTime();
        for (Chariot c : chariots) {
            c.interrupt();
        }
        boolean arretes = true;
        for (Chariot c : chariots) {
            c.join(1000);
            arretes &= !c.isAlive();
        }
        long ms = (System.nanoTime() - arret) / 1_000_000;
        v.controler(arretes, nom + " : les chariots s'arrêtent après interrupt()" + (arretes ? " (en " + ms + " ms)" : ""));
        if (!arretes) {
            return;
        }
        boolean libres = true;
        boolean positifs = true;
        int palettes = 0;
        for (Quai q : quais) {
            libres &= !q.estReserve();
            positifs &= q.getPalettes() >= 0;
            palettes += q.getPalettes();
        }
        int auDepart = nbQuais * Parametres.PALETTES_PAR_QUAI;
        v.controler(libres, nom + " : aucun quai ne reste réservé après l'arrêt");
        v.controler(palettes == auDepart && positifs, nom + " : aucune palette perdue (" + palettes + " palettes, "
                + auDepart + " au départ)");
        int moins = Integer.MAX_VALUE;
        for (Chariot c : chariots) {
            moins = Math.min(moins, c.getDeplacements());
        }
        v.controler(moins > 0, nom + " : chaque chariot a déplacé au moins une palette (le moins : " + moins + ")");
    }
}
