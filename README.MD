
---

##  Package racine : `org.example.unica_tp1_spring`

###  `UniCaTp1SpringApplication`
- Classe principale du projet Spring Boot.
- Démarre l’application via la méthode `main()`.
- Annotée avec `@SpringBootApplication`.

---
##  Arborescence **
---
UniCATp1_YasmineBourijal_NessrineBekri/
├── .idea/
├── src/
│ ├── main/
│ │ ├── java/
│ │ │ └── org/
│ │ │ └── example/
│ │ │ └── unica_tp1_spring/
│ │ │ ├── api/
│ │ │ │ └── DatasetController.java
│ │ │ ├── export/
│ │ │ │ ├── ExportateurCSV.java
│ │ │ │ ├── ExportateurJSON.java
│ │ │ │ ├── ExportateurSQL.java
│ │ │ │ └── IExportateur.java
│ │ │ ├── generation/
│ │ │ │ ├── GenerateurInteger.java
│ │ │ │ ├── GenerateurProbabiliste.java
│ │ │ │ ├── GenerateurSourceExterne.java
│ │ │ │ ├── IGenerateurType.java
│ │ │ │ └── MoteurGeneration.java
│ │ │ ├── model/
│ │ │ │ ├── Attribut.java
│ │ │ │ ├── Contraintes.java
│ │ │ │ ├── Dataset.java
│ │ │ │ ├── Entite.java
│ │ │ │ └── ProjetDataset.java
│ │ │ ├── service/
│ │ │ │ └── DatasetService.java
│ │ │ └── UniCaTp1SpringApplication.java
│ │ ├── resources/
│ │ │ └── application.properties
│ └── test/
│ └── (tests unitaires éventuels)
├── pom.xml
└── target/

##  1. Package `api` – **Couche API / Contrôleurs REST**

### **DatasetController**
- Expose les endpoints REST :
    - `POST /api/dataset/projet` → création d’un projet.
    - `POST /api/dataset/generer-exporter/{format}` → génération et exportation du dataset.
- Dépend de `DatasetService` (injection Spring).
- Sélectionne le format d’export (CSV, JSON, SQL…).

>  **Rôle** : point d’entrée du programme côté utilisateur.

---

##  2. Package `export` – **Couche Exportation des Données**

| Fichier | Description |
|----------|--------------|
| `IExportateur.java` | Interface définissant la méthode `exporter(Dataset dataset, String cheminFichier)`. |
| `ExportateurCSV.java` | Implémente `IExportateur` → export CSV. |
| `ExportateurJSON.java` | Implémente `IExportateur` → export JSON. |
| `ExportateurSQL.java` | Implémente `IExportateur` → export SQL. |

>  **Pattern Strategy** : chaque exportateur est interchangeable sans modifier le reste du code.  
>  **Principe OCP / DIP** : ouvert à l’extension, fermé à la modification.

---

##  3. Package `generation` – **Couche Génération des Données**

| Fichier | Description |
|----------|--------------|
| `IGenerateurType.java` | Interface de génération (contrat commun). |
| `GenerateurInteger.java` | Génère des entiers selon `min`/`max`. |
| `GenerateurProbabiliste.java` | Génère des valeurs selon une distribution (normale, uniforme…). |
| `GenerateurSourceExterne.java` | Génère à partir d’une source externe (API, fichier…). |
| `MoteurGeneration.java` | Cœur du moteur de génération — assemble toutes les entités et attributs. |

>  Chaque générateur implémente la même interface → **facile à étendre**.  
>  **Principe OCP + ISP** : interface spécifique, extensible sans modifier le code existant.

---

##  4. Package `model` – **Couche Core / Modèle Métier**

| Classe | Description |
|---------|--------------|
| `ProjetDataset.java` | Représente un projet complet (nom, entités). |
| `Entite.java` | Représente une table ou un objet (nom, quantité, attributs, dépendance). |
| `Attribut.java` | Décrit un champ d’une entité avec ses contraintes et générateur. |
| `Contraintes.java` | Définit les bornes, distributions et valeurs possibles. |
| `Dataset.java` | Contient le résultat généré : `Map<String, List<Map<String,Object>>>`. |

>  **Principe SRP** : chaque classe a une seule responsabilité.  
>  **Principe LSP** : toutes les entités peuvent être remplacées sans casser la logique.

---

##  5. Package `service` – **Couche Logique Métier / Orchestration**

### **DatasetService**
- Orchestration du processus complet :
    1. Appelle le moteur de génération (`MoteurGeneration`).
    2. Exporte le résultat via `IExportateur`.
- Principales méthodes :
    - `genererEtExporter(ProjetDataset projet, IExportateur exportateur, String cheminFichier)`
    - `creerProjet(String nom)`
- Respecte le **principe DIP** (Injection de dépendances).

>  **Rôle** : relier les couches métier (génération + export) à la couche API.

---


## Principes SOLID

| Principe | Application |
|-----------|-------------|
| **S**RP | Chaque classe a une seule responsabilité. |
| **O**CP | Ajout de nouveaux générateurs/exportateurs sans modification. |
| **L**SP | Substitution sûre des entités et attributs. |
| **I**SP | Interfaces spécifiques et cohérentes (IGenerateurType, IExportateur). |
| **D**IP | Les classes dépendent d’abstractions, pas d’implémentations. |


