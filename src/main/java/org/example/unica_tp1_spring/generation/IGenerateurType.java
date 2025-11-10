package org.example.unica_tp1_spring.generation;

import org.example.unica_tp1_spring.model.Contraintes;
import org.example.unica_tp1_spring.model.Entite;

// 🟢 IGenerateurType : Interface clé pour l'OCP et le DIP
// 💡 RESPECT OCP : Ajouter un nouveau type de données (ex: GenerateurUUID) ne modifie pas cette interface ou le code existant.
    public interface IGenerateurType {

        // 💡 RESPECT ISP : L'interface est spécifique à la génération d'une valeur.
        Object genererValeur(Contraintes contraintes, Entite entiteMaitre);
    }

