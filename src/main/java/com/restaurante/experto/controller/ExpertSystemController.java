package com.restaurante.experto.controller;

import com.restaurante.experto.model.ClienteRequest;
import com.restaurante.experto.model.RecomendacionResponse;
import com.restaurante.experto.service.ExpertSystemService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/experto")
public class ExpertSystemController {

    private final ExpertSystemService service;

    public ExpertSystemController(ExpertSystemService service) {
        this.service = service;
    }

    @PostMapping("/recomendar")
    public RecomendacionResponse recomendar(@RequestBody ClienteRequest request) {
        return service.procesar(request);
    }
}
