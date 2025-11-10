package org.example.unica_tp1_spring.generation;

import org.example.unica_tp1_spring.model.Dataset;
import org.example.unica_tp1_spring.model.ProjetDataset;
import org.springframework.stereotype.Component; // ⬅️ Ajout de l'import

@Component // ⬅️ Annotation nécessaire pour que Spring puisse l'injecter dans DatasetService
public class MoteurGeneration {

    // Cette classe est forte cohésion et ne change pas quand un IGenerateurType est ajouté
    // Elle est bien isolée, respectant le SRP.
    public Dataset generer(ProjetDataset projet) {

        // Logique pour itérer sur les entités et attributs, appelant attribut.generateur.genererValeur()

        // ➡️ CORRECTION : Retourne une instance de Dataset (vide pour l'instant)
        // pour respecter le contrat de la méthode et éviter une NullPointerException.
        return new Dataset(null);
    }
}