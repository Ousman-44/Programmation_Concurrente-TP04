package tri;

import java.util.Random;

/**
 * Les paramètres de votre centre de tri.
 * Écrire votre numéro d'étudiant ci-dessous : les autres valeurs en dépendent.
 * Ne rien changer d'autre dans ce fichier.
 */
public final class Parametres {

    /** Votre numéro d'étudiant. */
    public static final long NUMERO_ETUDIANT = 20231871;

    /** Les villes de destination des colis. */
    public static final String[] VILLES = {"Albi", "Castres", "Toulouse", "Lyon", "Paris"};

    /** Parties 1 et 2 : le nombre de trieurs. */
    public static final int TRIEURS = 2 + tirage(1, 3);

    /** Partie 2 : le nombre de camions, le nombre de colis dans chaque camion, le nombre de places sur le tapis. */
    public static final int CAMIONS = 2 + tirage(2, 3);
    public static final int COLIS_PAR_CAMION = 1000 + 250 * tirage(3, 9);
    public static final int CAPACITE_TAPIS = 4 + tirage(4, 7);

    /** Partie 3 : le nombre de quais, de palettes sur chaque quai au départ, de chariots. */
    public static final int QUAIS = 3 + tirage(5, 3);
    public static final int PALETTES_PAR_QUAI = 5 + tirage(6, 6);
    public static final int CHARIOTS = 3 + tirage(7, 3);

    /** Partie 5 : le nombre de colis de la journée. */
    public static final int COLIS_JOURNEE = 20_000_000 + 1_000_000 * tirage(8, 11);

    private Parametres() {
    }

    /** Un nombre entre 0 et n - 1, tiré à partir du numéro d'étudiant. */
    private static int tirage(int k, int n) {
        return new Random(NUMERO_ETUDIANT * 100 + k).nextInt(n);
    }

    /** Affiche les paramètres. Arrête le programme si le numéro d'étudiant manque. */
    public static void afficher() {
        if (NUMERO_ETUDIANT <= 0) {
            System.out.println("Écrire votre numéro d'étudiant dans tri/Parametres.java");
            System.exit(1);
        }
        System.out.println("Étudiant " + NUMERO_ETUDIANT + " : " + TRIEURS + " trieurs, " + CAMIONS + " camions de "
                + COLIS_PAR_CAMION + " colis, un tapis de " + CAPACITE_TAPIS + " places, " + QUAIS + " quais de "
                + PALETTES_PAR_QUAI + " palettes, " + CHARIOTS + " chariots, " + COLIS_JOURNEE + " colis dans la journée");
    }
}
