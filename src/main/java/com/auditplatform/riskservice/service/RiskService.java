package com.auditplatform.riskservice.service;

import com.auditplatform.riskservice.domain.Risk;
import com.auditplatform.riskservice.repository.RiskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class RiskService {

    private final RiskRepository repository;

    public RiskService(RiskRepository repository) {
        this.repository = repository;
    }

    public Risk create(Risk risk) {
        if (risk.getId() == null) {
            // id and createdAt set in entity constructor
        }
        return repository.save(risk);
    }

    public Risk findById(UUID id) {
        return repository.findById(id).orElse(null);
    }
}
