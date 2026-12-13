package com.todolist;

public class Tache {

    private int id;
    private String titre;
    private boolean terminee;

    public Tache(int id, String titre) {
        this.id = id;
        this.titre = titre;
        this.terminee = false;
    }

    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public boolean isTerminee() {
        return terminee;
    }

    public void setTerminee(boolean terminee) {
        this.terminee = terminee;
    }
}
