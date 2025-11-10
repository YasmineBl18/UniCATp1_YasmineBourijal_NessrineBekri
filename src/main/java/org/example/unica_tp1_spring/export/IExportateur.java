package org.example.unica_tp1_spring.export;

import org.example.unica_tp1_spring.model.Dataset;

public interface IExportateur {

    void exporter(Dataset dataset, String cheminFichier);
}