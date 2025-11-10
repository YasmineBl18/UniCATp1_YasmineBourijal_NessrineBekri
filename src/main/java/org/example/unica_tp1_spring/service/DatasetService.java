package org.example.unica_tp1_spring.service;

import org.example.unica_tp1_spring.export.IExportateur;
import org.example.unica_tp1_spring.generation.MoteurGeneration;
import org.example.unica_tp1_spring.model.Dataset;
import org.example.unica_tp1_spring.model.ProjetDataset;

public class DatasetService {

    // 💡 Injection de dépendance (Spring) pour MoteurGeneration
    private MoteurGeneration generationEngine;

    // Constructeur pour l'injection
    public DatasetService(MoteurGeneration generationEngine) {
        this.generationEngine = generationEngine;
    }

    // Fonctionnalité principale : Générer et exporter
    public void genererEtExporter(ProjetDataset projet, IExportateur exportateur, String cheminFichier) {
        // 1. Génération
        Dataset dataset = generationEngine.generer(projet); // SFD-G01

        // 2. Exportation (utilise l'interface fournie)
        exportateur.exporter(dataset, cheminFichier); // SFD-E01
    }

    // Autres méthodes de CRUD pour ProjetDataset (SFD-P02)
    public ProjetDataset creerProjet(String nom) {
        return null;
    }
}