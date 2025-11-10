package org.example.unica_tp1_spring.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne; // ⬅️ Import pour la relation N-à-1
import jakarta.persistence.OneToMany; // ⬅️ Import pour la relation 1-à-N
import jakarta.persistence.Transient; // ⬅️ Import pour les champs non persistants (optionnel)
import lombok.AllArgsConstructor;
import lombok.Data; // ⬅️ Inclut Getter, Setter, etc.
import lombok.NoArgsConstructor; // ⬅️ Constructeur par défaut

import java.util.List;

@Entity // ⬅️ Marque cette classe comme une table JPA
@Data // ⬅️ Génère tous les accesseurs
@NoArgsConstructor // ⬅️ Constructeur par défaut
@AllArgsConstructor // ⬅️ Constructeur avec tous les arguments
public class Entite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private int quantite; // Taille du dataset

    // 1. Relation N-à-1 vers ProjetDataset (Clé étrangère ici)
    // Chaque entité appartient à UN projetDataset.
    @ManyToOne
    private ProjetDataset projetMaitre; // ⬅️ Nom de l'objet ProjetDataset, utilisé dans 'mappedBy' de ProjetDataset

    // 2. Relation 1-à-N vers Attribut
    // Une entité contient plusieurs attributs.
    @OneToMany(mappedBy = "entiteMaitre", cascade = CascadeType.ALL)
    private List<Attribut> attributs;

    // 3. Relation récursive optionnelle (composition ou agrégation)
    // Si EntiteA est rattachée à EntiteB (sous-entité).
    @ManyToOne
    private Entite entiteMaitre;

    // NOTE : Si l'attribut 'entiteMaitre' (relation de dépendance) n'est pas censé être stocké
    // en DB mais est juste un pointeur logique lors de la génération, utilisez l'annotation @Transient.
    // @Transient
    // private Entite entiteMaitre;
}