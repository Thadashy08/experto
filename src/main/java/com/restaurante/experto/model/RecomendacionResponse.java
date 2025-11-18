package com.restaurante.experto.model;

import java.util.List;

public class RecomendacionResponse {
    private List<String> recomendaciones;

    public RecomendacionResponse(List<String> recomendaciones) {
        this.recomendaciones = recomendaciones;
    }

    public List<String> getRecomendaciones() { return recomendaciones; }
    public void setRecomendaciones(List<String> recomendaciones) { this.recomendaciones = recomendaciones; }
}
