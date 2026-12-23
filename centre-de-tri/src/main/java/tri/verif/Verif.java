package tri.verif;

/** L'outil commun aux programmes de vérification. Ne pas modifier. */
final class Verif {
    private final String partie;
    private int ok = 0;
    private int nok = 0;

    /** Une étape de la vérification. */
    interface Etape {
        void executer() throws Exception;
    }

    Verif(String partie) {
        this.partie = partie;
        System.out.println("Vérification de la " + partie);
    }

    /** Affiche OK ou NOK devant la phrase. */
    synchronized boolean controler(boolean condition, String phrase) {
        System.out.println((condition ? "  OK    " : "  NOK   ") + phrase);
        if (condition) {
            ok++;
        } else {
            nok++;
        }
        return condition;
    }

    void info(String phrase) {
        System.out.println("        " + phrase);
    }

    /** Lance l'étape dans un thread à part. NOK si elle lance une exception ou si elle reste bloquée trop longtemps. */
    void etape(String nom, long delaiMs, Etape etape) {
        Throwable[] erreur = new Throwable[1];
        Thread t = new Thread(() -> {
            try {
                etape.executer();
            } catch (Throwable e) {
                erreur[0] = e;
            }
        }, "verification");
        t.setDaemon(true);
        t.start();
        try {
            t.join(delaiMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        if (t.isAlive()) {
            controler(false, nom + " : bloqué depuis plus de " + delaiMs / 1000 + " s");
        } else if (erreur[0] != null) {
            controler(false, nom + " : " + erreur[0]);
        }
    }

    /** Affiche le bilan et arrête le programme. */
    void fin() {
        if (nok == 0) {
            System.out.println(partie + " : tout est OK (" + ok + " vérifications)");
        } else {
            System.out.println(partie + " : " + nok + " vérification(s) NOK sur " + (ok + nok));
        }
        System.exit(nok == 0 ? 0 : 1);
    }
}
