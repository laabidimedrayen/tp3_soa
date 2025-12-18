package com.soa.calculator.config;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import java.util.HashSet;
import java.util.Set;

import com.soa.calculator.resource.CalculRest;

/**
 * Configuration de l'application JAX-RS.
 * Cette classe configure le chemin de base de l'API et enregistre
 * les ressources REST disponibles.
 * 
 * @author SOA Team
 * @version 1.0.0
 */
@ApplicationPath("/api")
public class RestApplication extends Application {

    /**
     * Retourne l'ensemble des classes ressources REST à enregistrer.
     * 
     * @return Set contenant les classes de ressources REST
     */
    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> classes = new HashSet<>();
        classes.add(CalculRest.class);
        return classes;
    }
}
