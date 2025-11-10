package org.example.unica_tp1_spring.model;

import java.util.List;

public class Contraintes {
    private Double min;
    private Double max;
    private String distribution; // "Normal", "Uniforme", "Custom" (SFD-G03)
    private List<String> valeursEnum; // Pour les types ENUM (SFD-G04)
    private Double moyenne;
    // ... autres paramètres de distribution ou de source externe
}