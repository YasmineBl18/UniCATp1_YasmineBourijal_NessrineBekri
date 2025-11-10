package org.example.unica_tp1_spring.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ElementCollection; // Pour les collections de types simples
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity // ⬅️ Marque cette classe comme une table JPA
@Data // ⬅️ Génère Getter, Setter, ToString, etc.
@NoArgsConstructor // ⬅️ Constructeur par défaut (ESSENTIEL)
@AllArgsConstructor // ⬅️ Constructeur avec tous les arguments
public class Contraintes {

    @Id // ⬅️ Clé primaire de la table Contraintes
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double min;
    private Double max;
    private String distribution; // Ex: "Normal", "Uniforme"
    private Double moyenne;

    // Pour les valeurs possibles (type ENUM). @ElementCollection crée une table séparée
    // pour stocker les éléments de cette liste.
    @ElementCollection
    private List<String> valeursEnum;

    // ... autres paramètres de distribution ou de source externe
}