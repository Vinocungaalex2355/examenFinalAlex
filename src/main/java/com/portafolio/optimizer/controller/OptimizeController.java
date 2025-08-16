package com.portafolio.optimizer.controller;

import com.portafolio.optimizer.dto.OptimizeInput;
import com.portafolio.optimizer.dto.OptimizeOutput;
import com.portafolio.optimizer.service.OptimizeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@Tag(name = "Optimización", description = "Mochila 0/1 por programación dinámica")
public class OptimizeController {

    private final OptimizeService service;

    public OptimizeController(OptimizeService service) {
        this.service = service;
    }

    @Operation(summary = "Optimiza selección de proyectos", description = "POST /optimizar")
    @PostMapping("/optimizar")
    public ResponseEntity<OptimizeOutput> optimizar(@Valid @RequestBody OptimizeInput input) {
        OptimizeOutput out = service.optimizar(input);
        return ResponseEntity.ok(out);
    }

    @GetMapping("/")
    public Object root() {
        return java.util.Map.of("status","ok","docs","/swagger-ui/index.html");
    }
}
