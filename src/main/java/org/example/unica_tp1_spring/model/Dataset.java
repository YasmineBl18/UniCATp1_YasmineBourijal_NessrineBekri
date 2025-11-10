package org.example.unica_tp1_spring.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Getter               // Génère automatiquement tous les Getters
@Setter               // Génère automatiquement tous les Setters
@AllArgsConstructor   // Génère le constructeur avec tous les arguments (donneesGenerees)
@NoArgsConstructor    // Génère le constructeur par défaut (important pour certains frameworks/sérialisation)
public class Dataset {

    // Clé : Nom de l'entité, Valeur : Liste des enregistrements (Map<Attribut, Valeur>)
    private Map<String, List<Map<String, Object>>> donneesGenerees;

    // Le constructeur initial que vous aviez est désormais généré par @AllArgsConstructor
    // Les getters et setters sont générés par @Getter et @Setter

}