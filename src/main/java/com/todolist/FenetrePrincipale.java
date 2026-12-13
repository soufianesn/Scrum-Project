package com.todolist;

import javax.swing.*;
import java.awt.*;

public class FenetrePrincipale extends JFrame {

    private GestionnaireTaches gestionnaire;

    private DefaultListModel<Tache> modele = new DefaultListModel<>();
    private JList<Tache> liste = new JList<>(modele);
    private JTextField champTitre = new JTextField();
    private JLabel labelMessage = new JLabel();
    private JLabel labelCompteur = new JLabel();

    public FenetrePrincipale(GestionnaireTaches gestionnaire) {
        this.gestionnaire = gestionnaire;

        setTitle("Ma To-Do List");
        setSize(480, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton boutonAjouter = new JButton("Ajouter");
        JButton boutonTerminer = new JButton("Terminer / Reprendre");
        JButton boutonSupprimer = new JButton("Supprimer");

        JPanel haut = new JPanel(new BorderLayout(5, 5));
        haut.add(new JLabel("Nouvelle tâche :"), BorderLayout.WEST);
        haut.add(champTitre, BorderLayout.CENTER);
        haut.add(boutonAjouter, BorderLayout.EAST);

        liste.setCellRenderer(new AffichageTache());

        JPanel centre = new JPanel(new BorderLayout(5, 5));
        centre.add(labelMessage, BorderLayout.NORTH);
        centre.add(new JScrollPane(liste), BorderLayout.CENTER);

        JPanel boutons = new JPanel();
        boutons.add(boutonTerminer);
        boutons.add(boutonSupprimer);

        JPanel bas = new JPanel(new BorderLayout());
        bas.add(boutons, BorderLayout.WEST);
        bas.add(labelCompteur, BorderLayout.EAST);

        JPanel principal = new JPanel(new BorderLayout(10, 10));
        principal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        principal.add(haut, BorderLayout.NORTH);
        principal.add(centre, BorderLayout.CENTER);
        principal.add(bas, BorderLayout.SOUTH);
        add(principal);

        boutonAjouter.addActionListener(e -> ajouterTache());
        champTitre.addActionListener(e -> ajouterTache());
        boutonTerminer.addActionListener(e -> terminerTache());
        boutonSupprimer.addActionListener(e -> supprimerTache());

        rafraichir();
    }

    private void ajouterTache() {
        try {
            gestionnaire.ajouter(champTitre.getText());
            champTitre.setText("");
            rafraichir();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void terminerTache() {
        Tache tache = liste.getSelectedValue();
        if (tache == null) {
            JOptionPane.showMessageDialog(this, "Sélectionnez d'abord une tâche.");
            return;
        }
        gestionnaire.basculerTerminee(tache.getId());
        rafraichir();
    }

    private void supprimerTache() {
        Tache tache = liste.getSelectedValue();
        if (tache == null) {
            JOptionPane.showMessageDialog(this, "Sélectionnez d'abord une tâche.");
            return;
        }
        int choix = JOptionPane.showConfirmDialog(this, "Supprimer la tâche \"" + tache.getTitre() + "\" ?",
                "Confirmation", JOptionPane.YES_NO_OPTION);
        if (choix == JOptionPane.YES_OPTION) {
            gestionnaire.supprimer(tache.getId());
            rafraichir();
        }
    }

    private void rafraichir() {
        modele.clear();
        for (Tache tache : gestionnaire.getTaches()) {
            modele.addElement(tache);
        }

        if (gestionnaire.nombreTotal() == 0) {
            labelMessage.setText("Aucune tâche pour le moment. Ajoutez-en une !");
        } else {
            labelMessage.setText(" ");
        }

        labelCompteur.setText(gestionnaire.nombreTotal() + " tâche(s), " + gestionnaire.nombreTerminees() + " terminée(s)");
    }

    private class AffichageTache extends DefaultListCellRenderer {

        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                      boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            Tache tache = (Tache) value;

            if (tache.isTerminee()) {
                setText("<html><strike>✔ " + tache.getTitre() + "</strike></html>");
                setForeground(Color.GRAY);
            } else {
                setText("○ " + tache.getTitre());
            }
            return this;
        }
    }
}
