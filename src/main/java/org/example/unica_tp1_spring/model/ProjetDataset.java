package org.example.unica_tp1_spring.model;

import jakarta.persistence.CascadeType; // Import pour les relations
import jakarta.persistence.Entity; // Import pour marquer comme Entité
import jakarta.persistence.GeneratedValue; // Import pour la génération de l'ID
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id; // Import pour la clé primaire
import jakarta.persistence.OneToMany; // Import pour la relation 1-à-N
import lombok.AllArgsConstructor; // Import Lombok
import lombok.Data; // Import Lombok (inclut Getter/Setter/ToString/EqualsAndHashCode)
import lombok.NoArgsConstructor; // Import Lombok (Constructeur par défaut)

import java.util.List;

@Entity // ⬅️ Marque la classe comme une table JPA (pour la persistance du schéma)
@Data // ⬅️ Remplace tous les Getters, Setters, ToString, et EqualsAndHashCode
@NoArgsConstructor // ⬅️ Remplace le constructeur public ProjetDataset() (ESSENTIEL pour Spring/JPA)
@AllArgsConstructor // ⬅️ Ajoute un constructeur avec tous les arguments
public class ProjetDataset {

    @Id // ⬅️ Marque l'attribut comme clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Spécifie que la DB génère l'ID
    private Long id;

    // Le Contrôleur utilise cette propriété via le Getter généré par @Data : projet.getNom()
    private String nom;

    // Relation 1-à-N : Un projet contient plusieurs Entités
    // CascadeType.ALL signifie que si le projet est supprimé, ses entités le sont aussi.
    @OneToMany(mappedBy = "projetMaitre", cascade = CascadeType.ALL)
    private List<Entite> entites;

    // Tous les constructeurs, getters et setters manuels ont été supprimés et sont gérés par Lombok.
}