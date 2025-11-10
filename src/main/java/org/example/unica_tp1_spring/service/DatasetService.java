package org.example.unica_tp1_spring.service;

import org.example.unica_tp1_spring.export.IExportateur;
import org.example.unica_tp1_spring.generation.MoteurGeneration;
import org.example.unica_tp1_spring.model.Dataset;
import org.example.unica_tp1_spring.model.ProjetDataset;
import org.springframework.stereotype.Service;

@Service
public class DatasetService {

    private final MoteurGeneration generationEngine;

    public DatasetService(MoteurGeneration generationEngine) {
        this.generationEngine = generationEngine;
    }

    public void genererEtExporter(ProjetDataset projet, IExportateur exportateur, String cheminFichier) {
        Dataset dataset = generationEngine.generer(projet);
        exportateur.exporter(dataset, cheminFichier);
    }


    public ProjetDataset creerProjet(String nom) {

        ProjetDataset nouveauProjet = new ProjetDataset();
        nouveauProjet.setNom(nom);
        return nouveauProjet;
    }
}