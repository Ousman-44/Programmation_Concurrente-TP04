package tri.verif;

import tri.Colis;
import tri.Parametres;
import tri.partie2.Camion;
import tri.partie2.Tapis;
import tri.partie2.Trieur;

/** Vérifie Tapis (question 5) et Trieur (question 6). Ne pas modifier. */
public class VerifPartie2 {
    private static final int PLACES = Parametres.CAPACITE_TAPIS;

    public static void main(String[] args) {
        Parametres.afficher();
        Verif v = new Verif("partie 2");

        v.etape("tapis plein", 5000, () -> {
            Tapis tapis = new Tapis(PLACES);
            Thread camion = new Thread(() -> {
                try {
                    for (int i = 1; i <= PLACES + 1; i++) {
                        tapis.deposer(new Colis(i, "Albi", 1000));
                    }
                } catch (InterruptedException e) {
                    System.out.println("camion : interrompu");
                }
            }, "camion");
            camion.start();
            Thread.sleep(400);
            v.controler(tapis.taille() == PLACES, "le camion pose " + PLACES + " colis sur un tapis de " + PLACES
                    + " places (colis sur le tapis : " + tapis.taille() + ")");
            Thread.State etat = camion.getState();
            v.controler(etat == Thread.State.WAITING, "devant le tapis plein, le camion attend avec wait() (état : " + etat + ")");
            Colis premier = tapis.prendre();
            v.controler(premier != null && premier.getNumero() == 1, "prendre() donne le colis le plus ancien (" + premier + ")");
            camion.join(1000);
            v.controler(!camion.isAlive(), "le camion est réveillé quand une place se libère");
            boolean dansLOrdre = true;
            for (int i = 2; i <= PLACES + 1; i++) {
                Colis c = tapis.prendre();
                dansLOrdre &= c != null && c.getNumero() == i;
            }
            v.controler(dansLOrdre, "les colis sortent dans l'ordre où ils sont arrivés");
        });

        v.etape("tapis vide", 5000, () -> {
            Tapis tapis = new Tapis(PLACES);
            Colis[] recu = new Colis[1];
            Thread trieur = new Thread(() -> {
                try {
                    recu[0] = tapis.prendre();
                } catch (InterruptedException e) {
                    System.out.println("trieur : interrompu");
                }
            }, "trieur");
            trieur.start();
            Thread.sleep(400);
            Thread.State etat = trieur.getState();
            v.controler(etat == Thread.State.WAITING, "devant le tapis vide, le trieur attend avec wait() (état : " + etat + ")");
            tapis.deposer(new Colis(42, "Lyon", 500));
            trieur.join(1000);
            v.controler(!trieur.isAlive() && recu[0] != null && recu[0].getNumero() == 42,
                    "le trieur est réveillé par l'arrivée d'un colis, et il le prend");
        });

        v.etape("fermer", 5000, () -> {
            Tapis tapis = new Tapis(PLACES);
            Object[] recu = {"rien", "rien"};
            Thread[] trieurs = new Thread[2];
            for (int i = 0; i < 2; i++) {
                final int k = i;
                trieurs[i] = new Thread(() -> {
                    try {
                        recu[k] = tapis.prendre();
                    } catch (InterruptedException e) {
                        System.out.println("trieur : interrompu");
                    }
                }, "trieur-" + i);
                trieurs[i].start();
            }
            Thread.sleep(300);
            tapis.fermer();
            trieurs[0].join(1000);
            trieurs[1].join(1000);
            v.controler(!trieurs[0].isAlive() && !trieurs[1].isAlive() && recu[0] == null && recu[1] == null,
                    "fermer() réveille les deux trieurs qui attendent, et prendre() leur renvoie null");

            Tapis autre = new Tapis(PLACES);
            for (int i = 1; i <= 3; i++) {
                autre.deposer(new Colis(i, "Paris", 800));
            }
            autre.fermer();
            boolean restants = true;
            for (int i = 1; i <= 3; i++) {
                Colis c = autre.prendre();
                restants &= c != null && c.getNumero() == i;
            }
            restants &= autre.prendre() == null && autre.prendre() == null;
            v.controler(restants, "après fermer(), les colis restants sont pris, puis prendre() renvoie null");
            boolean exception = false;
            try {
                autre.deposer(new Colis(9, "Paris", 800));
            } catch (IllegalStateException e) {
                exception = true;
            }
            v.controler(exception, "deposer() sur un tapis fermé lance une IllegalStateException");
        });

        v.etape("journée complète", 60_000, () -> {
            for (int essai = 1; essai <= 3; essai++) {
                journee(v, essai);
            }
        });

        v.etape("la classe Trieur", 30_000, () -> {
            Tapis tapis = new Tapis(PLACES);
            Camion[] camions = new Camion[Parametres.CAMIONS];
            Thread[] filsCamions = new Thread[camions.length];
            for (int i = 0; i < camions.length; i++) {
                camions[i] = new Camion(tapis, i * Parametres.COLIS_PAR_CAMION, Parametres.COLIS_PAR_CAMION, 50 + i);
                filsCamions[i] = new Thread(camions[i], "camion-" + i);
            }
            Trieur[] trieurs = new Trieur[Parametres.TRIEURS];
            for (int i = 0; i < trieurs.length; i++) {
                trieurs[i] = new Trieur("trieur-" + i, tapis);
                trieurs[i].start();
            }
            for (Thread c : filsCamions) {
                c.start();
            }
            for (Thread c : filsCamions) {
                c.join();
            }
            tapis.fermer();
            boolean finis = true;
            int nombre = 0;
            long poids = 0;
            for (Trieur t : trieurs) {
                t.join(5000);
                finis &= !t.isAlive();
                nombre += t.getNombre();
                poids += t.getPoids();
            }
            long depose = 0;
            for (Camion c : camions) {
                depose += c.getPoidsDepose();
            }
            int attendu = Parametres.CAMIONS * Parametres.COLIS_PAR_CAMION;
            v.controler(finis, "les trieurs s'arrêtent quand le tapis est fermé et vide");
            v.controler(nombre == attendu && poids == depose, "les trieurs comptent " + nombre + " colis (attendu : "
                    + attendu + ") et " + poids + " g (attendu : " + depose + " g)");
        });

        v.fin();
    }

    /** Des camions et des trieurs travaillent ensemble. Chaque colis doit être pris une fois, et une seule. */
    private static void journee(Verif v, int essai) throws InterruptedException {
        Tapis tapis = new Tapis(PLACES);
        int total = Parametres.CAMIONS * Parametres.COLIS_PAR_CAMION;
        int[] vus = new int[total];
        boolean[] tropPlein = {false};
        Thread surveillant = new Thread(() -> {
            try {
                while (true) {
                    if (tapis.taille() > PLACES) {
                        tropPlein[0] = true;
                    }
                    Thread.sleep(0, 200_000);
                }
            } catch (InterruptedException e) {
                // fin de la surveillance
            }
        });
        Thread[] camions = new Thread[Parametres.CAMIONS];
        for (int i = 0; i < camions.length; i++) {
            camions[i] = new Thread(new Camion(tapis, i * Parametres.COLIS_PAR_CAMION, Parametres.COLIS_PAR_CAMION, essai * 10 + i));
        }
        Thread[] trieurs = new Thread[Parametres.TRIEURS];
        for (int i = 0; i < trieurs.length; i++) {
            trieurs[i] = new Thread(() -> {
                try {
                    Colis c = tapis.prendre();
                    while (c != null) {
                        synchronized (vus) {
                            vus[c.getNumero()]++;
                        }
                        c = tapis.prendre();
                    }
                } catch (InterruptedException e) {
                    System.out.println("trieur : interrompu");
                }
            });
        }
        surveillant.start();
        for (Thread t : trieurs) {
            t.start();
        }
        for (Thread c : camions) {
            c.start();
        }
        for (Thread c : camions) {
            c.join();
        }
        tapis.fermer();
        boolean finis = true;
        for (Thread t : trieurs) {
            t.join(10_000);
            finis &= !t.isAlive();
        }
        surveillant.interrupt();
        surveillant.join();
        int perdus = 0;
        int doubles = 0;
        synchronized (vus) {
            for (int n : vus) {
                if (n == 0) {
                    perdus++;
                } else if (n > 1) {
                    doubles++;
                }
            }
        }
        v.controler(finis && perdus == 0 && doubles == 0 && !tropPlein[0], "essai " + essai + " : " + total + " colis, "
                + perdus + " perdus, " + doubles + " pris plusieurs fois" + (tropPlein[0] ? ", le tapis a dépassé sa capacité" : "")
                + (finis ? "" : ", les trieurs ne s'arrêtent pas"));
    }
}
