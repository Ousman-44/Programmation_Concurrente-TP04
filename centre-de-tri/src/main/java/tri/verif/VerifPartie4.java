package tri.verif;

import tri.Parametres;
import tri.partie4.Grille;
import tri.partie4.GrilleLectureEcriture;
import tri.partie4.GrilleSynchronisee;
import tri.partie4.Partie4;

/** Vérifie GrilleSynchronisee et GrilleLectureEcriture (question 18). Ne pas modifier. */
public class VerifPartie4 {

    public static void main(String[] args) {
        Parametres.afficher();
        Verif v = new Verif("partie 4");
        Partie4.Mesure[] mesures = new Partie4.Mesure[2];
        String[] noms = {"GrilleSynchronisee", "GrilleLectureEcriture"};

        for (int i = 0; i < 2; i++) {
            final int k = i;
            v.etape(noms[k], 20_000, () -> {
                Grille g = nouvelle(k, 350, 120);
                int p = g.prix(2500);
                v.controler(p == 710, noms[k] + " : avec la grille {350, 120}, un colis de 2,5 kg coûte " + p + " (attendu : 710)");
                g.changer(420, 95);
                p = g.prix(1000);
                v.controler(p == 515, noms[k] + " : après changer(420, 95), un colis de 1 kg coûte " + p + " (attendu : 515)");
                int[][] grilles = Partie4.GRILLES;
                Partie4.Mesure m = Partie4.mesurer(nouvelle(k, grilles[0][0], grilles[0][1]), Parametres.TRIEURS, 2000);
                v.controler(m.prixFaux == 0, noms[k] + " : aucun prix faux pendant que le directeur change la grille ("
                        + m.prixFaux + " prix faux sur " + 2 * m.lecturesParSeconde + " lectures)");
                mesures[k] = m;
            });
        }

        if (mesures[0] != null && mesures[1] != null) {
            v.controler(mesures[1].lecturesParSeconde >= 1.3 * mesures[0].lecturesParSeconde,
                    "avec le verrou lecture / écriture, les trieurs lisent en même temps : " + mesures[1].lecturesParSeconde
                            + " lectures par seconde, contre " + mesures[0].lecturesParSeconde + " avec synchronized");
            v.controler(mesures[1].changements >= 50, "avec le verrou lecture / écriture, le directeur change la grille ("
                    + mesures[1].changements + " changements en 2 s)");
        }
        v.fin();
    }

    private static Grille nouvelle(int k, int base, int parKilo) {
        return k == 0 ? new GrilleSynchronisee(base, parKilo) : new GrilleLectureEcriture(base, parKilo);
    }
}
