package com.dahorta.cap23_command;

public class Pedido {
    private final String id;
    private StatusPedido status;

    public Pedido(String id, StatusPedido statusInicial) {
        this.id = id;
        this.status = statusInicial;
    }

    public String getId() {
        return id;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public void definirStatus(StatusPedido novoStatus) {
        this.status = novoStatus;
    }
}
