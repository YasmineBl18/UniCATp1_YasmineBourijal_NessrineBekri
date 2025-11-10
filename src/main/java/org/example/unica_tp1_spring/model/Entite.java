package org.example.unica_tp1_spring.model;

import java.util.List;

public class Entite {
    private Long id;
    private String nom;
    private int quantite; // Taille du dataset pour cette entité (SFD-P03)
    // Relation 1-à-N : Une entité contient plusieurs Attributs
    private List<Attribut> attributs;

    // Relation de dépendance (pour les clés étrangères)
    private Entite entiteMaitre;
}
