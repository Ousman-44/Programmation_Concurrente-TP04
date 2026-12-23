package tri.partie5;

/** Le bilan d'un ensemble de colis. Ne pas modifier. */
public final class Resultat {
    private final long poidsTotal;   // en grammes
    private final int lourds;        // le nombre de colis de plus de 10 kg
    private final int max;           // le poids du colis le plus lourd (0 s'il n'y a aucun colis)

    public Resultat(long poidsTotal, int lourds, int max) {
        this.poidsTotal = poidsTotal;
        this.lourds = lourds;
        this.max = max;
    }

    /** Le bilan de ces colis et des colis de l'autre bilan, ensemble. */
    public Resultat ajouter(Resultat autre) {
        return new Resultat(poidsTotal + autre.poidsTotal, lourds + autre.lourds, Math.max(max, autre.max));
    }

    public long getPoidsTotal() {
        return poidsTotal;
    }

    public int getLourds() {
        return lourds;
    }

    public int getMax() {
        return max;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Resultat)) {
            return false;
        }
        Resultat r = (Resultat) o;
        return poidsTotal == r.poidsTotal && lourds == r.lourds && max == r.max;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(poidsTotal) * 31 + lourds * 7 + max;
    }

    @Override
    public String toString() {
        return poidsTotal / 1000 + " kg, " + lourds + " colis lourds, le plus lourd fait " + max + " g";
    }
}
