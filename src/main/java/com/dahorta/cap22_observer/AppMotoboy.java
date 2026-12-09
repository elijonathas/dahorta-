package com.dahorta.cap22_observer;

public class AppMotoboy implements ObservadorPedido {
    @Override
    public void atualizar(String pedidoId, StatusPedido status) {
        if (status == StatusPedido.PRONTO || status == StatusPedido.A_CAMINHO) {
            System.out.println("[Motoboy] Pedido " + pedidoId + " -> " + status);
        }
    }
}
