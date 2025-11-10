package org.example.unica_tp1_spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UniCaTp1SpringApplication {


        public static void main(String[] args) {
            // Cette ligne lance l'application Spring Boot.
            // Elle initialise le contexte, crée les beans (@Component, @Service, @RestController, etc.)
            // et démarre le serveur web embarqué (Tomcat par défaut).
            SpringApplication.run(UniCaTp1SpringApplication.class, args);

            // Un affichage simple pour confirmer le lancement peut être ajouté (optionnel)
            System.out.println("Générateur de Datasets est prêt ! Accédez à l'API via /api/dataset");
        }
    }
