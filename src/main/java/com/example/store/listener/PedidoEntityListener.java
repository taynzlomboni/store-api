package com.example.store.listener;

import com.example.store.model.Pedido;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
@Slf4j
public class PedidoEntityListener {

    @PrePersist
    public void prePersist(Pedido pedido) {
        if (pedido.getCriadoEm() == null) {
            pedido.setCriadoEm(OffsetDateTime.now());
        }
        log.debug("Preparando para salvar pedido: {}", pedido.getId());
    }

    @PreUpdate
    public void preUpdate(Pedido pedido) {
        log.debug("Atualizando pedido: {}", pedido.getId());
    }
}
