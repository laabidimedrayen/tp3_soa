package com.soa.calculator.resource;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import com.soa.calculator.model.Operation;
import com.soa.calculator.service.Calculatrice;

/**
 * Ressource REST exposant les opérations de la calculatrice.
 * Fournit des endpoints pour l'addition, soustraction, multiplication et
 * division.
 * 
 * Base URL: /api/calculatrice
 * 
 * @author SOA Team
 * @version 1.0.0
 */
@Path("/calculatrice")
@Produces(MediaType.APPLICATION_JSON)
public class CalculRest {

    /** Service de calcul */
    private final Calculatrice calculatrice;

    /**
     * Constructeur initialisant le service de calcul.
     */
    public CalculRest() {
        this.calculatrice = new Calculatrice();
    }

    /**
     * Endpoint pour l'addition de deux nombres.
     * 
     * URL: GET /api/calculatrice/addition?a={valeur}&b={valeur}
     * 
     * @param a Premier opérande
     * @param b Second opérande
     * @return Response contenant l'opération avec le résultat en JSON
     */
    @GET
    @Path("/addition")
    public Response addition(@QueryParam("a") Double a, @QueryParam("b") Double b) {
        // Validation des paramètres
        if (a == null || b == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"erreur\": \"Les paramètres 'a' et 'b' sont requis\"}")
                    .build();
        }

        double resultat = calculatrice.addition(a, b);
        Operation operation = new Operation(a, b, "+", resultat);

        return Response.ok(operation).build();
    }

    /**
     * Endpoint pour la soustraction de deux nombres.
     * 
     * URL: GET /api/calculatrice/soustraction?a={valeur}&b={valeur}
     * 
     * @param a Premier opérande (minuende)
     * @param b Second opérande (subtrahende)
     * @return Response contenant l'opération avec le résultat en JSON
     */
    @GET
    @Path("/soustraction")
    public Response soustraction(@QueryParam("a") Double a, @QueryParam("b") Double b) {
        // Validation des paramètres
        if (a == null || b == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"erreur\": \"Les paramètres 'a' et 'b' sont requis\"}")
                    .build();
        }

        double resultat = calculatrice.soustraction(a, b);
        Operation operation = new Operation(a, b, "-", resultat);

        return Response.ok(operation).build();
    }

    /**
     * Endpoint pour la multiplication de deux nombres.
     * 
     * URL: GET /api/calculatrice/multiplication?a={valeur}&b={valeur}
     * 
     * @param a Premier opérande (multiplicande)
     * @param b Second opérande (multiplicateur)
     * @return Response contenant l'opération avec le résultat en JSON
     */
    @GET
    @Path("/multiplication")
    public Response multiplication(@QueryParam("a") Double a, @QueryParam("b") Double b) {
        // Validation des paramètres
        if (a == null || b == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"erreur\": \"Les paramètres 'a' et 'b' sont requis\"}")
                    .build();
        }

        double resultat = calculatrice.multiplication(a, b);
        Operation operation = new Operation(a, b, "*", resultat);

        return Response.ok(operation).build();
    }

    /**
     * Endpoint pour la division de deux nombres.
     * Gère le cas spécial de la division par zéro.
     * 
     * URL: GET /api/calculatrice/division?a={valeur}&b={valeur}
     * 
     * @param a Premier opérande (dividende)
     * @param b Second opérande (diviseur)
     * @return Response contenant l'opération avec le résultat en JSON,
     *         ou une erreur 400 en cas de division par zéro
     */
    @GET
    @Path("/division")
    public Response division(@QueryParam("a") Double a, @QueryParam("b") Double b) {
        // Validation des paramètres
        if (a == null || b == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"erreur\": \"Les paramètres 'a' et 'b' sont requis\"}")
                    .build();
        }

        try {
            double resultat = calculatrice.division(a, b);
            Operation operation = new Operation(a, b, "/", resultat);
            return Response.ok(operation).build();

        } catch (ArithmeticException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"erreur\": \"Division par zéro impossible\"}")
                    .build();
        }
    }
}
