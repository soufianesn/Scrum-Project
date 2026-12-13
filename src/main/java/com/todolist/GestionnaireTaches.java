package com.todolist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GestionnaireTaches {

    private List<Tache> taches = new ArrayList<>();
    private int prochainId = 1;

    public Tache ajouter(String titre) {
        if (titre == null || titre.trim().isEmpty()) {
            throw new IllegalArgumentException("Le titre de la tâche ne peut pas être vide.");
        }

        titre = titre.trim();

        if (titre.length() > 100) {
            throw new IllegalArgumentException("Le titre ne doit pas dépasser 100 caractères.");
        }

        Tache tache = new Tache(prochainId, titre);
        prochainId++;
        taches.add(tache);
        return tache;
    }

    public List<Tache> getTaches() {
        return Collections.unmodifiableList(taches);
    }

    public void basculerTerminee(int id) {
        Tache tache = chercher(id);
        tache.setTerminee(!tache.isTerminee());
    }

    public void supprimer(int id) {
        Tache tache = chercher(id);
        taches.remove(tache);
    }

    public int nombreTotal() {
        return taches.size();
    }

    public int nombreTerminees() {
        int compteur = 0;
        for (Tache tache : taches) {
            if (tache.isTerminee()) {
                compteur++;
            }
        }
        return compteur;
    }

    private Tache chercher(int id) {
        for (Tache tache : taches) {
            if (tache.getId() == id) {
                return tache;
            }
        }
        throw new IllegalArgumentException("Aucune tâche avec l'id " + id);
    }
}
