package com.auditplatform.riskservice.web.dto;

public class RiskCreateRequest {
    private String name;
    private Integer score;

    public RiskCreateRequest() {}

    public RiskCreateRequest(String name, Integer score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public Integer getScore() {
        return score;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setScore(Integer score) {
        this.score = score;
    }
}
