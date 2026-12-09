package com.dahorta.cap22_observer;

public class TelaCliente implements ObservadorPedido {
    @Override
    public void atualizar(String pedidoId, StatusPedido status) {
        System.out.println("[Cliente] Seu pedido " + pedidoId + " agora esta: " + status);
    }
}
