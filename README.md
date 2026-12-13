# Scrum Project – To-Do List (MVP Sprint 1) (TP Scrum, Qualité du Logiciel)

Application de gestion de tâches en **Java Swing**, réalisée dans le cadre du TP Scrum.
Ce dépôt contient l'**incrément du Sprint 1** : uniquement les User Stories sélectionnées pour le MVP.

## User Stories réalisées (Sprint 1)

| ID   | User Story                                   | MoSCoW | T-shirt |
|------|----------------------------------------------|--------|---------|
| US01 | Ajouter une tâche                            | Must   | S (2)   |
| US02 | Afficher la liste des tâches                 | Must   | S (2)   |
| US03 | Marquer une tâche comme terminée             | Must   | XS (1)  |
| US04 | Supprimer une tâche                          | Must   | XS (1)  |

Total : 6 points.

> Les tâches sont gardées en mémoire. La sauvegarde dans un fichier (US07) est prévue pour un prochain sprint.

## Prérequis

- Java 17 ou plus
- Maven 3.x

## Lancer l'application

```bash
mvn package
java -jar target/scrum-project-1.0-SPRINT1.jar
```

On peut aussi lancer la classe `com.todolist.Main` directement depuis l'IDE (IntelliJ, Eclipse, NetBeans).

## Lancer les tests

```bash
mvn test
```

15 tests JUnit 5. Chaque test correspond à un critère d'acceptation des User Stories (le nom du test commence par l'ID de la story, ex. `US01_titreVideRefuse`).

## Structure

```
src/main/java/com/todolist/
  Main.java                 point d'entrée
  Tache.java                une tâche (id, titre, terminée)
  GestionnaireTaches.java   logique métier (ajouter, lister, terminer, supprimer)
  FenetrePrincipale.java    interface Swing
src/test/java/com/todolist/
  GestionnaireTachesTest.java
```

La logique est séparée de l'interface pour pouvoir la tester avec JUnit.

## Utilisation

- Écrire le titre puis cliquer sur **Ajouter** (ou appuyer sur Entrée).
- Sélectionner une tâche puis cliquer sur **Terminer / Reprendre** : la tâche passe en gris barré.
- Sélectionner une tâche puis cliquer sur **Supprimer** : une confirmation est demandée.
- Le compteur en bas à droite affiche le nombre de tâches et le nombre de tâches terminées.
