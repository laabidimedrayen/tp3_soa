package com.soa.calculator.model;

/**
 * Représente une opération de calcul avec ses opérandes, opérateur et résultat.
 * Cette classe est utilisée pour encapsuler les données d'une opération arithmétique
 * et sera sérialisée en JSON pour les réponses REST.
 * 
 * @author SOA Team
 * @version 1.0.0
 */
public class Operation {
    
    /** Premier opérande de l'opération */
    private double operande1;
    
    /** Second opérande de l'opération */
    private double operande2;
    
    /** Symbole de l'opérateur (+, -, *, /) */
    private String operateur;
    
    /** Résultat de l'opération */
    private double resultat;
    
    /**
     * Constructeur par défaut.
     * Nécessaire pour la désérialisation JSON.
     */
    public Operation() {
    }
    
    /**
     * Constructeur complet avec tous les paramètres.
     * 
     * @param operande1 Premier opérande
     * @param operande2 Second opérande
     * @param operateur Symbole de l'opérateur (+, -, *, /)
     * @param resultat Résultat de l'opération
     */
    public Operation(double operande1, double operande2, String operateur, double resultat) {
        this.operande1 = operande1;
        this.operande2 = operande2;
        this.operateur = operateur;
        this.resultat = resultat;
    }
    
    // ==================== Getters ====================
    
    public double getOperande1() {
        return operande1;
    }
    
    public double getOperande2() {
        return operande2;
    }
    
    public String getOperateur() {
        return operateur;
    }
    
    public double getResultat() {
        return resultat;
    }
    
    // ==================== Setters ====================
    
    public void setOperande1(double operande1) {
        this.operande1 = operande1;
    }
    
    public void setOperande2(double operande2) {
        this.operande2 = operande2;
    }
    
    public void setOperateur(String operateur) {
        this.operateur = operateur;
    }
    
    public void setResultat(double resultat) {
        this.resultat = resultat;
    }
    
    // ==================== Utility Methods ====================
    
    /**
     * Retourne une représentation textuelle de l'opération.
     * 
     * @return Chaîne formatée: "operande1 operateur operande2 = resultat"
     */
    @Override
    public String toString() {
        return String.format("%.2f %s %.2f = %.2f", operande1, operateur, operande2, resultat);
    }
}
