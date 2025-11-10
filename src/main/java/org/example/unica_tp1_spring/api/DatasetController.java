package org.example.unica_tp1_spring.api;

import org.example.unica_tp1_spring.export.ExportateurCSV;
import org.example.unica_tp1_spring.export.IExportateur;
import org.example.unica_tp1_spring.model.ProjetDataset;
import org.example.unica_tp1_spring.service.DatasetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dataset")
public class DatasetController {

    // 💡 Injection de dépendance (Spring) pour le service métier
    private final DatasetService datasetService;
    // Constructeur (injection automatique par Spring)
    public DatasetController(DatasetService datasetService) {
        this.datasetService = datasetService;
    }

    // SFD-P01 : Création de projet
    @PostMapping("/projet")
    public ProjetDataset creerProjet(@RequestBody ProjetDataset projet) {
        return datasetService.creerProjet(projet.getNom());
    }

    // SFD-E01 : Lancement de la génération et de l'export
    // Un simple POST pour lancer le processus
    @PostMapping("/generer-exporter/{format}")
    public String genererEtExporter(@RequestBody ProjetDataset projet, @PathVariable String format) {

        IExportateur exportateur;

        // Logique de sélection de l'implémentation (peut être gérée par une Factory ou Spring)
        if ("csv".equalsIgnoreCase(format)) {
            exportateur = new ExportateurCSV();
        } else if ("json".equalsIgnoreCase(format)) {
            // exportateur = new ExportateurJSON();
            return "Exportateur JSON non implémenté";
        } else {
            return "Format non supporté";
        }

        datasetService.genererEtExporter(projet, exportateur, "output.csv");
        return "Génération et export lancés pour le format : " + format;
    }
}