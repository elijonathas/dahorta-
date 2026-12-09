package com.dahorta.cap24_state;

public class Pedido {
    private final String id;
    private EstadoPedido estado;

    public Pedido(String id) {
        this.id = id;
        this.estado = new EstadoRecebido();
    }

    public String getId() {
        return id;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public void avancar() {
        estado.avancar(this);
    }

    public String statusAtual() {
        return estado.nome();
    }
}
