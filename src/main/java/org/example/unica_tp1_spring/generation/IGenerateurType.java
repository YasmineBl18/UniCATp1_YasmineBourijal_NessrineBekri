package org.example.unica_tp1_spring.generation;

import org.example.unica_tp1_spring.model.Contraintes;
import org.example.unica_tp1_spring.model.Entite;
    public interface IGenerateurType {

        Object genererValeur(Contraintes contraintes, Entite entiteMaitre);
    }

