package tri.partie1;

import java.util.HashMap;
import java.util.Map;

/** Compte les colis triés pour chaque ville. Plusieurs trieurs utilisent le même compteur. */
public class CompteurVilles {
    private final Map<String, Integer> compte = new HashMap<>();
    private final Map<String, Object> verrous = new HashMap<>();

    public CompteurVilles(String[] villes) {
        for (String ville : villes) {
            compte.put(ville, 0);
            verrous.put(ville, new Object());

        }
    }

    /** Compte un colis de plus pour cette ville. */
    public void ajouter(String ville) {
        synchronized (verrous.get(ville)) {
            int ancien = compte.get(ville);
            compte.put(ville, ancien + 1);
        }
    }

    /** Le nombre de colis comptés pour cette ville. */
    public int get(String ville) {
        synchronized (verrous.get(ville)) {
            return compte.get(ville);
        }
    }

    /** Le nombre de colis comptés pour toutes les villes. */
    public int total() {
        int total = 0;
        for (int n : compte.values()) {
            total += n;
        }
        return total;
    }
}
