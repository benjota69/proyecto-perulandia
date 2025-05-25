package com.example.ProyectoPerulandiaC.service.external;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class InventarioClient {

    private final RestTemplate restTemplate;

    public InventarioClient() {
        this.restTemplate = new RestTemplate();
    }

    public PerfumeDTO obtenerPerfumePorId(Integer id) {
        String url = "http://localhost:8080/api/perfumes/" + id;
        return restTemplate.getForObject(url, PerfumeDTO.class);
    }
}
