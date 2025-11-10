package org.example.unica_tp1_spring.service;

import org.example.unica_tp1_spring.export.IExportateur;
import org.example.unica_tp1_spring.generation.MoteurGeneration;
import org.example.unica_tp1_spring.model.Dataset;
import org.example.unica_tp1_spring.model.ProjetDataset;
import org.springframework.stereotype.Service;

@Service // Annotation nécessaire pour l'injection dans le contrôleur
public class DatasetService {

    private final MoteurGeneration generationEngine; // Rendu final pour la bonne pratique

    // Constructeur pour l'injection
    public DatasetService(MoteurGeneration generationEngine) {
        this.generationEngine = generationEngine;
    }

    // Fonctionnalité principale : Générer et exporter
    public void genererEtExporter(ProjetDataset projet, IExportateur exportateur, String cheminFichier) {
        Dataset dataset = generationEngine.generer(projet);
        exportateur.exporter(dataset, cheminFichier);
    }

    // Autres méthodes de CRUD pour ProjetDataset (SFD-P02)
    // 💡 CORRECTION : On retourne une instance valide de ProjetDataset avec le nom.
    public ProjetDataset creerProjet(String nom) {
        // Dans le squelette, on crée et retourne simplement un objet pour éviter l'erreur.
        ProjetDataset nouveauProjet = new ProjetDataset();
        nouveauProjet.setNom(nom);
        return nouveauProjet;
    }
}