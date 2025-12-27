package com.example.store.config;

import org.springframework.boot.actuate.endpoint.web.annotation.RestControllerEndpoint;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.HashMap;
import java.util.Map;

@Component
@RestControllerEndpoint(id = "store-info")
public class StoreInfoEndpoint {

    @GetMapping
    public Map<String, String> storeInfo() {
        Map<String, String> info = new HashMap<>();
        info.put("nome", "Store API");
        info.put("versao", "1.0.0");
        info.put("descricao", "API REST para gerenciamento de loja online");
        info.put("desenvolvedor", "Dev Team");
        info.put("tecnologia", "Spring Boot 3.2.6");
        info.put("java_version", "17+");
        return info;
    }
}
