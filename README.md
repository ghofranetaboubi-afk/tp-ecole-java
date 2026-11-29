# tp-ecole-java

## Objectif
Modéliser les étudiants et les enseignants d'un établissement en Java.

## Notions utilisées
- Classes, attributs privés, constructeurs, getters
- Héritage (`extends`, `super`)
- Redéfinition (`@Override`) et polymorphisme
- Classe abstraite

## Classes (package `ecole`)
| Classe | Description |
|---|---|
| `Personne` | Classe abstraite : nom, prénom, email |
| `Etudiant` | Matricule, notes, calcul de la moyenne |
| `Enseignant` | Spécialité, nombre d'heures |
| `Cours` | Bonus : responsable, inscrits, meilleur étudiant |
| `Main` | Programme principal |

## Exécution
Dans Eclipse : clic droit sur `Main.java` > Run As > Java Application.

En ligne de commande :
```
javac -encoding UTF-8 -d bin src/ecole/*.java
java -cp bin ecole.Main
```
