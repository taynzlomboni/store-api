package com.example.store.controller;

import com.example.store.dto.RelatorioVendasDTO;
import com.example.store.service.RelatorioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/relatorios")
@Tag(name = "Relatórios", description = "API para geração de relatórios de vendas")
@RequiredArgsConstructor
public class RelatorioController {
    private final RelatorioService relatorioService;

    @GetMapping("/vendas")
    @Operation(summary = "Relatório de vendas", description = "Gera relatório de vendas em um período")
    public ResponseEntity<RelatorioVendasDTO> obterRelatorioVendas(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim) {
        return ResponseEntity.ok(relatorioService.gerarRelatorioVendas(dataInicio, dataFim));
    }

    @GetMapping("/resumo")
    @Operation(summary = "Resumo da loja", description = "Retorna um resumo com estatísticas da loja")
    public ResponseEntity<RelatorioVendasDTO> obterResumo() {
        return ResponseEntity.ok(relatorioService.gerarRelatorioVendas(null, null));
    }
}
