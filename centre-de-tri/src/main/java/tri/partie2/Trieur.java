package tri.partie2;

/** Un trieur prend les colis sur le tapis, un par un, jusqu'à la fin de la journée. */
public class Trieur extends Thread {
    private final Tapis tapis;
    private int nombre = 0;   // le nombre de colis triés par ce trieur
    private long poids = 0;   // le poids de ces colis, en grammes

    public Trieur(String nom, Tapis tapis) {
        super(nom);
        this.tapis = tapis;
    }

    @Override
    public void run() {
        // TODO (question 6)
    }

    public int getNombre() {
        return nombre;
    }

    public long getPoids() {
        return poids;
    }

    @Override
    public String toString() {
        return getName() + " : " + nombre + " colis, " + poids / 1000 + " kg";
    }
}
