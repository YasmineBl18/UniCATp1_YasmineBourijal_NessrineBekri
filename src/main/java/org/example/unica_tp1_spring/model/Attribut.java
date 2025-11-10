package org.example.unica_tp1_spring.model;

import org.example.unica_tp1_spring.generation.IGenerateurType;

public class Attribut {
    private Long id;
    private String nom;
    private Contraintes contraintes;

    // Dépendance sur l'abstraction (Interface)
    // 💡 RESPECT DIP : Dépend de l'interface IGenerateurType,
    // pas de l'implémentation concrète (ex: GenerateurInteger)
    private IGenerateurType generateur;
}
