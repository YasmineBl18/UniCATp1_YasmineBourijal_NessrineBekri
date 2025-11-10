package org.example.unica_tp1_spring.model;

import org.example.unica_tp1_spring.generation.IGenerateurType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne; // Pour la relation 1-à-1 avec Contraintes
import jakarta.persistence.Transient; // ⬅️ IMPORTANT pour IGenerateurType
import lombok.AllArgsConstructor;
import lombok.Data; // Inclut Getter, Setter, etc.
import lombok.NoArgsConstructor; // Constructeur par défaut

@Entity // ⬅️ Marque cette classe comme une table JPA
@Data // ⬅️ Génère tous les accesseurs (Getters/Setters)
@NoArgsConstructor // ⬅️ Constructeur par défaut (Obligatoire pour JPA)
@AllArgsConstructor // ⬅️ Constructeur avec tous les arguments
public class Attribut {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    // Relation 1-à-1 : Chaque attribut a son propre ensemble de contraintes.
    // Utilisation de CascadeType.ALL pour sauvegarder les Contraintes avec l'Attribut.
    @OneToOne(cascade = CascadeType.ALL)
    private Contraintes contraintes;

    // Relation N-à-1 vers Entite
    // Chaque attribut appartient à UNE entité.
    @ManyToOne
    private Entite entiteMaitre; // ⬅️ Clé étrangère vers la table Entite

    // Dépendance sur l'abstraction (Interface) pour la logique de génération.
    // 💡 RESPECT DIP.
    // @Transient signifie que ce champ NE DOIT PAS être stocké dans la base de données,
    // car une interface n'est pas une donnée persistante.
    @Transient
    private IGenerateurType generateur;
}