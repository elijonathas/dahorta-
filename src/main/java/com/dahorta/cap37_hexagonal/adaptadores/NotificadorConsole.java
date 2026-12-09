package com.dahorta.cap37_hexagonal.adaptadores;

import com.dahorta.cap37_hexagonal.nucleo.NotificadorPedido;
import java.math.BigDecimal;

public class NotificadorConsole implements NotificadorPedido {
    @Override
    public void pedidoCriado(String pedidoId, BigDecimal total) {
        System.out.println("[Notificacao] Pedido " + pedidoId + " criado | Total: R$ " + total);
    }
}
