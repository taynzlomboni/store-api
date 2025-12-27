package com.example.store.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Slf4j
public class LogUtil {

    public static void logOperacaoCriacao(String entidade, Object dados) {
        log.info("Criando nova entidade: {} | Dados: {}", entidade, dados);
    }

    public static void logOperacaoLeitura(String entidade, Long id) {
        log.debug("Lendo entidade: {} | ID: {}", entidade, id);
    }

    public static void logOperacaoAtualizacao(String entidade, Long id) {
        log.info("Atualizando entidade: {} | ID: {}", entidade, id);
    }

    public static void logOperacaoDelecao(String entidade, Long id) {
        log.warn("Deletando entidade: {} | ID: {}", entidade, id);
    }

    public static void logErro(String mensagem, Exception e) {
        log.error("ERRO: {} | Detalhe: {}", mensagem, e.getMessage(), e);
    }
}
