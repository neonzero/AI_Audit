package com.auditplatform.riskservice.web;

import com.auditplatform.riskservice.repository.RiskRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.auditplatform.riskservice.domain.Risk;

@WebMvcTest(controllers = RiskController.class)
public class RiskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private com.auditplatform.riskservice.service.RiskService service;

    @Test
    void createRisk_returns201AndLocation() throws Exception {
        Risk saved = new Risk("Test", 5);
        when(service.create(any(Risk.class))).thenReturn(saved);

        String body = "{ "name": "Test", "score": 5 }";

        mockMvc.perform(post("/api/v1/risks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", org.hamcrest.Matchers.containsString("/api/v1/risks/")));
    }
}
