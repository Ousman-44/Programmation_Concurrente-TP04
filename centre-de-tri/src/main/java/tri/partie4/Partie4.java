package tri.partie4;

import java.util.Random;

import tri.Parametres;

/**
 * Les trieurs lisent la grille pendant que le directeur la change toutes les 10 ms.
 * Compte les lectures, les prix faux et les changements, pour chaque grille. Ne pas modifier.
 */
public class Partie4 {
    /** Les grilles que le directeur publie, l'une après l'autre : {prix de base, prix par kilo}, en centimes. */
    public static final int[][] GRILLES = {{350, 120}, {420, 95}, {290, 140}, {500, 80}};
    public static final int DUREE = 3000;   // en millisecondes

    public static void main(String[] args) throws InterruptedException {
        Parametres.afficher();
        essayer("sans verrou", new GrilleSansVerrou(GRILLES[0][0], GRILLES[0][1]));
        essayer("synchronized", new GrilleSynchronisee(GRILLES[0][0], GRILLES[0][1]));
        essayer("lecture / écriture", new GrilleLectureEcriture(GRILLES[0][0], GRILLES[0][1]));
    }

    private static void essayer(String nom, Grille grille) throws InterruptedException {
        try {
            Mesure m = mesurer(grille, Parametres.TRIEURS, DUREE);
            System.out.printf("%-19s : %5d lectures par seconde, %5d prix faux, %4d changements de grille%n",
                    nom, m.lecturesParSeconde, m.prixFaux, m.changements);
        } catch (UnsupportedOperationException e) {
            System.out.println(nom + " : " + e.getMessage());
        }
    }

    /** Le résultat d'une mesure. */
    public static final class Mesure {
        public final int lecturesParSeconde;
        public final int prixFaux;
        public final int changements;

        Mesure(int lecturesParSeconde, int prixFaux, int changements) {
            this.lecturesParSeconde = lecturesParSeconde;
            this.prixFaux = prixFaux;
            this.changements = changements;
        }
    }

    /** Lance nbTrieurs lecteurs et le directeur pendant dureeMs millisecondes. */
    public static Mesure mesurer(Grille grille, int nbTrieurs, int dureeMs) throws InterruptedException {
        grille.prix(1000);   // vérifie que la grille est écrite
        long fin = System.nanoTime() + dureeMs * 1_000_000L;
        Lecteur[] lecteurs = new Lecteur[nbTrieurs];
        for (int i = 0; i < nbTrieurs; i++) {
            lecteurs[i] = new Lecteur(grille, fin, i);
        }
        Directeur directeur = new Directeur(grille, fin);
        for (Lecteur l : lecteurs) {
            l.start();
        }
        directeur.start();
        int lectures = 0;
        int faux = 0;
        for (Lecteur l : lecteurs) {
            l.join();
            lectures += l.lectures;
            faux += l.faux;
        }
        directeur.join();
        return new Mesure((int) (lectures * 1000L / dureeMs), faux, directeur.changements);
    }

    /** Vrai si le prix correspond à une des grilles publiées. */
    static boolean estUnPrixPossible(int prix, int poids) {
        for (int[] g : GRILLES) {
            if (g[0] + g[1] * Grille.kilos(poids) == prix) {
                return true;
            }
        }
        return false;
    }

    private static final class Lecteur extends Thread {
        private final Grille grille;
        private final long fin;
        private final Random hasard;
        private int lectures = 0;
        private int faux = 0;

        Lecteur(Grille grille, long fin, int numero) {
            super("trieur-" + numero);
            this.grille = grille;
            this.fin = fin;
            this.hasard = new Random(Parametres.NUMERO_ETUDIANT + numero);
        }

        @Override
        public void run() {
            try {
                while (System.nanoTime() < fin) {
                    int poids = 100 + hasard.nextInt(30_000);
                    int prix = grille.prix(poids);
                    lectures++;
                    if (!estUnPrixPossible(prix, poids)) {
                        faux++;
                    }
                }
            } catch (InterruptedException e) {
                System.out.println(getName() + " : interrompu");
            }
        }
    }

    private static final class Directeur extends Thread {
        private final Grille grille;
        private final long fin;
        private int changements = 0;

        Directeur(Grille grille, long fin) {
            super("directeur");
            this.grille = grille;
            this.fin = fin;
        }

        @Override
        public void run() {
            try {
                int i = 0;
                while (System.nanoTime() < fin) {
                    Thread.sleep(10);
                    i = (i + 1) % GRILLES.length;
                    grille.changer(GRILLES[i][0], GRILLES[i][1]);
                    changements++;
                }
            } catch (InterruptedException e) {
                System.out.println("directeur : interrompu");
            }
        }
    }
}
