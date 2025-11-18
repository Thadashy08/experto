package com.restaurante.experto.service;

import com.restaurante.experto.model.ClienteRequest;
import com.restaurante.experto.model.RecomendacionResponse;
import org.springframework.stereotype.Service;

@Service
public class ExpertSystemService {

    private final InferenceEngine engine;

    public ExpertSystemService(InferenceEngine engine) {
        this.engine = engine;
    }

    public RecomendacionResponse procesar(ClienteRequest request) {
        return new RecomendacionResponse(engine.infer(request));
    }
}
