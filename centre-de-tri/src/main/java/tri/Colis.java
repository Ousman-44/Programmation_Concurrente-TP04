package tri;

/** Un colis : son numéro, sa ville de destination et son poids en grammes. */
public final class Colis {
    private final int numero;
    private final String ville;
    private final int poids;

    public Colis(int numero, String ville, int poids) {
        this.numero = numero;
        this.ville = ville;
        this.poids = poids;
    }

    public int getNumero() {
        return numero;
    }

    public String getVille() {
        return ville;
    }

    public int getPoids() {
        return poids;
    }

    @Override
    public String toString() {
        return "colis " + numero + " (" + ville + ", " + poids + " g)";
    }
}
