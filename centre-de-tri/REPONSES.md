# TP noté : le centre de tri – réponses

Nom et prénom :

Numéro d'étudiant :

Les questions 3, 5, 6, 12, 13, 14, 18 et 20 se font dans le code. Écrire ici les réponses aux autres questions, avec vos mots.
Les dessins peuvent être faits à la main : mettre leur photo dans le dossier `reponses/`, puis l'ajouter ici,
par exemple `![question 2](reponses/question-2.jpg)`.

## Partie 1 – Compter les colis

### Question 1

| Lancement | Total obtenu | Total attendu |
|-----------|--------------|---------------|
| 1         | 2217149      | 3000000       |
| 2         | 2075551      | 3000000       |
| 3         | 2161038      | 3000000       |

### Question 2
Le problème est que les instructions qui ajoutent ne sont pas indivisible, donc un thread peut intervenir entre les 2. Par Exemple, prenons le cas ou la valeur initiale est à 10, le deuxième trieur récupère la valeur 10 alors qu'elle est en cours de modification, donc lorsqu'il l'incrémente, il ne prends pas en compte la modification que trieur 1 a fait.
![alt text](image.png)
### Question 4
Il ne s'attende pas grâce au fait que les verrous prennent en compte seulement leur ville. La méthode synchronized() directment sur les méthodes aurait constitué un verrous de l'objet CompteurVilles. Il n'aurait permis qu'à 1 trieur d'ajouter, peut importe la ville. On aurait donc eu des trieurs de ville différentes ne pouvant pas travailler en simultané.
## Partie 2 – Le tapis roulant

### Question 7
Étudiant 20231871 : 3 trieurs, 4 camions de 1750 colis, un tapis de 5 places, 3 quais de 9 palettes, 5 chariots, 28000000 colis dans la journée
1. Colis sur le tapis : 5 / 5. État du camion : WAITING -> En attente, le camion ne peut pas poser d'autres colis car le tapis est plein donc il attend que les trieurs fassent de ma place
2. Colis sur le tapis : 0. État du camion : TERMINATED -> Terminé, le camion a déposé tout ses colis, son processus est terminé. État du trieur : WAITING -> En attente, les trieures attendent que de nouveaux colis soient déposés sur le tapis
3. Après fermer() : état du trieur : TERMINATED -> Terminé, le tapis étant fermé, les colis ne doivent plus être triés, fin de processus, trieur : 6 colis, 6 kg
### Question 8
Les deux trieurs attendent car le tapis est vide. Lorsqu'un camion dépose un colis, notifyAll() réveille les deux trieurs. Le premier récupère le colis et le tapis redevient vide. Avec if, le deuxième tente de récupérer un colis inexistant, ce qui provoque une erreur. Avec while, il vérifie à nouveau la condition et retourne en attente jusqu'au prochain colis où il sera réveillé.
![alt text](image-2.png)
### Question 9
Les trieurs ne sont jamais réveillés et restent donc en wait(). Rien ne se passe.
### Question 10
Fermeture du tapis après avoir démaré les camions -> Les camions risquent de vouloir déposer des colis alors que le tapis est déjà fermé. Cela provoque une IllegalStateException et tous les colis ne sont pas traités.
Attendre la fin des trieurs avant de fermer le tapis -> Les trieurs restent en attente lorsque le tapis est vide, car celui-ci est toujours ouvert. Le thread principal reste bloqué sur join() et ne peut donc jamais atteindre l'instruction tapis.fermer().
## Partie 3 – Les chariots et les quais

### Question 11
Il y a une seule palette déplacée à t=1s, seul le chariot 4 a effectué 1 déplacement, le processus se bloque. Ce problème s'appelle un interblocage.

Found one Java-level deadlock:
=============================
"chariot-0":
  waiting for ownable synchronizer 0x0000000624a3e568,
  which is held by "chariot-3"

"chariot-3":
  waiting for ownable synchronizer 0x0000000624a3e5e0,
  which is held by "chariot-2"

"chariot-2":
  waiting for ownable synchronizer 0x0000000624a3e568,
  which is held by "chariot-3"

Found 1 deadlock.

![alt text](image-3.png)
### Question 15
Le bloc finally garantit la libération des quais, même lorsqu'une exception se produit.

Par exemple, si un chariot ayant réservé deux quais est interrompu pendant Thread.sleep(2), une InterruptedException est déclenchée. Sans finally, les appels à liberer() ne sont pas exécutés et les quais restent verrouillés définitivement. Avec finally, les verrous sont libérés avant l'arrêt du chariot.
![alt text](image-4.png)
### Question 16
chariot-0 : 137 déplacements, 168 reculs
chariot-1 : 141 déplacements, 154 reculs
chariot-2 : 148 déplacements, 147 reculs
chariot-3 : 140 déplacements, 153 reculs
chariot-4 : 149 déplacements, 151 reculs

Si un chariot échoue systématiquement à réserver les quais parce que les autres chariots les obtiennent avant lui. Ce phénomène s'appelle la famine (starvation).

L'attente aléatoire permet d'éviter que les chariots tentent systématiquement de réserver les mêmes quais au même moment. Elle réduit ainsi les risques de conflits répétés et de famine, sans toutefois garantir son absence.
## Partie 4 – La grille des tarifs

### Question 17
sans verrou         :  2055 lectures par seconde,  1022 prix faux,  201 changements de grille
![alt text](image-5.png)
### Question 19
sans verrou         :  2016 lectures par seconde,   944 prix faux,  205 changements de grille
synchronized        :   584 lectures par seconde,     0 prix faux,   34 changements de grille
lecture / écriture  :  1514 lectures par seconde,     0 prix faux,  165 changements de grille

Nombre de lectures -> avec synchronized, les trieurs doivent lire la grille chacun leur tour (concurrentiel), tandis que le verrou lecture/écriture permet aux trois trieurs de lire simultanément (parallélisme). Il est donc plus performant en nombre de lectures par seconde.

Nombre de changements -> avec synchronized, le directeur est davantage en concurrence avec les trieurs pour obtenir le verrou. Dans cette exécution, le verrou lecture/écriture lui permet de réaliser davantage de modifications (165 contre 34).

Les deux solutions garantissent ici la cohérence des tarifs, puisqu'aucun prix faux n'est obtenu. Le verrou lecture/écriture offre cependant de meilleures performances sur cet essai.
## Partie 5 – Le bilan de la journée

### Question 21

### Question 22

### Question 23

### Question 24
