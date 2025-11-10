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

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjetDataset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;


    @OneToMany(mappedBy = "projetMaitre", cascade = CascadeType.ALL)
    private List<Entite> entites;

}