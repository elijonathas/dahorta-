package com.dahorta.cap37_hexagonal.nucleo;

import java.math.BigDecimal;

/**
 * Porta de saida (driven port).
 */
public interface NotificadorPedido {
    void pedidoCriado(String pedidoId, BigDecimal total);
}
