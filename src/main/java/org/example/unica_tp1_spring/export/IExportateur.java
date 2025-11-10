package org.example.unica_tp1_spring.export;

import org.example.unica_tp1_spring.model.Dataset;

public interface IExportateur {

    // 💡 RESPECT ISP : L'interface est spécifique à l'exportation du dataset.
    void exporter(Dataset dataset, String cheminFichier);
}