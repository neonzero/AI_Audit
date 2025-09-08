package com.auditplatform.riskservice.repository;

import com.auditplatform.riskservice.domain.Risk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RiskRepository extends JpaRepository<Risk, UUID> {
}
