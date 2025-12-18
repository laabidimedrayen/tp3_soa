package com.soa.calculator.service;

/**
 * Service de calcul fournissant les quatre opérations arithmétiques de base.
 * Cette classe contient la logique métier pour l'addition, soustraction,
 * multiplication et division.
 * 
 * @author SOA Team
 * @version 1.0.0
 */
public class Calculatrice {

    /**
     * Effectue l'addition de deux nombres.
     * 
     * @param a Premier opérande
     * @param b Second opérande
     * @return La somme de a et b
     */
    public double addition(double a, double b) {
        return a + b;
    }

    /**
     * Effectue la soustraction de deux nombres.
     * 
     * @param a Premier opérande (minuende)
     * @param b Second opérande (subtrahende)
     * @return La différence (a - b)
     */
    public double soustraction(double a, double b) {
        return a - b;
    }

    /**
     * Effectue la multiplication de deux nombres.
     * 
     * @param a Premier opérande (multiplicande)
     * @param b Second opérande (multiplicateur)
     * @return Le produit de a et b
     */
    public double multiplication(double a, double b) {
        return a * b;
    }

    /**
     * Effectue la division de deux nombres.
     * 
     * @param a Premier opérande (dividende)
     * @param b Second opérande (diviseur)
     * @return Le quotient (a / b)
     * @throws ArithmeticException si b est égal à zéro
     */
    public double division(double a, double b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Division par zéro impossible");
        }
        return a / b;
    }
}
