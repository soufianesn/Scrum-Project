package com.todolist;

public class Main {

    public static void main(String[] args) {
        GestionnaireTaches gestionnaire = new GestionnaireTaches();
        FenetrePrincipale fenetre = new FenetrePrincipale(gestionnaire);
        fenetre.setVisible(true);
    }
}
