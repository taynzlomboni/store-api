package com.example.store.config;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/info")
@Tag(name = "Informações", description = "Informações da aplicação")
public class StoreInfoEndpoint {

    @GetMapping
    @Operation(summary = "Informações da Store API", description = "Retorna informações técnicas da aplicação")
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
