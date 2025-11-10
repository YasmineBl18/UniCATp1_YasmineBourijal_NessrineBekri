package org.example.unica_tp1_spring.model;

import org.example.unica_tp1_spring.generation.IGenerateurType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Attribut {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;


    @OneToOne(cascade = CascadeType.ALL)
    private Contraintes contraintes;


    @ManyToOne
    private Entite entiteMaitre;




    @Transient
    private IGenerateurType generateur;
}