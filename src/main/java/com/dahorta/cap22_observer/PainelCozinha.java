package com.dahorta.cap22_observer;

public class PainelCozinha implements ObservadorPedido {
    @Override
    public void atualizar(String pedidoId, StatusPedido status) {
        if (status == StatusPedido.RECEBIDO || status == StatusPedido.PREPARANDO || status == StatusPedido.PRONTO) {
            System.out.println("[Cozinha] Pedido " + pedidoId + " -> " + status);
        }
    }
}
