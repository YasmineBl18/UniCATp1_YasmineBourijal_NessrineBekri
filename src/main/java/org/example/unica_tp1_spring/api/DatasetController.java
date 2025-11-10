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

    private final DatasetService datasetService;
 
    public DatasetController(DatasetService datasetService) {
        this.datasetService = datasetService;
    }

    @PostMapping("/projet")
    public ProjetDataset creerProjet(@RequestBody ProjetDataset projet) {
        return datasetService.creerProjet(projet.getNom());
    }
    
    @PostMapping("/generer-exporter/{format}")
    public String genererEtExporter(@RequestBody ProjetDataset projet, @PathVariable String format) {

        IExportateur exportateur;

        if ("csv".equalsIgnoreCase(format)) {
            exportateur = new ExportateurCSV();
        } else if ("json".equalsIgnoreCase(format)) {

            return "Exportateur JSON non implémenté";
        } else {
            return "Format non supporté";
        }

        datasetService.genererEtExporter(projet, exportateur, "output.csv");
        return "Génération et export lancés pour le format : " + format;
    }
}