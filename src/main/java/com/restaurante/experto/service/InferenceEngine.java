package com.restaurante.experto.service;

import com.restaurante.experto.model.ClienteRequest;
import com.restaurante.experto.rules.Rule;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class InferenceEngine {

    private final List<Rule> reglas = new ArrayList<>();

    public InferenceEngine() {

        // Regla: Diabetes
        reglas.add(new Rule(
                c -> "diabetes".equalsIgnoreCase(c.getAlergia()),
                "Recomendar platos bajos en azúcar. Sugerencia inventada: 'Pollo Vital Zero'."
        ));

        // Regla: Gluten
        reglas.add(new Rule(
                c -> "gluten".equalsIgnoreCase(c.getAlergia()),
                "Opciones sin gluten. Plato inventado: 'Risotto Neblina Dorada'."
        ));

        // Regla: Ocasión especial
        reglas.add(new Rule(
                ClienteRequest::isOcasionEspecial,
                "Postre de cortesía. Plato inventado: 'Tarta Estrella del Chef'."
        ));

        // Regla: Alta temperatura
        reglas.add(new Rule(
                c -> c.getTemperatura() > 28,
                "Sugerir platos fríos. Plato inventado: 'Sopa Fría Brisa Polar'."
        ));

        // Regla: Primera vez
        reglas.add(new Rule(
                ClienteRequest::isPrimeraVez,
                "Plato representativo. Plato inventado: 'Bandeja Tradición Andina'."
        ));

        // Regla: Poco tiempo
        reglas.add(new Rule(
                ClienteRequest::isPocoTiempo,
                "Platos rápidos. Plato inventado: 'Pasta Relámpago'."
        ));

        // Regla: Plato del día por agotarse
        reglas.add(new Rule(
                ClienteRequest::isPlatoDiaPorAgotarse,
                "Priorizar venta del plato del día. Plato inventado: 'Carne Oro del Chef'."
        ));

        // Regla: Domicilio
        reglas.add(new Rule(
                ClienteRequest::isDomicilio,
                "Recomendar empacables. Plato inventado: 'Wrap Montaña Express'."
        ));
    }

    public List<String> infer(ClienteRequest c) {
        List<String> results = new ArrayList<>();

        for (Rule r : reglas) {
            if (r.applies(c)) {
                results.add(r.getAction());
            }
        }

        // Casos frontera con platos inventados

        if ("vegetariana".equalsIgnoreCase(c.getTipoComida())
            && "gluten".equalsIgnoreCase(c.getAlergia())) {
            results.add("Caso frontera: Vegetariano + sin gluten. Plato inventado: 'Ensalada Verde Aurora'.");
        }

        if (c.isPocoTiempo() && "asado".equalsIgnoreCase(c.getTipoComida())) {
            results.add("Advertencia: asado tarda mucho. Alternativa inventada: 'Tacos Fuego Urbano'.");
        }

        return results;
    }
}
