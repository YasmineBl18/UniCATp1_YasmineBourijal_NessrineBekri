package org.example.unica_tp1_spring.generation;

import org.example.unica_tp1_spring.model.Dataset;
import org.example.unica_tp1_spring.model.ProjetDataset;
import org.springframework.stereotype.Component; // ⬅️ Ajout de l'import

@Component
public class MoteurGeneration {

   
    public Dataset generer(ProjetDataset projet) {

        return new Dataset(null);
    }
}