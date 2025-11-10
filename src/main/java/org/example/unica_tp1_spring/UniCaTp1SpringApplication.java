package org.example.unica_tp1_spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UniCaTp1SpringApplication {


        public static void main(String[] args) {



            SpringApplication.run(UniCaTp1SpringApplication.class, args);

            System.out.println("Générateur de Datasets est prêt ! Accédez à l'API via /api/dataset");
        }
    }
