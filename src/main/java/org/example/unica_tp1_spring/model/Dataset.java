package org.example.unica_tp1_spring.model;

import java.util.List;
import java.util.Map;

public class Dataset {
    // Clé : Nom de l'entité, Valeur : Liste des enregistrements (Map<Attribut, Valeur>)
    private Map<String, List<Map<String, Object>>> donneesGenerees;

    public Dataset(Map<String, List<Map<String, Object>>> donneesGenerees) {
        this.donneesGenerees = donneesGenerees;
    }

}