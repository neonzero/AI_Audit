package com.auditplatform.riskservice.web;

import com.auditplatform.riskservice.domain.Risk;
import com.auditplatform.riskservice.service.RiskService;
import com.auditplatform.riskservice.web.dto.RiskCreateRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/risks")
public class RiskController {

    private final RiskService service;

    public RiskController(RiskService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody RiskCreateRequest request) {
        if (request.getName() == null || request.getName().isBlank()) {
            throw new IllegalArgumentException("name is required");
        }
        Risk toCreate = new Risk(request.getName(), request.getScore());
        Risk saved = service.create(toCreate);
        URI location = URI.create(String.format("/api/v1/risks/%s", saved.getId()));
        return ResponseEntity.created(location).build();
    }
}
