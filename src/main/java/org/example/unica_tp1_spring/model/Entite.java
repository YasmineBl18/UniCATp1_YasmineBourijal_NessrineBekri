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

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Entite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private int quantite; // Taille du dataset


    @ManyToOne
    private ProjetDataset projetMaitre;

    @OneToMany(mappedBy = "entiteMaitre", cascade = CascadeType.ALL)
    private List<Attribut> attributs;


    @ManyToOne
    private Entite entiteMaitre;




}