package com.todolist;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GestionnaireTachesTest {

    private GestionnaireTaches g;

    @BeforeEach
    void init() {
        g = new GestionnaireTaches();
    }

    @Test
    void US01_ajoutTacheValide() {
        Tache t = g.ajouter("Réviser le cours de Scrum");
        assertEquals(1, g.nombreTotal());
        assertEquals("Réviser le cours de Scrum", t.getTitre());
    }

    @Test
    void US01_nouvelleTacheEstAFaire() {
        Tache t = g.ajouter("Faire les courses");
        assertFalse(t.isTerminee());
    }

    @Test
    void US01_titreVideRefuse() {
        assertThrows(IllegalArgumentException.class, () -> g.ajouter(""));
        assertThrows(IllegalArgumentException.class, () -> g.ajouter("    "));
        assertThrows(IllegalArgumentException.class, () -> g.ajouter(null));
        assertEquals(0, g.nombreTotal());
    }

    @Test
    void US01_titreTropLongRefuse() {
        String long101 = "a".repeat(101);
        assertThrows(IllegalArgumentException.class, () -> g.ajouter(long101));
        assertDoesNotThrow(() -> g.ajouter("a".repeat(100)));
    }

    @Test
    void US01_espacesAutourSupprimes() {
        Tache t = g.ajouter("   Appeler le client   ");
        assertEquals("Appeler le client", t.getTitre());
    }

    @Test
    void US02_listeVideAuDemarrage() {
        assertTrue(g.getTaches().isEmpty());
    }

    @Test
    void US02_ordreAjoutRespecte() {
        g.ajouter("A");
        g.ajouter("B");
        g.ajouter("C");
        assertEquals("A", g.getTaches().get(0).getTitre());
        assertEquals("B", g.getTaches().get(1).getTitre());
        assertEquals("C", g.getTaches().get(2).getTitre());
    }

    @Test
    void US02_compteurs() {
        Tache a = g.ajouter("A");
        g.ajouter("B");
        g.basculerTerminee(a.getId());
        assertEquals(2, g.nombreTotal());
        assertEquals(1, g.nombreTerminees());
    }

    @Test
    void US02_listeNonModifiableDeLExterieur() {
        g.ajouter("A");
        assertThrows(UnsupportedOperationException.class, () -> g.getTaches().clear());
    }

    @Test
    void US03_marquerTerminee() {
        Tache t = g.ajouter("Envoyer le rapport");
        g.basculerTerminee(t.getId());
        assertTrue(t.isTerminee());
    }

    @Test
    void US03_remettreAFaire() {
        Tache t = g.ajouter("Envoyer le rapport");
        g.basculerTerminee(t.getId());
        g.basculerTerminee(t.getId());
        assertFalse(t.isTerminee());
    }

    @Test
    void US03_tacheTermineeResteDansLaListe() {
        Tache t = g.ajouter("Envoyer le rapport");
        g.basculerTerminee(t.getId());
        assertEquals(1, g.nombreTotal());
    }

    @Test
    void US04_supprimerTache() {
        Tache a = g.ajouter("A");
        g.ajouter("B");
        g.supprimer(a.getId());
        assertEquals(1, g.nombreTotal());
        assertEquals("B", g.getTaches().get(0).getTitre());
    }

    @Test
    void US04_supprimerIdInexistant() {
        g.ajouter("A");
        assertThrows(IllegalArgumentException.class, () -> g.supprimer(999));
        assertEquals(1, g.nombreTotal());
    }

    @Test
    void US04_idsNonReutilises() {
        Tache a = g.ajouter("A");
        g.supprimer(a.getId());
        Tache b = g.ajouter("B");
        assertNotEquals(a.getId(), b.getId());
    }
}
