package com.dahorta.cap22_observer;

@FunctionalInterface
public interface ObservadorPedido {
    void atualizar(String pedidoId, StatusPedido status);
}
